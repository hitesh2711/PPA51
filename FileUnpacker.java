import java.io.*;
import java.util.*;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.SecretKey;

public class FileUnpacker {
    private final String packFilePath;
    private final String outputDirectory;
    private final char[] password;

    public static class VerificationRecord {
        public String fileName;
        public String originalHash;
        public String unpackedHash;
        public boolean verified;

        public VerificationRecord(String fileName, String originalHash, String unpackedHash, boolean verified) {
            this.fileName = fileName;
            this.originalHash = originalHash;
            this.unpackedHash = unpackedHash;
            this.verified = verified;
        }
    }

    public FileUnpacker(String packFilePath, String outputDirectory, char[] password) {
        this.packFilePath = packFilePath;
        this.outputDirectory = outputDirectory;
        this.password = password;
    }

    public List<VerificationRecord> unpackingActivity() throws Exception {
        File packFile = new File(packFilePath);
        if (!packFile.exists()) {
            throw new FileNotFoundException("Package file not found.");
        }

        List<VerificationRecord> records = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(packFile);
             BufferedInputStream bis = new BufferedInputStream(fis)) {

            // 1. Validate Header Magic
            byte[] magic = new byte["SECUREPACK_V2".getBytes().length];
            int read = bis.read(magic);
            if (read != magic.length || !new String(magic).equals("SECUREPACK_V2")) {
                throw new SecurityException("Invalid package format or corrupted file.");
            }

            // 2. Read Salt & IV
            byte[] salt = new byte[CryptoEngine.SALT_LENGTH];
            byte[] iv = new byte[CryptoEngine.IV_LENGTH];
            bis.read(salt);
            bis.read(iv);

            // 3. Initialize Decryption
            SecretKey key = CryptoEngine.deriveKey(password, salt);
            Cipher cipher = CryptoEngine.getCipher(Cipher.DECRYPT_MODE, key, iv);

            try (CipherInputStream cis = new CipherInputStream(bis, cipher);
                 ObjectInputStream ois = new ObjectInputStream(cis)) {

                @SuppressWarnings("unchecked")
                List<FileManifest> manifests = (List<FileManifest>) ois.readObject();

                File outDir = new File(outputDirectory);
                if (!outDir.exists()) outDir.mkdirs();

                byte[] buffer = new byte[16384];

                for (FileManifest manifest : manifests) {
                    File targetFile = new File(outDir, manifest.getRelativePath());
                    targetFile.getParentFile().mkdirs();

                    long remaining = manifest.getFileSize();
                    try (FileOutputStream fos = new FileOutputStream(targetFile)) {
                        while (remaining > 0) {
                            int toRead = (int) Math.min(buffer.length, remaining);
                            int bytesRead = ois.read(buffer, 0, toRead);
                            if (bytesRead == -1) break;
                            fos.write(buffer, 0, bytesRead);
                            remaining -= bytesRead;
                        }
                    }

                    // 4. SHA-256 Verification
                    String currentHash = CryptoEngine.calculateSHA256(targetFile);
                    boolean isMatch = manifest.getSha256Checksum().equalsIgnoreCase(currentHash);
                    records.add(new VerificationRecord(
                        manifest.getRelativePath(),
                        manifest.getSha256Checksum(),
                        currentHash,
                        isMatch
                    ));
                }
            }
        }
        return records;
    }
}