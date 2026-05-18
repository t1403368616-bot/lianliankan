package ui;
import javax.swing.*;
import java.awt.*;
import utils.UserAuth;
public class LoginDialog extends JDialog {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private boolean loginSucceeded = false;  // 登录是否成功
    private JLabel errorLabel;
    public LoginDialog(JFrame parent) {
        super(parent, "用户登录", true); // true 表示模态
        initUI();
        pack();
        setLocationRelativeTo(parent); // 居中显示
    }

    private void initUI() {
        // 使用 GridBagLayout 让界面整齐

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // 组件间距

        // 用户名标签与输入框
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("用户名:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        usernameField = new JTextField(15);
        panel.add(usernameField, gbc);

        // 密码标签与输入框
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("密   码:"), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST;
        passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        // 登录按钮
        gbc.gridx = 0; gbc.gridy = 2;
        loginButton = new JButton("登录");
        panel.add(loginButton, gbc);
        // 注册按钮
        gbc.gridx = 2; gbc.gridy = 2;
        registerButton = new JButton("注册");
        panel.add(registerButton, gbc);
        //提示
        gbc.gridx = 2; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        errorLabel = new JLabel("");
        panel.add(errorLabel, gbc);
        // 按钮事件
        loginButton.addActionListener(e -> performLogin());
        registerButton.addActionListener(e -> performregister());


        add(panel);
    }

    private void performLogin() {
        UserAuth userAuth = new UserAuth();
        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();
        String password_str = new String(password);
        if (userAuth.authenticate(username, password_str)) {
            loginSucceeded = true;

            dispose();
        } else {
            // 错误提示
            JOptionPane.showMessageDialog(this, "用户名或密码错误", "登录失败", JOptionPane.ERROR_MESSAGE);

            // 重置输入框
            passwordField.setText("");            // 清空密码
            usernameField.setText("");            // 如果希望保留用户名则注释掉这行
            usernameField.requestFocusInWindow(); // 光标回到用户名输入框
        }


    }
    private void performregister() {
        JFrame tempParent = new JFrame();
        RegisterDialog register=new RegisterDialog(   tempParent);
        register.setVisible(true);


    }

    public boolean isLoginSucceeded() {
        return loginSucceeded;
    }
}

