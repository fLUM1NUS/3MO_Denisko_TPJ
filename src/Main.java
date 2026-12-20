import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        // Аналог запуска в UI-потоке Android. Весь Swing создаётся только здесь!
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        // 1. Создаём окно (аналог Activity)
        JFrame frame = new JFrame("calc");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Завершать программу при закрытии окна
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null); // Центрировать окно на экране

        // 2. Создаём панель (контейнер) и задаём способ расположения элементов
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10,10));
        JPanel strL = new JPanel();
        strL.setLayout(new FlowLayout());
        JPanel btnsL = new JPanel();
        btnsL.setLayout(new GridLayout(4,4 ,5, 5));

        panel.add(strL, BorderLayout.NORTH);
        panel.add(btnsL, BorderLayout.SOUTH);

        JLabel str =  new JLabel();
        str.setHorizontalAlignment(JLabel.CENTER);
        strL.add(str);
        str.setText("");

        JButton btn1 = new JButton("1");
        JButton btn2 = new JButton("2");
        JButton btn3 = new JButton("3");
        JButton btnPlus = new JButton("+");
        JButton btn4 = new JButton("4");
        JButton btn5 = new JButton("5");
        JButton btn6 = new JButton("6");
        JButton btnMinus = new JButton("-");
        JButton btn7 = new JButton("7");
        JButton btn8 = new JButton("8");
        JButton btn9 = new JButton("9");
        JButton btnMulti = new JButton("*");
        JButton btnClear = new JButton("C");
        JButton btn0 = new JButton("0");
        JButton btnEnt = new JButton("►");
        JButton btnDiv = new JButton("/");

        btnsL.add(btn1);
        btnsL.add(btn2);
        btnsL.add(btn3);
        btnsL.add(btnPlus);
        btnsL.add(btn4);
        btnsL.add(btn5);
        btnsL.add(btn6);
        btnsL.add(btnMinus);
        btnsL.add(btn7);
        btnsL.add(btn8);
        btnsL.add(btn9);
        btnsL.add(btnMulti);
        btnsL.add(btnClear);
        btnsL.add(btn0);
        btnsL.add(btnEnt);
        btnsL.add(btnDiv);


        ActionListener commandListener = (e -> {
            String tstr = str.getText();
            str.setText(tstr + " " + e.getActionCommand() + " ");
        });
        ActionListener digitListener = (e -> {
           String tstr = str.getText();
           str.setText(tstr + e.getActionCommand());
        });
        btnEnt.addActionListener(e -> {
            String tstr = str.getText();
            str.setText(String.valueOf(calc(tstr)));
        });
        btnClear.addActionListener(e -> {
           str.setText("");
        });


        btn0.addActionListener(digitListener);
        btn1.addActionListener(digitListener);
        btn2.addActionListener(digitListener);
        btn3.addActionListener(digitListener);
        btn4.addActionListener(digitListener);
        btn5.addActionListener(digitListener);
        btn6.addActionListener(digitListener);
        btn7.addActionListener(digitListener);
        btn8.addActionListener(digitListener);
        btn9.addActionListener(digitListener);
        btn0.addActionListener(digitListener);

        btnMulti.addActionListener(commandListener);
        btnMinus.addActionListener(commandListener);
        btnPlus.addActionListener(commandListener);
        btnDiv.addActionListener(commandListener);



        // 4. Вешаем обработчик клика (в современной Java — через лямбду)
//        button.addActionListener(e -> {
//            String name = textField.getText().trim();
//            if (name.isEmpty()) {
//                JOptionPane.showMessageDialog(frame, "Поле пустое!", "Ошибка", JOptionPane.WARNING_MESSAGE);
//            } else {
//                resultLabel.setText("Привет, " + name + "!");
//            }
//        });

        // 5. Добавляем виджеты на панель, а панель — в окно

        frame.add(panel);

        // 6. Показываем окно (всегда в самом конце!)
        frame.setVisible(true);
    }

    public static double calc(String input) {
        String[] m =  input.split(" ");
        String command = m[1];
        double r = 0;
        switch (command) {
            case "*": r = Double.parseDouble(m[0]) * Double.parseDouble(m[2]); break;
            case "/": r = Double.parseDouble(m[0]) / Double.parseDouble(m[2]); break;
            case "+": r = Double.parseDouble(m[0]) + Double.parseDouble(m[2]); break;
            case "-": r = Double.parseDouble(m[0]) - Double.parseDouble(m[2]); break;
        }
        return r;
    }
}