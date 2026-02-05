import javax.swing.*;
import java.awt.*;

public class AdvisorGUI extends JFrame {

    private JComboBox<String> personalityBox;
    private JTextArea outputArea;
    private JTextField amountField;

    public AdvisorGUI() {
        setTitle("Multi-Personality Financial Advisor");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        personalityBox = new JComboBox<>(new String[]{
                "Conservative Advisor",
                "Balanced Advisor",
                "Aggressive Advisor"
        });

        amountField = new JTextField(10);
        JButton adviseButton = new JButton("Get Advice");

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        adviseButton.addActionListener(e -> giveAdvice());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Investment Amount:"));
        topPanel.add(amountField);
        topPanel.add(personalityBox);
        topPanel.add(adviseButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        setVisible(true);
    }

    private void giveAdvice() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            Advisor advisor;

            String choice = (String) personalityBox.getSelectedItem();

            if (choice.equals("Conservative Advisor")) {
                advisor = new ConservativeAdvisor();
            } else if (choice.equals("Balanced Advisor")) {
                advisor = new BalancedAdvisor();
            } else {
                advisor = new AggressiveAdvisor();
            }

            outputArea.setText(advisor.getAdvice(amount));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
        }
    }
}
