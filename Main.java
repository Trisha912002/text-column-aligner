
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main extends JFrame {

    private JTextArea inputArea;
    private JTextArea outputArea;
    private JComboBox<String> delimiterBox;

    public Main() {
        setTitle("Text Column Aligner");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(new Color(240, 244, 250));

        JLabel title = new JLabel("Text Column Aligner", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(35, 65, 110));
        mainPanel.add(title, BorderLayout.NORTH);

        inputArea = new JTextArea(12, 40);
        outputArea = new JTextArea(12, 40);

        inputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setEditable(false);

        JScrollPane inputScroll = new JScrollPane(inputArea);
        JScrollPane outputScroll = new JScrollPane(outputArea);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        centerPanel.setOpaque(false);

        JPanel leftPanel = new JPanel(new BorderLayout(5, 5));
        leftPanel.setOpaque(false);
        leftPanel.add(new JLabel("Input Text"), BorderLayout.NORTH);
        leftPanel.add(inputScroll, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.setOpaque(false);
        rightPanel.add(new JLabel("Aligned Output"), BorderLayout.NORTH);
        rightPanel.add(outputScroll, BorderLayout.CENTER);

        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        controls.setOpaque(false);

        delimiterBox = new JComboBox<>(new String[]{
            "Comma (,)", "Tab", "Pipe (|)", "Space"
        });

        JButton alignButton = new JButton("Align Columns");
        JButton sampleButton = new JButton("Sample Data");
        JButton copyButton = new JButton("Copy Output");
        JButton clearButton = new JButton("Clear");

        alignButton.addActionListener(e -> alignColumns());
        sampleButton.addActionListener(e -> loadSample());
        copyButton.addActionListener(e -> copyOutput());
        clearButton.addActionListener(e -> clearAll());

        controls.add(new JLabel("Delimiter:"));
        controls.add(delimiterBox);
        controls.add(alignButton);
        controls.add(sampleButton);
        controls.add(copyButton);
        controls.add(clearButton);

        JPanel content = new JPanel(new BorderLayout(10, 15));
        content.setOpaque(false);
        content.add(centerPanel, BorderLayout.CENTER);
        content.add(controls, BorderLayout.SOUTH);

        mainPanel.add(content, BorderLayout.CENTER);
        add(mainPanel);
    }

    private String getDelimiter() {
        switch (delimiterBox.getSelectedIndex()) {
            case 0: return ",";
            case 1: return "\t";
            case 2: return "\\|";
            default: return " ";
        }
    }

    private void alignColumns() {
        String input = inputArea.getText();

        if (input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter some text first.",
                "Empty Input", JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String delimiter = getDelimiter();
        String[] lines = input.split("\\R");

        List<String[]> rows = new ArrayList<>();
        int columnCount = 0;

        for (String line : lines) {
            String[] fields = line.split(delimiter, -1);

            for (int i = 0; i < fields.length; i++) {
                fields[i] = fields[i].trim();
            }

            rows.add(fields);
            columnCount = Math.max(columnCount, fields.length);
        }

        int[] widths = new int[columnCount];

        for (String[] row : rows) {
            for (int i = 0; i < row.length; i++) {
                widths[i] = Math.max(widths[i], row[i].length());
            }
        }

        StringBuilder result = new StringBuilder();

        for (String[] row : rows) {
            for (int i = 0; i < columnCount; i++) {
                String value = i < row.length ? row[i] : "";
                result.append(String.format("%-" + (widths[i] + 3) + "s", value));
            }
            result.append("\n");
        }

        outputArea.setText(result.toString());
    }

    private void loadSample() {
        delimiterBox.setSelectedIndex(0);
        inputArea.setText(
            "Name,Department,City\n" +
            "Sravani,AI ML,Kavali\n" +
            "Ravi,IT,Chennai\n" +
            "Priya,HR,Hyderabad\n" +
            "John,Sales,Bangalore"
        );
        outputArea.setText("");
    }

    private void copyOutput() {
        String output = outputArea.getText();

        if (output.isEmpty()) {
            JOptionPane.showMessageDialog(this, "There is no output to copy.");
            return;
        }

        outputArea.selectAll();
        outputArea.copy();
        outputArea.select(0, 0);

        JOptionPane.showMessageDialog(this, "Output copied successfully!");
    }

    private void clearAll() {
        inputArea.setText("");
        outputArea.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.setVisible(true);
        });
    }
}
