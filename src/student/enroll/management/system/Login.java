package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class Login extends JFrame implements ActionListener, KeyListener {

    JButton login, cancel, signup;
    JTextField tfusername;
    JPasswordField tfpassword;
    JCheckBox showPassword;

    Login() {
        

    setTitle("Login - Student Enroll management System"); // Set window title
    getContentPane().setBackground(Color.WHITE);
    setLayout(null);
    setExtendedState(JFrame.MAXIMIZED_BOTH);  // Fullscreen mode
        setUndecorated(false);  // Set to true for borderless fullscreen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        
        
         JLabel heading = new JLabel("Welcome!", SwingConstants.CENTER);
    heading.setFont(new Font("bold", Font.BOLD, 30));
    heading.setBounds(350, 50, 500, 30); // Adjust position and size
    add(heading);

        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(450, 150, 100, 20);
        lblusername.setFont(new Font("bold", Font.BOLD, 20));
        lblusername.setBackground(Color.WHITE);
        add(lblusername);

        tfusername = new JTextField();
        tfusername.setBounds(600, 145, 150, 25);
        tfusername.addKeyListener(this);
        tfusername.setFont(new Font("bold", Font.BOLD, 15));
        add(tfusername);

        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(450, 200, 110, 50);
        lblpassword.setFont(new Font("bold", Font.BOLD, 20));
        add(lblpassword);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(600, 210, 150, 25);
        tfpassword.addKeyListener(this);
         tfpassword.setFont(new Font("bold", Font.BOLD, 15));
        add(tfpassword);

        // Show Password Checkbox
        showPassword = new JCheckBox("Show ");
        showPassword.setBounds(755, 210, 61, 25);
        showPassword.setBackground(Color.WHITE);
        showPassword.addActionListener(e -> {
            if (showPassword.isSelected()) {
                tfpassword.setEchoChar((char) 0);  // Show password
            } else {
                tfpassword.setEchoChar('●');  // Hide password
            }
        });
        add(showPassword);

        login = new JButton("Log in");
        login.setBounds(430, 300, 120, 30);
        login.setBackground(Color.green);
        login.setForeground(Color.white);
        login.addActionListener(this);
        login.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(login);

      
        signup = new JButton("Sign up");
        signup.setBounds(650, 300, 120, 30);
        signup.setBackground(Color.red);
        signup.setForeground(Color.white);
        signup.addActionListener(this);
        signup.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(signup);
        
         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/vina.png"));
        Image i2 = i1.getImage().getScaledInstance(1200, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(-5, -1, 1200, 700);
        add(image);

      

        setSize(1200, 620);
        setLocation(40, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            loginAction();
       
        } else if (ae.getSource() == signup) {
            setVisible(true);
            new Signup(); // Open the Signup window
        }
    }

    private void loginAction() {
        String username = tfusername.getText();
        String password = new String(tfpassword.getPassword());

        String query = "SELECT * FROM signup WHERE username='" + username + "' AND password='" + password + "'";

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(query);

            if (rs.next()) {
                setVisible(false);
                new Project();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password");
                setVisible(true);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void keyPressed(KeyEvent ke) {
        if (ke.getKeyCode() == KeyEvent.VK_ENTER) {
            loginAction();
        }
    }

    public void keyReleased(KeyEvent ke) {}
    public void keyTyped(KeyEvent ke) {}

    public static void main(String[] args) {
        new Login();
    }
}
