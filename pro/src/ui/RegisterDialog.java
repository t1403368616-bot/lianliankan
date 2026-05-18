package ui;
import javax.swing.*;
import java.awt.*;
import utils.UserAuth;
public class RegisterDialog  extends JDialog {

    private JTextField username;
    private JPasswordField password;
    private JPasswordField password2;
    private JButton registerButton;
    private boolean RegisterSucceeded = false;
    public RegisterDialog(JFrame parent) {
        super(parent, "用户注册", true); // true 表示模态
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

        // 用户名标签与输入框
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("用户名:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        username = new JTextField(15);
        panel.add(username, gbc);

        // 密码标签与输入框
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("密   码:"), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST;
        password = new JPasswordField(15);
        panel.add(password, gbc);
        //密码校验与输入
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("密   码:"), gbc);

        gbc.gridx = 1; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST;
        password2 = new JPasswordField(15);
        panel.add(password2, gbc);
        // 注册按钮
        gbc.gridx = 1; gbc.gridy = 3;
        registerButton = new JButton("注册");
        panel.add(registerButton, gbc);

        add(panel);
        registerButton.addActionListener(e -> performregister());

    }

    private void performregister() {
        String user = username.getText().trim();
        char[] pass = password.getPassword();
        String password = new String(pass);
        UserAuth userAuth = new UserAuth();
        if (userAuth.register(user, password)) {
            dispose();



        }
    }

}
