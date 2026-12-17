import java.io.Serializable;

public class FileManifest implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String relativePath;
    private final long fileSize;
    private final String sha256Checksum;

    public FileManifest(String relativePath, long fileSize, String sha256Checksum) {
        this.relativePath = relativePath;
        this.fileSize = fileSize;
        this.sha256Checksum = sha256Checksum;
    }

    public String getRelativePath() { return relativePath; }
    public long getFileSize() { return fileSize; }
    public String getSha256Checksum() { return sha256Checksum; }
}