 import javax.swing.*;
 public class SimpleChoice{
    public static void main(String[] args)
    {
        JFrame f = new JFrame("simple example");
        f.setSize(250,200);
        f.setLayout(null);
        JRadioButton r1 = new JRadioButton("yes");
        JRadioButton r2 = new JRadioButton("no");
        r1.setBounds(20,20,80,30);
        r2.setBounds(20,50,80,30);
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        JCheckBox c1 = new JCheckBox( "java");
        JCheckBox c2 = new JCheckBox( "python");
        c1.setBounds(20,90,80,30);
        c2.setBounds(20,120,80,30);
        f.add(r1);
        f.add(r2);
        f.add(c1);
        f.add(c2);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
 }
