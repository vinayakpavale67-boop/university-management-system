package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.regex.*;
import java.util.HashMap;

public class UpdateTeacher extends JFrame implements ActionListener {
    
    JTextField  tfaddress, tfphone, tfemail, tfEmpId;
    JLabel labelEmpId;
    JButton submit, cancel, search;
    JLabel labelname, labelfname, labeldob, labelx, labelxii, labelaadhar;
    JComboBox cbeducation,  cbdepartment;

    UpdateTeacher() {
        
        setSize(900, 620);
        setLocation(150, -1);
        setLayout(null);
         setResizable(false);
        
        JLabel heading = new JLabel("Update Teacher Details");
        heading.setBounds(50, 10, 500, 50);
        heading.setFont(new Font("Tahoma", Font.ITALIC, 35));
        add(heading);
        
        JLabel lblEmpId = new JLabel("Enter Staff Id");
        lblEmpId.setBounds(50, 100, 200, 20);
        lblEmpId.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblEmpId);
        
        tfEmpId = new JTextField();
        tfEmpId.setBounds(250, 100, 200, 20);
        add(tfEmpId);
        
        
         //validation
         tfEmpId .addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                
                // Allow only digits (0-9) and limit input to 10 digits
                if (!Character.isDigit(c) || tfEmpId .getText().length() >= 10) {
                    e.consume(); // Prevents input
                }
            }
        });


        // Labels for Teacher Details
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 150, 100, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);
        
        labelname = new JLabel();
        labelname.setBounds(200, 150, 150, 30);
        labelname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelname);
        
        JLabel lblfname = new JLabel("Gender");
        lblfname.setBounds(400, 150, 200, 30);
        lblfname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblfname);
        
        labelfname = new JLabel();
        labelfname.setBounds(600, 150, 150, 30);
        labelfname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelfname);
        
        JLabel lblrollno = new JLabel("Employee Id");
        lblrollno.setBounds(50, 200, 200, 30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);
        
        labelEmpId = new JLabel();
        labelEmpId.setBounds(200, 200, 200, 30);
        labelEmpId.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelEmpId);
        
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
        
        JLabel lbleducation = new JLabel("Qualification");
        lbleducation.setBounds(50, 400, 200, 30);
        lbleducation.setFont(new Font("serif", Font.BOLD, 20));
        add(lbleducation);
        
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
        
       

         String[] education = courseBranchMap.keySet().toArray(new String[0]);
        cbeducation = new JComboBox(education);
        cbeducation.setBounds(200, 400, 150, 30);
        cbeducation.setBackground(Color.WHITE);
       
        add(cbeducation);

        
         JLabel lbldepartment = new JLabel("Department");
        lbldepartment.setBounds(400, 400, 200, 30);
        lbldepartment.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldepartment);
        
        // Define branch JComboBox with initial values based on first course
cbdepartment = new JComboBox(courseBranchMap.get(education  [0]));
cbdepartment.setBounds(600, 400, 150, 30);
cbdepartment.setBackground(Color.WHITE);
add(cbdepartment);  

// Add ItemListener to update branches dynamically when course changes
cbeducation.addItemListener(new ItemListener() {
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            String selectedCourse = (String) cbeducation.getSelectedItem();
            cbdepartment.setModel(new DefaultComboBoxModel<>(courseBranchMap.get(selectedCourse)));
        }
    }
});
        // Add ActionListener to fetch details when empId is typed or Enter is pressed
        tfEmpId.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                searchEmployee();
            }
        });

        // Add Search Button for Employee ID
        search = new JButton("Search");
        search.setBounds(500, 100, 120, 30);
        search.setBackground(Color.BLACK);
        search.setForeground(Color.WHITE);
        search.addActionListener(this);
        search.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(search);
        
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
        
        // Add ActionListener for Enter Key to submit form when user presses Enter on any input field
        this.getRootPane().setDefaultButton(submit); 
        // This will trigger the submit button on Enter
        
         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fac.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(900, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(-5, -1, 900, 700);
        add(image);
        
        
        setVisible(true);
        
        
        
    }

    // Method to search for the employee by ID
    private void searchEmployee() {
        try {
            Conn c = new Conn();
            String empId = tfEmpId.getText();
            String query = "select * from teacher where empId='" + empId + "'";
            ResultSet rs = c.s.executeQuery(query);
            if (rs.next()) {
                labelname.setText(rs.getString("name"));
                labelfname.setText(rs.getString("Gender"));
                labeldob.setText(rs.getString("dob"));
                tfaddress.setText(rs.getString("address"));
                tfphone. setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                labelx.setText(rs.getString("class_x"));
                labelxii.setText(rs.getString("class_xii"));
                labelaadhar.setText(rs.getString("aadhar"));
                labelEmpId.setText(rs.getString("empId"));
                 
             String course = rs.getString("education");
                    String branch = rs.getString("department");
                    cbeducation.setSelectedItem(course);
                    cbdepartment.setSelectedItem(branch);
            
            
            } else {
                JOptionPane.showMessageDialog(null, "Employee ID not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String empId = labelEmpId.getText();
            String address = tfaddress.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String education = (String) cbeducation.getSelectedItem();
            String department = (String) cbdepartment.getSelectedItem();
            
            // Validation checks
            if (address.isEmpty() || phone.isEmpty() || email.isEmpty() || education.isEmpty() || department.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be filled out!");
                return;
            }
            
            // Check if phone number is numeric
            if (!phone.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(null, "Phone number must be numeric!");
                return;
            }
            if (!address.matches("^[a-zA-Z\\s]+$")) {
                JOptionPane.showMessageDialog(null, "Invalid Address!");
                return;
            }
            
            // Validate email format
            String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
            Pattern pattern = Pattern.compile(emailRegex);
            Matcher matcher = pattern.matcher(email);
            if (!matcher.matches()) {
                JOptionPane.showMessageDialog(null, "Invalid email format!");
                return;
            }
            
            try {
                String query = "update teacher set address='" + address + "', phone='" + phone + "', email='" + email + "', education='" + education + "', department='" + department + "' where empId='" + empId + "'";
                Conn con = new Conn();
                con.s.executeUpdate(query);
                
                JOptionPane.showMessageDialog(null, "Teacher Details Updated Successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == search) {
            searchEmployee();  // Search employee when "Search" button is clicked
        } else {
            setVisible(false);
        }
    }
    
    public static void main(String[] args) {
        new UpdateTeacher();
    }
}
