package utils;


import java.io.PrintStream;
import java.io.*;
import java.util.Properties;

public class UserAuth {
    private static final String USER_FILE = "users.properties"; // 存储用户名=哈希密码
    private Properties users;

    public UserAuth() {
        users = new Properties();
        load();
    }

    // 从文件加载已有用户
    private void load() {
        File file = new File(USER_FILE);
        if (file.exists()) {
            try (FileInputStream fis = new FileInputStream(file)) {
                users.load(fis);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // 保存用户到文件
    private void save() {
        try (FileOutputStream fos = new FileOutputStream(USER_FILE)) {
            users.store(fos, "not");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    //注册
    public boolean register(String username, String password) {
        if (username == null || password == null || username.isEmpty()) return false;
        String storedusername = users.getProperty(username);
        if (storedusername != null) return false;
        users.setProperty(username,password);
        save();
        return true;
    }
    

    // 验证用户名和密码
    public boolean authenticate(String username, String password) {
        String storedusername = users.getProperty(username);
        System.out.println(storedusername);
        System.out.println("工作目录: " + System.getProperty("user.dir"));
        if (storedusername.equals(password)&&storedusername!=null) return true;
        else
        {
            return false;
        }


    }
}