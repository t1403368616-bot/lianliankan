package ui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class OptionDialog extends JDialog {
    private JButton newgame;
    private JButton con;

    public OptionDialog(JFrame parent) {
        super(parent, "用户选择", true); // true 表示模态
        initUI();

        pack();
        setSize(400, 300);
        setLocationRelativeTo(parent); // 居中显示
    }

    private void initUI() {
        // 使用 GridBagLayout 让界面整齐
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 7, 5, 7); // 组件间距
        gbc.gridx = 2;
        gbc.gridy = 2;
        newgame = new JButton("新游戏");
        panel.add(newgame, gbc);
        gbc.gridx = 2;
        gbc.gridy = 3;
        con = new JButton("继续游戏");
        panel.add(con, gbc);

        newgame.addActionListener(e -> performnewgame());
        con.addActionListener(e -> performcon());
        getContentPane().add(panel);

    }
    private void performnewgame() {
        dispose();
        GameFrame frame = new GameFrame("连连看", 1000, 600);//
         frame.repaint();

    }
    private void performcon() {
        JFileChooser fileChooser = new JFileChooser();
        // 设置为仅选择文件，不能选择目录
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        // 可选：添加文件过滤器（例如只显示 .txt 文件）
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("文本文件 (*.txt)", "txt"));

        // 显示打开文件对话框，等待用户操作
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            // 用户点击了“打开”或“确认”
            java.io.File selectedFile = fileChooser.getSelectedFile();
            // 读取文件内容（使用 NIO Files 简洁可靠）
            try {
                String content = Files.readString(Path.of(selectedFile.getAbsolutePath()));
                //textArea.setText(content);
            } catch (IOException ex) {
                // 发生错误时弹窗提示
                JOptionPane.showMessageDialog(this,
                        "读取文件失败：" + ex.getMessage(),
                        "错误",
                        JOptionPane.ERROR_MESSAGE);
            }
        } // 用户取消了则什么都不做
    }
    }
