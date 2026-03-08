 import java.awt.*;

class MyGrid extends Frame {
    MyGrid() {
        setLayout(new GridLayout(2, 2));

        add(new Button("1"));
        add(new Button("2"));
        add(new Button("3"));
        add(new Button("4"));

        setSize(200, 200);
        setVisible(true);
         
    }

    public static void main(String args[]) {
        new MyGrid();
    }
}
