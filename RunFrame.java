package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import controller.CancelController;
import controller.RunController;
import controller.SearchController;

public class RunFrame extends JFrame {
    public RunFrame() {
        super("Executar");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JTextField tf = new JTextField();
        tf.setPreferredSize(new Dimension(480, 28));
        add(tf, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton ok = new JButton("OK");
        JButton cancel = new JButton("Cancelar");
        JButton search = new JButton("Procurar");
        buttons.add(ok);
        buttons.add(cancel);
        buttons.add(search);
        add(buttons, BorderLayout.SOUTH);

        ok.addActionListener(new RunController(tf, this));
        cancel.addActionListener(new CancelController(this));
        search.addActionListener(new SearchController(tf));

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RunFrame().setVisible(true));
    }
}