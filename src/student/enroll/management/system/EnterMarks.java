package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class EnterMarks extends JFrame implements ActionListener {

    
    JComboBox cbsemester;
    JTextField tfsub1, tfsub2, tfsub3, tfsub4, tfsub5, tfmarks1, tfmarks2, tfmarks3, tfmarks4, tfmarks5;
    JButton cancel, submit;
    JComboBox<String> crollno;

    EnterMarks() {

        setSize(1000, 500);
        setLocation(100, 100);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);
         setResizable(false);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/exam.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500, 40, 400, 300);
        add(image);

        JLabel heading = new JLabel("Enter Marks of Student");
        heading.setBounds(50, 0, 500, 50);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblrollnumber = new JLabel("Select Roll Number");
        lblrollnumber.setBounds(50, 70, 150, 20);
        add(lblrollnumber);

        crollno = new JComboBox<>();
        crollno.setBounds(200, 70, 150, 20);
        crollno.setEditable(true);
        add(crollno);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            while (rs.next()) {
                crollno.addItem(rs.getString("rollno"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lblsemester = new JLabel("Select Semester");
        lblsemester.setBounds(50, 110, 150, 20);
        add(lblsemester);

        String semester[] = {"1st Semester", "2nd Semester", "3rd Semester", "4th Semester", "5th Semester", "6th Semester", "7th Semester", "8th Semester"};
        cbsemester = new JComboBox(semester);
        cbsemester.setBounds(200, 110, 150, 20);
        cbsemester.setBackground(Color.WHITE);
        add(cbsemester);

        JLabel lblentersubject = new JLabel("Enter Subject");
        lblentersubject.setBounds(100, 150, 200, 40);
        add(lblentersubject);

        JLabel lblentermarks = new JLabel("Enter Marks");
        lblentermarks.setBounds(320, 150, 200, 40);
        add(lblentermarks);

        tfsub1 = new JTextField();
        tfsub1.setBounds(50, 200, 200, 20);
        add(tfsub1);
        // validation
        tfsub1.addKeyListener(new KeyAdapter() {
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        
        // Allow only letters (A-Z, a-z) and spaces
        if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
            e.consume(); // Prevents input
        }
    }
});

        tfsub2 = new JTextField();
        tfsub2.setBounds(50, 230, 200, 20);
        add(tfsub2);
        
        // validation
        tfsub1.addKeyListener(new KeyAdapter() {
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        
        // Allow only letters (A-Z, a-z) and spaces
        if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
            e.consume(); // Prevents input
        }
    }
});

        tfsub3 = new JTextField();
        tfsub3.setBounds(50, 260, 200, 20);
        add(tfsub3);
        
        // validation
        tfsub1.addKeyListener(new KeyAdapter() {
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        
        // Allow only letters (A-Z, a-z) and spaces
        if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
            e.consume(); // Prevents input
        }
    }
});

        tfsub4 = new JTextField();
        tfsub4.setBounds(50, 290, 200, 20);
        add(tfsub4);
        
        // validation
        tfsub1.addKeyListener(new KeyAdapter() {
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        
        // Allow only letters (A-Z, a-z) and spaces
        if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
            e.consume(); // Prevents input
        }
    }
});

        tfsub5 = new JTextField();
        tfsub5.setBounds(50, 320, 200, 20);
        add(tfsub5);
        
        // validation
        tfsub1.addKeyListener(new KeyAdapter() {
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        
        // Allow only letters (A-Z, a-z) and spaces
        if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
            e.consume(); // Prevents input
        }
    }
});

        tfmarks1 = new JTextField();
        tfmarks1.setBounds(250, 200, 200, 20);
        add(tfmarks1);
        
         tfmarks1.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 3 digits
                if (!Character.isDigit(c) || tfmarks1.getText().length() >= 3) {
                    e.consume(); // Prevents input
                }
            }
        });

        tfmarks2 = new JTextField();
        tfmarks2.setBounds(250, 230, 200, 20);
        add(tfmarks2);
        
          tfmarks2.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 3 digits
                if (!Character.isDigit(c) || tfmarks2.getText().length() >= 3) {
                    e.consume(); // Prevents input
                }
            }
        });

        tfmarks3 = new JTextField();
        tfmarks3.setBounds(250, 260, 200, 20);
        add(tfmarks3);
        
          tfmarks3.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 3 digits
                if (!Character.isDigit(c) || tfmarks3.getText().length() >= 3) {
                    e.consume(); // Prevents input
                }
            }
        });

        tfmarks4 = new JTextField();
        tfmarks4.setBounds(250, 290, 200, 20);
        add(tfmarks4);
        
          tfmarks4.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 3 digits
                if (!Character.isDigit(c) || tfmarks4.getText().length() >= 3) {
                    e.consume(); // Prevents input
                }
            }
        });

        tfmarks5 = new JTextField();
        tfmarks5.setBounds(250, 320, 200, 20);
        add(tfmarks5);
        
          tfmarks5.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 3 digits
                if (!Character.isDigit(c) || tfmarks5.getText().length() >= 3) {
                    e.consume(); // Prevents input
                }
            }
        });

        submit = new JButton("Submit");
        submit.setBounds(70, 360, 150, 25);
        submit.setBackground(Color.green);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);

        cancel = new JButton("Back");
        cancel.setBounds(280, 360, 150, 25);
        cancel.setBackground(Color.red );
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            // Validate all fields
            String rollno = (String) crollno.getSelectedItem();
            String semester = cbsemester.getSelectedItem().toString();
            String sub1 = tfsub1.getText().trim();
            String sub2 = tfsub2.getText().trim();
            String sub3 = tfsub3.getText().trim();
            String sub4 = tfsub4.getText().trim();
            String sub5 = tfsub5.getText().trim();
            String marks1 = tfmarks1.getText().trim();
            String marks2 = tfmarks2.getText().trim();
            String marks3 = tfmarks3.getText().trim();
            String marks4 = tfmarks4.getText().trim();
            String marks5 = tfmarks5.getText().trim();
            
           
            
            try {
    Conn c = new Conn();
    ResultSet rs = c.s.executeQuery("SELECT rollno FROM student");
    while (rs.next()) {
        crollno.addItem(rs.getString("rollno"));
    }
} catch (Exception e) {
    e.printStackTrace();
}



            // Validation for empty fields
            if (rollno.isEmpty() || semester.isEmpty() || sub1.isEmpty() || sub2.isEmpty() || sub3.isEmpty() || sub4.isEmpty() || sub5.isEmpty() ||
                    marks1.isEmpty() || marks2.isEmpty() || marks3.isEmpty() || marks4.isEmpty() || marks5.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be filled out.");
                return;
            }
            
            

            // Validate marks
            if (!isValidMarks(marks1) || !isValidMarks(marks2) || !isValidMarks(marks3) || !isValidMarks(marks4) || !isValidMarks(marks5)) {
                JOptionPane.showMessageDialog(null, "Marks must be numeric and between 0 and 80.");
                return;
            }

            try {
                Conn c = new Conn();

                String query1 = "insert into subject values('" + rollno + "', '" + semester + "', '" + sub1 + "', '" + sub2 + "', '" + sub3 + "', '" + sub4 + "', '" + sub5 + "')";
                String query2 = "insert into marks values('" + rollno + "', '" + semester + "', '" + marks1 + "', '" + marks2 + "', '" + marks3 + "', '" + marks4 + "', '" + marks5 + "')";

                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null, "Marks Inserted Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    private boolean isValidMarks(String marks) {
        try {
            int mark = Integer.parseInt(marks);
            return (mark >= 0 && mark <= 80);
        }   catch (NumberFormatException e) {
              return false;
        }
    }

    public static void main(String[] args) {
        new EnterMarks();
    }
}
