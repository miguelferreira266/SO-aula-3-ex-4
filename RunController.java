package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class RunController implements ActionListener {
    private final JTextField field;
    private final JFrame frame;

    public RunController(JTextField field, JFrame frame) {
        this.field = field;
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String os = System.getProperty("os.name").toLowerCase();
        if (!os.contains("win")) {
            JOptionPane.showMessageDialog(frame, "Exclusivo Windows.");
            return;
        }
        String path = field.getText();
        if (path == null || path.trim().isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Informe um caminho ou use Procurar.");
            return;
        }
        File f = new File(path.trim());
        if (!f.exists() || !f.isFile()) {
            JOptionPane.showMessageDialog(frame, "Arquivo inválido.");
            return;
        }
        String lower = f.getName().toLowerCase();
        if (!(lower.endsWith(".exe") || lower.endsWith(".bat") || lower.endsWith(".cmd") || lower.endsWith(".com"))) {
            JOptionPane.showMessageDialog(frame, "Selecione um executável do Windows (.exe, .bat, .cmd, .com).");
            return;
        }
        try {
            new ProcessBuilder(f.getAbsolutePath()).start();
            frame.dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "Falha ao executar: " + ex.getMessage());
        }
    }
}