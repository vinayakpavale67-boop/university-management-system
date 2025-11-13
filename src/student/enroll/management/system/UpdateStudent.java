package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.regex.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.Period;
import java.util.Date;
import java.sql.*;
import java.util.HashMap;

public class UpdateStudent extends JFrame implements ActionListener, KeyListener {

    JTextField tfaddress, tfphone, tfemail,  tfRollNo;
    JLabel labelrollno;
    JButton submit, cancel, search;
    JLabel labelname, labelgender, labeldob, labelx, labelxii, labelaadhar;
    JComboBox cbcourse, cbbranch;

    UpdateStudent() {
        setSize(900, 650);
        setLocation(150, 0);
        setLayout(null);
         setResizable(false);

        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(50, 10, 500, 50);
        heading.setFont(new Font("Tahoma", Font.ITALIC, 35));
        add(heading);

        JLabel lblrollnumber = new JLabel("Enter Roll Number");
        lblrollnumber.setBounds(50, 100, 200, 20);
        lblrollnumber.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblrollnumber);

        tfRollNo = new JTextField();
        tfRollNo.setBounds(250, 100, 200, 30);
        add(tfRollNo);
         //validation
         tfRollNo.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 10 digits
                if (!Character.isDigit(c) || tfRollNo.getText().length() >= 10) {
                    e.consume(); // Prevents input
                }
            }
        });

        search = new JButton("Search");
        search.setBounds(480, 100, 120, 30);
        search.setBackground(Color.BLACK);
        search.setForeground(Color.WHITE);
        search.addActionListener(this);
        search.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(search);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 150, 100, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);

        labelname = new JLabel();
        labelname.setBounds(200, 150, 150, 30);
        labelname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelname);

        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(400, 150, 200, 30);
        lblgender.setFont(new Font("serif", Font.BOLD, 20));
        add(lblgender);

        labelgender = new JLabel();
        labelgender.setBounds(600, 150, 150, 30);
        labelgender.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelgender);

        JLabel lblrollno = new JLabel("Roll Number");
        lblrollno.setBounds(50, 200, 200, 30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);

        labelrollno = new JLabel();
        labelrollno.setBounds(200, 200, 200, 30);
        labelrollno.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelrollno);

        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400, 200, 200, 30);
        lbldob.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldob);

        labeldob = new JLabel();
        labeldob.setBounds(600, 200, 150, 30);
        labeldob.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labeldob);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(50, 250, 200, 30);
        lbladdress.setFont(new Font("serif", Font.BOLD, 20));
        add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setBounds(200, 250, 150, 30);
        add(tfaddress);
         tfaddress.addKeyListener(new KeyAdapter() {
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        
        // Allow only letters (A-Z, a-z) and spaces
        if (!Character.isLetter(c) && !Character.isWhitespace(c)) {
            e.consume(); // Prevents input
        }
    }
});

        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(400, 250, 200, 30);
        lblphone.setFont(new Font("serif", Font.BOLD, 20));
        add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(600, 250, 150, 30);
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
        add(tfemail);

        JLabel lblx = new JLabel("Class X (%)");
        lblx.setBounds(400, 300, 200, 30);
        lblx.setFont(new Font("serif", Font.BOLD, 20));
        add(lblx);

        labelx = new JLabel();
        labelx.setBounds(600, 300, 150, 30);
        labelx.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelx);

        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(50, 350, 200, 30);
        lblxii.setFont(new Font("serif", Font.BOLD, 20));
        add(lblxii);

        labelxii = new JLabel();
        labelxii.setBounds(200, 350, 150, 30);
        labelxii.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelxii);

        JLabel lblaadhar = new JLabel("Aadhar Number");
        lblaadhar.setBounds(400, 350, 200, 30);
        lblaadhar.setFont(new Font("serif", Font.BOLD, 20));
        add(lblaadhar);

        labelaadhar = new JLabel();
        labelaadhar.setBounds(600, 350, 150, 30);
        labelaadhar.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelaadhar);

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

        submit = new JButton("Update");
        submit.setBounds(250, 500, 120, 30);
        submit.setBackground(Color.green);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 500, 120, 30);
        cancel.setBackground(Color.red);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        // Adding KeyListener to fields
        tfRollNo.addKeyListener(this);
        tfaddress.addKeyListener(this);
        tfphone.addKeyListener(this);
        tfemail.addKeyListener(this);
        cbcourse.addKeyListener(this);
        cbbranch.addKeyListener(this);
         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/ap.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(900, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(-5, -1, 900, 700);
        add(image);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String rollno = tfRollNo.getText();
            if (!rollno.isEmpty()) {
                try {
                    Conn c = new Conn();
                    String query = "select * from student where rollno='" + rollno + "'";
                    ResultSet rs = c.s.executeQuery(query);
                    if (rs.next()) {
                        labelname.setText(rs.getString("name"));
                        labelgender.setText(rs.getString("gender"));
                        labeldob.setText(rs.getString("dob"));
                        tfaddress.setText(rs.getString("address"));
                        tfphone.setText(rs.getString("phone"));
                        tfemail.setText(rs.getString("email"));
                        labelx.setText(rs.getString("class_x"));
                        labelxii.setText(rs.getString("class_xii"));
                        labelaadhar.setText(rs.getString("aadhar"));
                        labelrollno.setText(rs.getString("rollno"));
                        String course = rs.getString("course");
                    String branch = rs.getString("branch");
                    cbcourse.setSelectedItem(course);
                    cbbranch.setSelectedItem(branch);
                        
                        

                    } else {
                        JOptionPane.showMessageDialog(null, "Student not found with the provided Roll Number");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Please enter a Roll Number");
            }
        }

        if (ae.getSource() == submit) {
            String rollno = labelrollno.getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String course = (String) cbcourse.getSelectedItem();
            String branch = (String) cbbranch.getSelectedItem();

            // Validate fields
            if (address.isEmpty() || phone.isEmpty() || email.isEmpty() || course.isEmpty() || branch.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields are required.");
                return;
            }

            // Validate phone number (simple validation for numeric input)
            if (!phone.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(null, "Please enter a valid 10-digit phone number.");
                return;
            }

            // Validate email
            if (!isValidEmail(email)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid email address.");
                return;
            }
             if (!isValidAddress(address)) {
                JOptionPane.showMessageDialog(null, "Please enter a valid  address.");
                return;
            }

            try {
                String query = "update student set address='" + address + "', phone='" + phone + "', email='" + email + "', course='" + course + "', branch='" + branch + "' where rollno='" + rollno + "'";
                Conn con = new Conn();
                con.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Student Details Updated Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }

    // Email validation method
    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }
    // Method to validate the address (non-empty)
public boolean isValidAddress(String address) {
    return address.matches("^[a-zA-Z\\s]+$"); 
}

    // Handle KeyListener events (Enter key)
    public void keyPressed(KeyEvent ke) {
        if (ke.getKeyCode() == KeyEvent.VK_ENTER) {
            submit.doClick(); // Simulate button click
        }
    }

    public void keyReleased(KeyEvent ke) {
    }

    public void keyTyped(KeyEvent ke) {
    }

    public static void main(String[] args) {
        new UpdateStudent();
    }
}
