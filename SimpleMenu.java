 import javax.swing.*;

public class SimpleMenu {

    public static void main(String[] args) {

        
        JFrame frame = new JFrame("Amrutavhini Polytechnic Sangamner");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

         
        JMenuBar menuBar = new JMenuBar();

        
        JMenu About = new JMenu("About");
        JMenu College = new JMenu("College");
        JMenu help = new JMenu("Help");
        JMenu More = new JMenu("More");
         

        
        menuBar.add(About);
        menuBar.add(College);
        menuBar.add(help);
        menuBar.add(More);

 
        frame.setJMenuBar(menuBar);

        frame.setVisible(true);
    }
}
