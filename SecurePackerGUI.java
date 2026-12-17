import java.awt.*;
import java.io.File;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SecurePackerGUI extends JFrame {

    public SecurePackerGUI() {
        setTitle("Secure File Packer & Integrity Verifier");
        setSize(780, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Pack Files", createPackPanel());
        tabbedPane.addTab("Unpack & Verify", createUnpackPanel());

        add(tabbedPane);
    }

    private JPanel createPackPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtFolder = new JTextField(25);
        JButton btnBrowseFolder = new JButton("Browse Folder");
        JTextField txtOutPack = new JTextField(25);
        JButton btnBrowsePack = new JButton("Save As");
        JPasswordField txtPass = new JPasswordField(25);
        JButton btnPack = new JButton("Pack & Encrypt");

        btnBrowseFolder.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                txtFolder.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        });

        btnBrowsePack.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                txtOutPack.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        });

        btnPack.addActionListener(e -> {
            String folder = txtFolder.getText().trim();
            String packFile = txtOutPack.getText().trim();
            char[] pass = txtPass.getPassword();

            if (folder.isEmpty() || packFile.isEmpty() || pass.length == 0) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                FilePacker packer = new FilePacker(folder, packFile, pass);
                packer.packingActivity();
                JOptionPane.showMessageDialog(this, "Files successfully packed and encrypted with SHA-256 manifests.", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Packing failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; panel.add(new JLabel("Source Directory:"), gbc);
        gbc.gridx = 1; panel.add(txtFolder, gbc);
        gbc.gridx = 2; panel.add(btnBrowseFolder, gbc);

        gbc.gridx = 0; gbc.gridy = 1; panel.add(new JLabel("Target Archive (.pak):"), gbc);
        gbc.gridx = 1; panel.add(txtOutPack, gbc);
        gbc.gridx = 2; panel.add(btnBrowsePack, gbc);

        gbc.gridx = 0; gbc.gridy = 2; panel.add(new JLabel("Encryption Password:"), gbc);
        gbc.gridx = 1; panel.add(txtPass, gbc);

        gbc.gridx = 1; gbc.gridy = 3; panel.add(btnPack, gbc);
        return panel;
    }

    private JPanel createUnpackPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel inputs = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtPack = new JTextField(25);
        JButton btnBrowsePack = new JButton("Select Archive");
        JTextField txtOutDir = new JTextField(25);
        JButton btnBrowseDir = new JButton("Select Destination");
        JPasswordField txtPass = new JPasswordField(25);
        JButton btnUnpack = new JButton("Decrypt & Verify");

        btnBrowsePack.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                txtPack.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        });

        btnBrowseDir.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                txtOutDir.setText(chooser.getSelectedFile().getAbsolutePath());
            }
        });

        String[] columns = {"File Name", "Expected SHA-256", "Extracted SHA-256", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);

        btnUnpack.addActionListener(e -> {
            String pack = txtPack.getText().trim();
            String dest = txtOutDir.getText().trim();
            char[] pass = txtPass.getPassword();

            if (pack.isEmpty() || dest.isEmpty() || pass.length == 0) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            tableModel.setRowCount(0);
            try {
                FileUnpacker unpacker = new FileUnpacker(pack, dest, pass);
                List<FileUnpacker.VerificationRecord> records = unpacker.unpackingActivity();

                boolean allPassed = true;
                for (FileUnpacker.VerificationRecord rec : records) {
                    tableModel.addRow(new Object[]{
                        rec.fileName,
                        rec.originalHash.substring(0, 10) + "...",
                        rec.unpackedHash.substring(0, 10) + "...",
                        rec.verified ? "VERIFIED" : "TAMPERED"
                    });
                    if (!rec.verified) allPassed = false;
                }

                if (allPassed) {
                    JOptionPane.showMessageDialog(this, "Unpacking complete. All file checksums verified!", "Audit Complete", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Integrity check failed on one or more files!", "Integrity Alert", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Decryption/Unpacking failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; panel.add(inputs, BorderLayout.NORTH);
        inputs.add(new JLabel("Archive File:"), gbc);
        gbc.gridx = 1; inputs.add(txtPack, gbc);
        gbc.gridx = 2; inputs.add(btnBrowsePack, gbc);

        gbc.gridx = 0; gbc.gridy = 1; inputs.add(new JLabel("Destination Folder:"), gbc);
        gbc.gridx = 1; inputs.add(txtOutDir, gbc);
        gbc.gridx = 2; inputs.add(btnBrowseDir, gbc);

        gbc.gridx = 0; gbc.gridy = 2; inputs.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; inputs.add(txtPass, gbc);

        gbc.gridx = 1; gbc.gridy = 3; inputs.add(btnUnpack, gbc);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new SecurePackerGUI().setVisible(true);
        });
    }
}