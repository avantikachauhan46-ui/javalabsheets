// Question 8: Create a basic Swing Notepad with JTextArea and a menu bar containing File -> New, Open, Save and Exit.

import javax.swing.*;
import java.io.*;

public class Q08_SimpleNotepadSwing extends JFrame {
    public Q08_SimpleNotepadSwing() {
        setTitle("Simple Swing Notepad");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea();
        add(new JScrollPane(textArea));

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem miNew = new JMenuItem("New");
        JMenuItem miOpen = new JMenuItem("Open");
        JMenuItem miSave = new JMenuItem("Save");
        JMenuItem miExit = new JMenuItem("Exit");

        fileMenu.add(miNew); fileMenu.add(miOpen); fileMenu.add(miSave); fileMenu.addSeparator(); fileMenu.add(miExit);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        miNew.addActionListener(e -> textArea.setText(""));
        miExit.addActionListener(e -> System.exit(0));

        miOpen.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try (BufferedReader br = new BufferedReader(new FileReader(fc.getSelectedFile()))) {
                    textArea.read(br, null);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error opening file.");
                }
            }
        });

        miSave.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try (FileWriter fw = new FileWriter(fc.getSelectedFile())) {
                    textArea.write(fw);
                    JOptionPane.showMessageDialog(this, "File Saved Successfully!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error saving file.");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Q08_SimpleNotepadSwing();
    }
}
