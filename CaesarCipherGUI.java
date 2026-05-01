import javax.swing.*;
import java.awt.*;

public class CaesarCipherGUI {

    // Encrypt method
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                ch = (char) ((ch - base + shift) % 26 + base);
            }
            result.append(ch);
        }
        return result.toString();
    }

    // Decrypt method
    public static String decrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                ch = (char) ((ch - base - shift + 26) % 26 + base);
            }
            result.append(ch);
        }
        return result.toString();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Caesar Cipher Smart GUI");
        frame.setSize(500, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Components
        JLabel msgLabel = new JLabel("Enter Message:");
        JTextField messageField = new JTextField(25);

        JLabel shiftLabel = new JLabel("Shift (0-25):");
        JTextField shiftField = new JTextField(5);

        JButton encryptBtn = new JButton("Encrypt");
        JButton decryptBtn = new JButton("Decrypt");
        JButton autoBtn = new JButton("Encrypt → Decrypt");
        JButton clearBtn = new JButton("Clear");

        JLabel note = new JLabel("Note: Use Decrypt only for encrypted text");

        JTextArea resultArea = new JTextArea(6, 35);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        // Add components
        frame.add(msgLabel);
        frame.add(messageField);
        frame.add(shiftLabel);
        frame.add(shiftField);
        frame.add(encryptBtn);
        frame.add(decryptBtn);
        frame.add(autoBtn);
        frame.add(clearBtn);
        frame.add(note);
        frame.add(scrollPane);

        // Encrypt
        encryptBtn.addActionListener(e -> {
            try {
                String message = messageField.getText();
                int shift = Integer.parseInt(shiftField.getText());

                if (shift < 0 || shift > 25) {
                    resultArea.setText("Shift must be between 0 and 25.");
                    return;
                }

                resultArea.setText("Encrypted: " + encrypt(message, shift));

            } catch (Exception ex) {
                resultArea.setText("Invalid shift value!");
            }
        });

        // Decrypt
        decryptBtn.addActionListener(e -> {
            try {
                String message = messageField.getText();
                int shift = Integer.parseInt(shiftField.getText());

                if (shift < 0 || shift > 25) {
                    resultArea.setText("Shift must be between 0 and 25.");
                    return;
                }

                resultArea.setText("Decrypted: " + decrypt(message, shift));

            } catch (Exception ex) {
                resultArea.setText("Invalid shift value!");
            }
        });

        // 🔁 Auto Encrypt → Decrypt
        autoBtn.addActionListener(e -> {
            try {
                String message = messageField.getText();
                int shift = Integer.parseInt(shiftField.getText());

                if (shift < 0 || shift > 25) {
                    resultArea.setText("Shift must be between 0 and 25.");
                    return;
                }

                String encrypted = encrypt(message, shift);
                String decrypted = decrypt(encrypted, shift);

                resultArea.setText(
                        "Encrypted: " + encrypted +
                                "\nDecrypted: " + decrypted
                );

            } catch (Exception ex) {
                resultArea.setText("Invalid shift value!");
            }
        });

        // Clear
        clearBtn.addActionListener(e -> {
            messageField.setText("");
            shiftField.setText("");
            resultArea.setText("");
        });

        frame.setVisible(true);
    }
}