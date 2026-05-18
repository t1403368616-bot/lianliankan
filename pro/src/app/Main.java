package app;

import ui.GameFrame;
import ui.LoginDialog;
import ui.OptionDialog;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame tempParent = new JFrame();
            LoginDialog login =new LoginDialog(tempParent);
            login.setVisible(true);
            if(login.isLoginSucceeded())
            {
                //GameFrame frame = new GameFrame("连连看", 1000, 600);//
                //frame.repaint();

                OptionDialog start= new OptionDialog(tempParent);
                start.setVisible(true);
            }






        });

    }
}
