import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.ComponentOrientation;
import java.awt.Font;

public class CalculitorGUI {
    public static void main(String[] args) {
        // cree new JFrame pour l'interface graphique
        JFrame frame = new JFrame();

        //font
        Font font1 = new Font("Arial", Font.BOLD, 30);

        JButton button1 = new JButton("1");
        JButton button2 = new JButton("2");
        JButton button3 = new JButton("3");
        JButton button4 = new JButton("4");
        JButton button5 = new JButton("5");
        JButton button6 = new JButton("6");
        JButton button7 = new JButton("7");
        JButton button8 = new JButton("8");
        JButton button9 = new JButton("9");
        JButton button0 = new JButton("0");
        JButton buttonPlus = new JButton("+");
        JButton buttonMinus = new JButton("-");
        JButton buttonMultiply = new JButton("*");
        JButton buttonDivide = new JButton("/");
        JButton buttonEqual = new JButton("=");
        JButton buttonClear = new JButton("C");
        JButton buttonDot = new JButton(".");
        JButton buttonPercent = new JButton("%");
        JButton btnRemove = new JButton("<-");

        //Bounds dor all buttons
        button1.setBounds(50, 400, 100, 100);
        button2.setBounds(150, 400, 100, 100);
        button3.setBounds(250, 400, 100, 100);
        button4.setBounds(50, 300, 100, 100);
        button5.setBounds(150, 300, 100, 100);
        button6.setBounds(250, 300, 100, 100);
        button7.setBounds(50, 200, 100, 100);
        button8.setBounds(150, 200, 100, 100);
        button9.setBounds(250, 200, 100, 100);
        button0.setBounds(150, 500, 100, 100);
        buttonPlus.setBounds(350, 200, 100, 100);
        buttonMinus.setBounds(350, 300, 100, 100);
        buttonMultiply.setBounds(350, 400, 100, 100);
        buttonDivide.setBounds(350, 500, 100, 100);
        buttonEqual.setBounds(450, 500, 100, 100);
        buttonClear.setBounds(450, 200, 100, 100);
        buttonDot.setBounds(250, 500, 100, 100);
        buttonPercent.setBounds(450, 300, 100, 100);
        btnRemove.setBounds(450, 400, 100, 100);

        

        // set width and height of the frame
        frame.setSize(600, 600);

        frame.getContentPane().setBackground(java.awt.Color.LIGHT_GRAY);

        // set titre de la frame
        frame.setTitle("Calculitor");

        // set layout to null
        frame.setLayout(null);

        // set default close operation
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // create JLabel for old value
        JLabel oldvalue = new JLabel("4");
        // set bounds for the label
        oldvalue.setBounds(350, 5, 200, 25);
        // add the label to the frame

        // create JLabel for operation chosen
        JLabel operation = new JLabel("+");
        operation.setBounds(550, 5, 15, 25);

        // create JLabel for new Value
        JLabel newvalue = new JLabel("5");
        newvalue.setBounds(150, 2, 400, 100);
         //font size for newvalue
         newvalue.setFont(font1);
        newvalue.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        ;
        oldvalue.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        // add the labels to the frame

        frame.add(oldvalue);
        frame.add(operation);
        frame.add(newvalue);
        frame.add(button1);
        frame.add(button2);
        frame.add(button3);
        frame.add(button4);
        frame.add(button5);
        frame.add(button6);
        frame.add(button7);
        frame.add(button8);
        frame.add(button9);
        frame.add(button0);
        frame.add(buttonPlus);
        frame.add(buttonMinus);
        frame.add(buttonMultiply);
        frame.add(buttonDivide);
        frame.add(buttonEqual);
        frame.add(buttonClear);
        frame.add(buttonDot);
        frame.add(buttonPercent);
        frame.add(btnRemove);


        frame.setVisible(true);
    }
}
