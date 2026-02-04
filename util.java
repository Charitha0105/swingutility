import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleSwingCalculator {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField textField = new JTextField();
        textField.setFont(new Font("Arial", Font.BOLD, 24));
        textField.setEditable(false);

        JButton addBtn = new JButton("+");
        JButton subBtn = new JButton("-");
        JButton mulBtn = new JButton("*");
        JButton divBtn = new JButton("/");
        JButton clearBtn = new JButton("C");
        JButton equalsBtn = new JButton("=");

        JTextField num1Field = new JTextField();
        JTextField num2Field = new JTextField();

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

        panel.add(new JLabel("Number 1"));
        panel.add(num1Field);
        panel.add(new JLabel("Number 2"));
        panel.add(num2Field);
        panel.add(addBtn);
        panel.add(subBtn);
        panel.add(mulBtn);
        panel.add(divBtn);

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        bottomPanel.add(clearBtn);
        bottomPanel.add(equalsBtn);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(textField, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        final double[] result = new double[1];
        final char[] operator = new char[1];

        ActionListener opListener = e -> {
            operator[0] = e.getActionCommand().charAt(0);
            result[0] = Double.parseDouble(num1Field.getText());
        };

        addBtn.addActionListener(opListener);
        subBtn.addActionListener(opListener);
        mulBtn.addActionListener(opListener);
        divBtn.addActionListener(opListener);

        equalsBtn.addActionListener(e -> {
            double num2 = Double.parseDouble(num2Field.getText());
            double res = 0;

            switch (operator[0]) {
                case '+': res = result[0] + num2; break;
                case '-': res = result[0] - num2; break;
                case '*': res = result[0] * num2; break;
                case '/':
                    if (num2 == 0) {
                        textField.setText("Error");
                        return;
                    }
                    res = result[0] / num2;
                    break;
            }
            textField.setText(String.valueOf(res));
        });

        clearBtn.addActionListener(e -> {
            num1Field.setText("");
            num2Field.setText("");
            textField.setText("");
        });

        frame.setVisible(true);
    }
}
