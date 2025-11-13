package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import java.util.HashMap;
import net.proteanit.sql.DbUtils;

public class StudentFeeForm extends JFrame implements ActionListener {

    JComboBox<String> crollno;
    JComboBox<String> cbcourse, cbbranch, cbsemester;
    JLabel labeltotal, labelname, labelgender;
    JButton pay, back;

    // Constructor
    StudentFeeForm() {
        setSize(900, 500);
        setLocation(150, 50);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);
         setResizable(false);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/fee.jpg"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(400, 50, 500, 300);
        add(image);

        JLabel lblrollnumber = new JLabel("Select Roll No");
        lblrollnumber.setBounds(40, 60, 150, 20);
        lblrollnumber.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblrollnumber);

        crollno = new JComboBox<>();
        crollno.setBounds(200, 60, 150, 20);
        crollno.setEditable(true);
        add(crollno);
        // ✅ Validation for roll number input (only digits, max length 10)
        ((JTextField) crollno.getEditor().getEditorComponent()).addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String text = ((JTextField) crollno.getEditor().getEditorComponent()).getText();
                
                if (!Character.isDigit(c) || text.length() >= 10) {
                    e.consume(); // Prevents input
                }
            }
        });

        // Populate roll numbers
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT rollno FROM student");
            while (rs.next()) {
                crollno.addItem(rs.getString("rollno"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Name Section
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(40, 100, 150, 20);
        lblname.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblname);

        labelname = new JLabel();
        labelname.setBounds(200, 100, 150, 20);
        labelname.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(labelname);

        // Gender Section
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(40, 140, 150, 20);
        lblgender.setFont(new Font("serif", Font.BOLD, 20));
        add(lblgender);

        labelgender = new JLabel();
        labelgender.setBounds(200, 140, 150, 20);
        labelgender.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelgender);

        // Fetch and display student details based on roll number input
        crollno.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    Conn c = new Conn();
                    String selectedRollno = (String) crollno.getSelectedItem();
                    if (selectedRollno == null || selectedRollno.isEmpty()) {
                        labelname.setText("");
                        labelgender.setText("");
                        return;  // Prevent empty rollno from querying database
                    }

                    String query = "SELECT * FROM student WHERE rollno='" + selectedRollno + "'";
                    ResultSet rs = c.s.executeQuery(query);
                    if (rs.next()) {
                        labelname.setText(rs.getString("name"));
                        labelgender.setText(rs.getString("gender"));
                    } else {
                        labelname.setText("");
                        labelgender.setText("");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

       JLabel lblcourse = new JLabel("Course");
        lblcourse.setBounds(40,180,150,20);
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
cbcourse.setBounds(200,180,150,20);
cbcourse.setBackground(Color.WHITE);
add(cbcourse);
        
        JLabel lblbranch = new JLabel("Branch");
        lblbranch.setBounds(40,220,150,20);
        lblbranch.setFont(new Font("serif", Font.BOLD, 20));
        add(lblbranch);
        
        // Define branch JComboBox with initial values based on first course
cbbranch = new JComboBox(courseBranchMap.get(courses[0]));
cbbranch.setBounds(200,220,150,20);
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
        // Semester Section
        JLabel lblsemester = new JLabel("Semester");
        lblsemester.setBounds(40, 260, 150, 20);
        lblsemester.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lblsemester);

        String semester[] = {"Semester1", "Semester2", "Semester3", "Semester4", "Semester5", "Semester6", "Semester7", "Semester8"};
        cbsemester = new JComboBox<>(semester);
        cbsemester.setBounds(200, 260, 150, 20);
        cbsemester.setBackground(Color.WHITE);
        add(cbsemester);

        // Total Payable Section
        JLabel lbltotal = new JLabel("Total Payable");
        lbltotal.setBounds(40, 300, 150, 20);
        lbltotal.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(lbltotal);

        labeltotal = new JLabel();
        labeltotal.setBounds(200, 300, 150, 20);
        labeltotal.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(labeltotal);

        // Pay Button
        pay = new JButton("Pay Fee");
        pay.setBounds(80, 380, 100, 25);
        pay.setBackground(Color.green);
        pay.setForeground(Color.WHITE);
        pay.addActionListener(this);
        pay.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(pay);

        // Back Button
        back = new JButton("Back");
        back.setBounds(250, 380, 100, 25);
        back.setBackground(Color.red);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        back.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(back);

        // Automatically update total fee when semester is selected
        cbsemester.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                String course = (String) cbcourse.getSelectedItem();
                String semester = (String) cbsemester.getSelectedItem();
                try {
                    Conn c = new Conn();
                    ResultSet rs = c.s.executeQuery("SELECT * FROM fee WHERE course = '" + course + "'");
                    while (rs.next()) {
                        labeltotal.setText(rs.getString(semester));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        setVisible(true);
    }

    // Action listener for buttons
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == pay) {
            String rollno = (String) crollno.getSelectedItem();
            String course = (String) cbcourse.getSelectedItem();
            String semester = (String) cbsemester.getSelectedItem();
            String branch = (String) cbbranch.getSelectedItem();
            String name = labelname.getText();
            String gender = labelgender.getText();
            String total = labeltotal.getText();

            // Validation checks
            if (rollno == null || rollno.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a Roll No");
                return;
            }
            if (name == null || name.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Name is empty or invalid");
                return;
            }
            if (gender == null || gender.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Gender is empty or invalid");
                return;
            }
            if (course == null || course.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a Course");
                return;
            }
            if (branch == null || branch.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a Branch");
                return;
            }
            if (semester == null || semester.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a Semester");
                return;
            }
            if (total == null || total.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Total fee not calculated, please select semester");
                return;
            }

            // Insert payment details into database
            try {
                Conn c = new Conn();
                String query = "INSERT INTO collegefee VALUES('" + rollno + "', '" + name + "', '" + gender + "', '" + course + "', '" + branch + "', '" + semester + "', '" + total + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "College fee submitted successfully");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentFeeForm();
    }
}
