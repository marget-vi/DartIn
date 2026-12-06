package DartIn_App;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Home extends Window{
    //Login or register
    private JPanel pMain;

    private JButton btnLogin;
    private JButton btnRegister;
    private JButton btnQuit;
    private JLabel lblBar;
    private JLabel lblDescription;
    private JPanel pBar;
    private JPanel pBtnQuit;
    private JPanel pLogo;
    private JLabel lblLogo;
    private JPanel pBtns;

    public Home(){
        super();
        setContentPane(pMain);

        ImageIcon original = (ImageIcon) lblLogo.getIcon();
        Image scaled = original.getImage().getScaledInstance(300, -1, Image.SCALE_SMOOTH);
        lblLogo.setIcon(new ImageIcon(scaled));

        ((RoundedBtns) btnLogin).setBorderColor(new Color(230, 238, 248));
        ((RoundedBtns) btnQuit).setBorderColor(new Color(230, 238, 248));
        ((RoundedBtns) btnRegister).setBorderColor(new Color(21, 106, 50));

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Login().setVisible(true);
                setVisible(false);
            }
        });


        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Register().setVisible(true);
                setVisible(false);
            }
        });

        btnQuit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
        btnLogin = new RoundedBtns("Log in", 50);
        btnRegister = new RoundedBtns("Register", 50);
        btnQuit = new RoundedBtns("Quit", 50);
    }
}
