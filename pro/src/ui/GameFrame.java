package ui;

import model.Cell;
import model.GameBoard;
import model.Position;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame{
    int width;
    int height;
    String title;
    StatusPanel statusPanel;
    ControlPanel controlPanel;
    public GameFrame(String title, int width, int height) {
        super(title);
        this.setResizable(true);
        int size = 3;
        Cell[][] board = new Cell[size + 2][size + 2];
        for (int i = 0; i < size + 2; i++) {
            for (int j = 0; j < size + 2; j++) {
                if (i == 0 || i == size + 1 || j == 0 || j == size + 1) {
                    board[i][j] = new Cell(new Position(i, j), true, 0); /// 边框
                }
            }
        }
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                board[i][j] = new Cell(new Position(i, j), false, 1);
            }
        }
        BoardPanel boardPanel = new BoardPanel(new GameBoard(5, 5, board), 100, 0, 1000, 800);
        this.title = title;
        this.width = width;
        this.height = height;
        this.setLayout(null);
        this.setSize(width, height);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.statusPanel = new StatusPanel(0, 0, 1000, 50);
        this.controlPanel = new ControlPanel(statusPanel, 0, 600, 1000, 100);
        this.add(this.statusPanel);
        this.add(this.controlPanel);
        this.add(boardPanel);
    }

    public class LoginFrame extends JFrame {
        public static void createAndShowGUI() {
            // 2. 创建一个顶层容器 (JFrame)
            JFrame frame = new JFrame("用户登录");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 必设，否则程序不会完全退出
            frame.setSize(400, 300); // 设置窗口大小

            // 3. 创建一个中间容器 (JPanel) 并添加到Frame
            JPanel panel = new JPanel(new BorderLayout());
            frame.add(panel);

            // 4. 创建原子组件
            JLabel label = new JLabel("Hello, Swing!", SwingConstants.CENTER); // 居中显示的标签
            JButton button = new JButton("点击我");

            // 5. 将原子组件添加到面板
            panel.add(label, BorderLayout.CENTER);
            panel.add(button, BorderLayout.SOUTH);

            // 6. 显示窗口
            frame.setVisible(true);
        }
    }
}
