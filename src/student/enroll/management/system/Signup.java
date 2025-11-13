package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.*;
import com.toedter.calendar.JDateChooser;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.Period;
import java.util.Date;
import java.sql.*;
import java.util.HashMap;

public class Signup extends JFrame implements ActionListener {

    JTextField tfusername, tfname, tfemail, tfmobile;
    JPasswordField tfpassword;
    JComboBox<String> genderBox;
    JButton signup, login;
    JDateChooser dcdob;

    Signup() {
        setTitle("Signup Page");
        setLayout(null);
        getContentPane().setBackground(Color.ORANGE);
         setResizable(false);

        // Heading
        JLabel heading = new JLabel("Create Account", SwingConstants.CENTER);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        heading.setBounds(350, 20, 300, 30);
        add(heading);

        // Full Name
        JLabel lblname = new JLabel("Full Name:");
        lblname.setBounds(350, 80, 120, 25);
        lblname.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblname);

        tfname = new JTextField();
        tfname.setBounds(510, 80, 250, 30);
        tfname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(tfname);
        
        tfname.addKeyListener(new KeyAdapter() {
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        
        // Allow only letters (A-Z, a-z) and spaces
        if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
            e.consume(); // Prevents input
        }
    }
});
        

        // Username
        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(350, 130, 120, 25);
        lblusername.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblusername);

        tfusername = new JTextField();
        tfusername.setBounds(510, 130, 250, 30);
        tfusername.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(tfusername);

        // Password
        JLabel lblpassword = new JLabel("Password:");
        lblpassword.setBounds(350, 180, 120, 25);
        lblpassword.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblpassword);

        tfpassword = new JPasswordField();
        tfpassword.setBounds(510, 180, 250, 30);
        tfpassword.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(tfpassword);

        // Email
        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(350, 230, 120, 25);
        lblemail.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblemail);

        tfemail = new JTextField();
        tfemail.setBounds(510, 230, 250, 30);
        tfemail.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(tfemail);

        // Date of Birth
        JLabel lbldob = new JLabel("Date of Birth:");
        lbldob.setBounds(350, 280, 120, 25);
        lbldob.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lbldob);

        dcdob = new JDateChooser();
        dcdob.setBounds(510, 280, 250, 30);
        dcdob.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(dcdob);

        // Mobile Number
        JLabel lblmobile = new JLabel("Mobile No:");
        lblmobile.setBounds(350, 330, 120, 25);
        lblmobile.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblmobile);

        tfmobile = new JTextField();
        tfmobile.setBounds(510, 330, 250, 30);
        tfmobile.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(tfmobile);
        // ✅ Mobile number restriction: Only allow 10 digits
        tfmobile.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 10 digits
                if (!Character.isDigit(c) || tfmobile.getText().length() >= 10) {
                    e.consume(); // Prevents input
                }
            }
        });

        // Gender
        JLabel lblgender = new JLabel("Gender:");
        lblgender.setBounds(350, 380, 120, 25);
        lblgender.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblgender);

        String genderOptions[] = {"Male", "Female", "Other"};
        genderBox = new JComboBox<>(genderOptions);
        genderBox.setBounds(510, 380, 250, 30);
        genderBox.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(genderBox);

        // Signup Button
        signup = new JButton("Signup");
        signup.setBounds(350, 450, 150, 40);
        signup.setBackground(Color.green);
        signup.setForeground(Color.WHITE);
        signup.setFont(new Font("Tahoma", Font.BOLD, 18));
        signup.addActionListener(this);
        add(signup);

        // Login Button
        login = new JButton("Login");
        login.setBounds(600, 450, 150, 40);
        login.setBackground(Color.RED);
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Tahoma", Font.BOLD, 18));
        login.addActionListener(this);
        add(login);
        
         // Background Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/signup1.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(300, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, -5, 300, 600);
        add(image);

        setSize(800, 550);
        setLocation(180, 50);
        setVisible(true);
    }
    
    public boolean isValidDob(String dob){
        {
    try {
        Date selectedDate = dcdob.getDate(); // Get selected date
        if (selectedDate == null) return false;

        LocalDate dobDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate today = LocalDate.now();
        
        return Period.between(dobDate, today).getYears() >= 16;
    } catch (Exception e) {
        return false; // Invalid date format
    }
}
    }
    
    

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == signup) {
            String name = tfname.getText().trim();
            String username = tfusername.getText().trim();
            String password = new String(tfpassword.getPassword()).trim();
            String email = tfemail.getText().trim();
            String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText().trim();
            String mobile = tfmobile.getText().trim();
            String gender = (String) genderBox.getSelectedItem();

            // Validation checks
            if (name.isEmpty() || username.isEmpty() || password.isEmpty() || email.isEmpty() || dob.isEmpty() || mobile.isEmpty() || gender.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields.");
                return;
            }

            // Full Name validation (only letters and spaces)
            if (!name.matches("^[a-zA-Z\\s]+$")) {
                JOptionPane.showMessageDialog(null, "Invalid name! Only alphabets and spaces are allowed.");
                return;
            }

            // Email validation
            if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
                JOptionPane.showMessageDialog(null, "Invalid email format! Example: example@mail.com");
                return;
            }
            
             if (!isValidDob(dob)) {
                JOptionPane.showMessageDialog(null, "Student must be at least 16 years old.");
                return;
            }
             
            

           
            
            

            try {
                String query = "insert into signup values ('" + name + "', '" + username + "', '" + password + "', '" + email + "', '" + dob + "', '" + mobile + "', '" + gender + "')";

                Conn con = new Conn();
                con.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Signup Successful!");
                setVisible(true);
               
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == login) {
            setVisible(false);
            
        }
    }
    

    public static void main(String[] args) {
        new Signup();
    }
}
