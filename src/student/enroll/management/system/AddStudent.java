package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
import java.util.regex.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.Period;
import java.util.Date;
import java.sql.*;
import java.util.HashMap;

public class AddStudent extends JFrame implements ActionListener, KeyListener {
    
    JTextField tfname, tfaddress, tfphone, tfemail, tfx, tfxii, tfaadhar;
    JLabel labelrollno;
    JDateChooser dcdob;
    JComboBox cbcourse, cbbranch, cbgender;
    JButton submit, cancel;
    
    
    
    AddStudent() {
        
        setSize(900, 700);
        setLocation(150, 1);
        
        getContentPane().setBackground(Color.black);
        setLayout(null);
         setResizable(false);
        
        JLabel heading = new JLabel("New Student Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);
        
        JLabel lblname = new JLabel("Full Name");
        lblname.setBounds(50, 200, 200, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
       
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(200, 200, 150, 30);
        tfname.addKeyListener(this);  // Add KeyListener to trigger Enter press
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
        
        
        JLabel lblfname = new JLabel("Gender");
        lblfname.setBounds(400, 150, 200, 30);
        lblfname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblfname);
     
        String gender[] = {"Male", "Female"};
        cbgender = new JComboBox(gender);
        cbgender.setBounds(600, 150, 150, 30);
        cbgender.setBackground(Color.WHITE);
        cbgender.addKeyListener(this);
        add(cbgender);
        
        JLabel lblrollno = new JLabel("Roll Number");
        lblrollno.setBounds(50, 150, 120, 30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);
        
        labelrollno = new JLabel(generateNextEmpId());
        labelrollno.setBounds(200, 150, 150, 30);
        labelrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(labelrollno);
        
        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400, 200, 200, 30);
        lbldob.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldob);
        
        dcdob = new JDateChooser();
        dcdob.setBounds(600, 200, 150, 30);
        add(dcdob);
        
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(50, 250, 200, 30);
        lbladdress.setFont(new Font("serif", Font.BOLD, 20));
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(200, 250, 180, 30);
        tfaddress.addKeyListener(this);  // Add KeyListener to trigger Enter press
        add(tfaddress);
        
         
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(400, 250, 200, 30);
        lblphone.setFont(new Font("serif", Font.BOLD, 20));
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(600, 250, 150, 30);
        tfphone.addKeyListener(this);  // Add KeyListener to trigger Enter press
        add(tfphone);
        
        // ✅ Mobile number restriction: Only allow 10 digits
        tfphone.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 10 digits
                if (!Character.isDigit(c) || tfphone.getText().length() >= 10) {
                    e.consume(); // Prevents input
                }
            }
        });
        
        JLabel lblemail = new JLabel("Email Id");
        lblemail.setBounds(50, 300, 200, 30);
        lblemail.setFont(new Font("serif", Font.BOLD, 20));
        add(lblemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 300, 150, 30);
        tfemail.addKeyListener(this);  // Add KeyListener to trigger Enter press
        add(tfemail);
        
        JLabel lblx = new JLabel("Class X (%)");
        lblx.setBounds(400, 300, 200, 30);
        lblx.setFont(new Font("serif", Font.BOLD, 20));
        add(lblx);
        
        tfx = new JTextField();
        tfx.setBounds(600, 300, 150, 30);
        tfx.addKeyListener(this);  // Add KeyListener to trigger Enter press
        add(tfx);
         tfx.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 3 digits
                if (!Character.isDigit(c) || tfx.getText().length() >= 3) {
                    e.consume(); // Prevents input
                }
            }
        });
        
        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(50, 350, 200, 30);
        lblxii.setFont(new Font("serif", Font.BOLD, 20));
        add(lblxii);
        
        tfxii = new JTextField();
        tfxii.setBounds(200, 350, 150, 30);
        tfxii.addKeyListener(this);  // Add KeyListener to trigger Enter press
        add(tfxii);
         tfxii.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 3 digits
                if (!Character.isDigit(c) || tfxii.getText().length() >= 3) {
                    e.consume(); // Prevents input
                }
            }
        });
        
        JLabel lblaadhar = new JLabel("Aadhar Number");
        lblaadhar.setBounds(400, 350, 200, 30);
        lblaadhar.setFont(new Font("serif", Font.BOLD, 20));
        add(lblaadhar);
        
        
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(600, 350, 150, 30);
        tfaadhar.addKeyListener(this);  // Add KeyListener to trigger Enter press
        add(tfaadhar);
        
        // ✅ Mobile number restriction: Only allow 12 digits
        tfaadhar.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 12 digits
                if (!Character.isDigit(c) || tfaadhar.getText().length() >= 12) {
                    e.consume(); // Prevents input
                }
            }
        });
        
        JLabel lblcourse = new JLabel("Course");
        lblcourse.setBounds(50, 400, 200, 30);
        lblcourse.setFont(new Font("serif", Font.BOLD, 20));
        add(lblcourse);
        
        
        // Create a map to store course and corresponding branches
HashMap<String, String[]> courseBranchMap = new HashMap<>();
courseBranchMap.put("B.Tech", new String[]{"Computer Science", "Electronics", "Mechanical", "Civil", "IT"});
courseBranchMap.put("BBA", new String[]{"Finance", "Marketing", "HR"});
courseBranchMap.put("BCA", new String[]{"Software Development", "Networking", "Cyber Security"});
courseBranchMap.put("Bsc", new String[]{"Physics", "Mathematics", "Chemistry", "Biology"});
courseBranchMap.put("Msc", new String[]{"Physics", "Mathematics", "Chemistry", "Biology"});
courseBranchMap.put("MBA", new String[]{"Finance", "Marketing", "HR", "Operations Management"});
courseBranchMap.put("MCA", new String[]{"Software Engineering", "Data Science", "AI & ML"});
courseBranchMap.put("MCom", new String[]{"Accounting", "Finance", "Taxation"});
courseBranchMap.put("MA", new String[]{"English", "History", "Economics"});
courseBranchMap.put("BA", new String[]{"Political Science", "Sociology", "Psychology"});

        
       String[] courses = courseBranchMap.keySet().toArray(new String[0]);
cbcourse = new JComboBox(courses);
cbcourse.setBounds(200, 400, 150, 30);
cbcourse.setBackground(Color.WHITE);
add(cbcourse);
        
        JLabel lblbranch = new JLabel("Branch");
        lblbranch.setBounds(400, 400, 200, 30);
        lblbranch.setFont(new Font("serif", Font.BOLD, 20));
        add(lblbranch);
        
        // Define branch JComboBox with initial values based on first course
cbbranch = new JComboBox(courseBranchMap.get(courses[0]));
cbbranch.setBounds(600, 400, 150, 30);
cbbranch.setBackground(Color.WHITE);
add(cbbranch);

// Add ItemListener to update branches dynamically when course changes
cbcourse.addItemListener(new ItemListener() {
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            String selectedCourse = (String) cbcourse.getSelectedItem();
            cbbranch.setModel(new DefaultComboBoxModel<>(courseBranchMap.get(selectedCourse)));
        }
    }
});
        
        submit = new JButton("Submit");
        submit.setBounds(250, 550, 120, 30);
        submit.setBackground(Color.green);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);
        
        cancel = new JButton("Cancel");
        cancel.setBounds(450, 550, 120, 30);
        cancel.setBackground(Color.red);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);
          
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/ap.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(900, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(-5, -1, 900, 700);
        add(image);
     
        
        setVisible(true);
       
    }
    
    
    // Method to validate email using regular expression
    public boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9_+&-]+(?:\\.[a-zA-Z0-9_+&-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailPattern);
    }

    // Method to validate phone number (Assuming a valid phone number is 10 digits long)
    public boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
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
        
    
    // Method to validate if the name and address contain only valid characters (no special characters)
    // Method to validate the address (non-empty)
public boolean isValidAddress(String address) {
    return address.matches("^[a-zA-Z\\s]+$"); 
}
    // Method to validate if the name and address contain only valid characters (no special characters)
    public boolean isValidName(String name) {
    return name.matches("^[a-zA-Z\\s]+$");  // This regex ensures only letters and spaces
}
    
    // Method to validate percentages (between 0 and 100)
    public boolean isValidPercentage(String percentage) {
        try {
            double percent = Double.parseDouble(percentage);
            return percent >= 0 && percent <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    // Method to validate Aadhar number (Assuming it should be a 12-digit number)
    public boolean isValidAadhar(String aadhar) {
        return aadhar.matches("\\d{12}");
    }
 private String generateNextEmpId() {
    int nextEmpId = 1; // Default starting roll number

    try {
        Conn con = new Conn();
        String query = "SELECT rollno FROM student ORDER BY rollno DESC LIMIT 1";  // Get the latest roll number
        ResultSet rs = con.s.executeQuery(query);

        if (rs.next()) {
            int lastEmpId = Integer.parseInt(rs.getString("rollno"));
            nextEmpId = lastEmpId + 1; // Increment last Roll Number
            
            // Ensure roll number does not exceed the limit (adjust limit if necessary)
            if (nextEmpId > 10000) { 
                JOptionPane.showMessageDialog(null, "Maximum roll number limit reached (10000). Cannot add more students.");
                return "N/A";
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return String.valueOf(nextEmpId);
}


    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String name = tfname.getText();
            String fname = (String) cbgender.getSelectedItem();
            String rollno = labelrollno.getText();
            String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String x = tfx.getText();
            String xii = tfxii.getText();
            String aadhar = tfaadhar.getText();
            String course = (String) cbcourse.getSelectedItem();
            String branch = (String) cbbranch.getSelectedItem();

            // Validation
            if (name.isEmpty() || address.isEmpty() || dob.isEmpty() || phone.isEmpty() || email.isEmpty() || x.isEmpty() || xii.isEmpty() || aadhar.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields.");
                return;
            }

            if (!isValidPhone(phone)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid phone number.");
                return;
            }
             if (!isValidName(name)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid name.");
                return;
            }
            if (!isValidAddress(address)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid address.");
                return;
            }
            if (!isValidDob(dob)) {
                JOptionPane.showMessageDialog(null, "Student must be at least 16 years old.");
                return;
            }

            if (!isValidEmail(email)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid email address.");
                return;
            }

            if (!isValidPercentage(x)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid Class X percentage.");
                return;
            }

            if (!isValidPercentage(xii)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid Class XII percentage.");
                return;
            }

            if (!isValidAadhar(aadhar)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid Aadhar number.");
                return;
            }
            
            try {
                String query = "insert into student values('"+name+"', '"+fname+"', '"+rollno+"', '"+dob+"', '"+address+"', '"+phone+"', '"+email+"', '"+x+"', '"+xii+"', '"+aadhar+"', '"+course+"', '"+branch+"')";

                Conn con = new Conn();
                con.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Student Details Inserted Successfully");
                setVisible(false);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        else {
            setVisible(false);
        }
    }

    @Override
    public void keyTyped(KeyEvent ke) {}

    @Override
    public void keyPressed(KeyEvent ke) {
        if (ke.getKeyCode() == KeyEvent.VK_ENTER) {
            submit.doClick();  // Simulate button click when Enter key is pressed
        }
    }

    @Override
    public void keyReleased(KeyEvent ke) {}

    public static void main(String[] args) {
        new AddStudent();
    }
}
