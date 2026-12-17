import java.io.*;
import java.nio.file.*;
import java.util.*;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.SecretKey;

public class FilePacker {
    private final String sourceDir;
    private final String destinationPack;
    private final char[] password;

    public FilePacker(String sourceDir, String destinationPack, char[] password) {
        this.sourceDir = sourceDir;
        this.destinationPack = destinationPack;
        this.password = password;
    }

    public void packingActivity() throws Exception {
        File dir = new File(sourceDir);
        if (!dir.exists() || !dir.isDirectory()) {
            throw new IllegalArgumentException("Source folder does not exist or is not a directory.");
        }

        List<File> filesToPack = new ArrayList<>();
        collectFiles(dir, filesToPack);

        // 1. Build Manifests with SHA-256
        List<FileManifest> manifests = new ArrayList<>();
        Path rootPath = dir.toPath();
        for (File f : filesToPack) {
            String relPath = rootPath.relativize(f.toPath()).toString();
            String hash = CryptoEngine.calculateSHA256(f);
            manifests.add(new FileManifest(relPath, f.length(), hash));
        }

        // 2. Setup Security Tokens (Salt + IV)
        byte[] salt = CryptoEngine.generateRandomBytes(CryptoEngine.SALT_LENGTH);
        byte[] iv = CryptoEngine.generateRandomBytes(CryptoEngine.IV_LENGTH);
        SecretKey key = CryptoEngine.deriveKey(password, salt);
        Cipher cipher = CryptoEngine.getCipher(Cipher.ENCRYPT_MODE, key, iv);

        // 3. Write Archive
        try (FileOutputStream fos = new FileOutputStream(destinationPack);
             BufferedOutputStream bos = new BufferedOutputStream(fos)) {
            
            // Write Magic Identifier + Salt + IV
            bos.write("SECUREPACK_V2".getBytes());
            bos.write(salt);
            bos.write(iv);
            bos.flush();

            // Stream Cipher payload
            try (CipherOutputStream cos = new CipherOutputStream(bos, cipher);
                 ObjectOutputStream oos = new ObjectOutputStream(cos)) {
                
                // Write Manifest Metadata
                oos.writeObject(manifests);
                oos.flush();

                // Write Raw File Streams
                byte[] buffer = new byte[16384];
                for (File f : filesToPack) {
                    try (FileInputStream fis = new FileInputStream(f)) {
                        int bytesRead;
                        while ((bytesRead = fis.read(buffer)) != -1) {
                            oos.write(buffer, 0, bytesRead);
                        }
                    }
                    oos.flush();
                }
            }
        }
    }

    private void collectFiles(File dir, List<File> fileList) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    collectFiles(file, fileList);
                } else {
                    fileList.add(file);
                }
            }
        }
    }
}