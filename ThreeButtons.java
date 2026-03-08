import javax.swing.*;
public class ThreeButtons{
    public static void main(String[] args)
    {
        JFrame f = new JFrame("Three Buttons");
        f.setSize(250,150);
        f.setLayout(null);
        JButton b1 = new JButton("ok");
        JButton b2 = new JButton("reset");
        JButton b3 = new JButton("cancel");
        b1.setBounds(20,40,70,30);
        b2.setBounds(100,40,70,30);
        b3.setBounds(180,40,70,30);
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}