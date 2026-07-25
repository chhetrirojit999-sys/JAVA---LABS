package Unit11;

import javax.swing.*;

    public class Lab2 {

        public static void main(String[] args) {

            JFrame frame = new JFrame("Menu Example");
            frame.setSize(400,300);

            JMenuBar menuBar = new JMenuBar();

            JMenu fileMenu = new JMenu("File");
            JMenu editMenu = new JMenu("Edit");

            JMenuItem newItem = new JMenuItem("New");
            JMenuItem openItem = new JMenuItem("Open");
            JMenuItem exitItem = new JMenuItem("Exit");

            fileMenu.add(newItem);
            fileMenu.add(openItem);
            fileMenu.add(exitItem);

            menuBar.add(fileMenu);
            menuBar.add(editMenu);

            frame.setJMenuBar(menuBar);
            frame.setVisible(true);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
    }

