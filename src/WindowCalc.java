import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class WindowCalc extends JFrame {
    JTextField display;
    double num1, num2, result;
    String operador;

    public WindowCalc() {
        setTitle("Calculator");
        setSize(600, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.BLACK);
        
        JPanel panelDisplay = new JPanel();
        panelDisplay.setLayout(new BorderLayout());
        panelDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panelDisplay.setBackground(Color.BLACK);

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 80));
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelDisplay.add(display, BorderLayout.CENTER);
        add(panelDisplay, BorderLayout.NORTH);
        
        JButton button0 = new JButton("0");
        JButton button1 = new JButton("1");
        JButton button2 = new JButton("2");
        JButton button3 = new JButton("3");
        JButton button4 = new JButton("4");
        JButton button5 = new JButton("5");
        JButton button6 = new JButton("6");
        JButton button7 = new JButton("7");
        JButton button8 = new JButton("8");
        JButton button9 = new JButton("9");

        JButton btnResult = new JButton("=");
        btnResult.setFont(new Font("Arial", Font.BOLD, 50));
        btnResult.setBackground(Color.green);

        JButton btnDelete = new JButton("del");
        btnDelete.setFont(new Font("Arial", Font.BOLD, 40));
        btnDelete.setBackground(Color.RED);
        
        JButton btnSoma= new JButton("+");
        btnSoma.setFont(new Font("Arial", Font.BOLD, 50));
        btnSoma.setBackground(Color.LIGHT_GRAY);

        JButton btnSubt = new JButton("-");
        btnSubt.setFont(new Font("Arial", Font.BOLD, 50));
        btnSubt.setBackground(Color.LIGHT_GRAY);

        JButton btnMulti = new JButton("x");
        btnMulti.setFont(new Font("Arial", Font.BOLD, 50));
        btnMulti.setBackground(Color.LIGHT_GRAY);

        JButton btnDiv = new JButton("/");
        btnDiv.setFont(new Font("Arial", Font.BOLD, 50));
        btnDiv.setBackground(Color.LIGHT_GRAY);
        
        JPanel panelDisplayBtn = new JPanel();
        panelDisplayBtn.setLayout(new BorderLayout());
        panelDisplayBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        panelDisplayBtn.setBackground(Color.BLACK);

        JPanel panelBtn = new JPanel();
        panelBtn.setLayout(new GridLayout(4, 4, 10, 10));
        panelBtn.setBackground(Color.BLACK);

        panelDisplayBtn.add(panelBtn, BorderLayout.CENTER);
        add(panelDisplayBtn, BorderLayout.CENTER);
        
        panelBtn.add(button1);
        panelBtn.add(button2);
        panelBtn.add(button3);
        panelBtn.add(btnSoma);
        
        panelBtn.add(button4);
        panelBtn.add(button5);
        panelBtn.add(button6);
        panelBtn.add(btnSubt);
        
        panelBtn.add(button7);
        panelBtn.add(button8);
        panelBtn.add(button9);
        panelBtn.add(btnMulti);
        
        panelBtn.add(button0);
        panelBtn.add(btnResult);
        panelBtn.add(btnDelete);
        panelBtn.add(btnDiv);
        
        
        JButton[] buttons = {
            button0, button1, button2, button3, button4,
            button5, button6, button7, button8, button9
        };

        for(JButton btn : buttons) {
            btn.setFont(new Font("Arial", Font.BOLD, 50));
            btn.setBackground(Color.ORANGE);

            String num = btn.getText();
            btn.addActionListener(e -> {
                display.setText(display.getText() + num);
            });
        }

        btnSoma.addActionListener(e -> {
            if(!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operador = "+";
                display.setText("");
            }
        });

        btnSubt.addActionListener(e -> {
            if(!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operador = "-";
                display.setText("");
            }
        });

        btnMulti.addActionListener(e -> {
            if(!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operador = "*";
                display.setText("");
            }
        });

        btnDiv.addActionListener(e -> {
            if(!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operador = "/";
                display.setText("");
            }
        });

        btnResult.addActionListener(e -> {
            num2 = Double.parseDouble(display.getText());
            result = 0;

            switch (operador) {
                case "+": {
                    result = num1 + num2;
                    break;
                }
                case "-": {
                    result = num1 - num2;
                    break;
                }
                case "*": {
                    result = num1 * num2;
                    break;
                }
                case "/": {
                    if(num2 == 0) {
                        display.setText("Erro");
                        return;
                    }
                    result = num1 / num2;
                    break;
                }
                case "": {
                    return;
                }
            }

            DecimalFormat decimalF = new DecimalFormat("#.###");

            display.setText(decimalF.format(result));
        });

        btnDelete.addActionListener(e -> {
            String num = display.getText();
            if(num.length() > 0) {
                display.setText(num.substring(0, num.length() - 1));
            }
        });
    }

    public static void main(String[] args) {
        WindowCalc wc = new WindowCalc();
        wc.setVisible(true);
    }
}
