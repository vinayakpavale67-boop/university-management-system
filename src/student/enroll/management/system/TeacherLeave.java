package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class TeacherLeave extends JFrame implements ActionListener {

    Choice cleave, ctime;
    JDateChooser dcdate;
    JButton submit, cancel;
    JComboBox<String> cEmpId;
    JLabel labelname;

    TeacherLeave() {

        setSize(500, 550);
        setLocation(300, 50);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);
         setResizable(false);

        JLabel heading = new JLabel("Apply Leave (Teacher)");
        heading.setBounds(40, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        heading.setForeground(Color.ORANGE);
        add(heading);

        JLabel lblEmpId = new JLabel("Search by Staff Id");
        lblEmpId.setBounds(60, 70, 150, 20);
        lblEmpId.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblEmpId);

        cEmpId = new JComboBox<>();
        cEmpId.setBounds(60, 100, 200, 20);
        cEmpId.setEditable(true);
        add(cEmpId);
        // ✅ Validation for roll number input (only digits, max length 10)
        ((JTextField) cEmpId.getEditor().getEditorComponent()).addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String text = ((JTextField) cEmpId.getEditor().getEditorComponent()).getText();
                
                if (!Character.isDigit(c) || text.length() >= 10) {
                    e.consume(); // Prevents input
                }
            }
        });

        labelname = new JLabel();
        labelname.setBounds(60, 150, 200, 25);
        labelname.setFont(new Font("Tahoma", Font.PLAIN, 15));
        add(labelname);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60, 130, 200, 20);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);

        // Fetch teacher IDs to populate the JComboBox
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from teacher");
            while (rs.next()) {
                cEmpId.addItem(rs.getString("empid"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(60, 180, 200, 20);
        lbldate.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lbldate);

        dcdate = new JDateChooser();
        dcdate.setBounds(60, 210, 200, 25);
        add(dcdate);

        JLabel lbltime = new JLabel("Time Duration");
        lbltime.setBounds(60, 340, 200, 20);
        lbltime.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lbltime);

        ctime = new Choice();
        ctime.setBounds(60, 370, 200, 20);
        ctime.add("Full Day");
        ctime.add("Half Day");
        add(ctime);

        JLabel lblleave = new JLabel("Leave Type");
        lblleave.setBounds(60, 260, 200, 20);
        lblleave.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblleave);

        cleave = new Choice();
        cleave.setBounds(60, 290, 200, 20);
        cleave.add("DL");
        cleave.add("CL");
        cleave.add("EL");
        cleave.add("Half CL");
        
        add(cleave);

        // Set name for the selected employee ID
        cEmpId.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    Conn c = new Conn();
                    String query = "select * from teacher where empid='" + cEmpId.getSelectedItem() + "'";
                    ResultSet rs = c.s.executeQuery(query);
                    if (rs.next()) {
                        labelname.setText(rs.getString("name"));
                    } else {
                        labelname.setText("");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        // Submit and Cancel buttons
        submit = new JButton("Submit");
        submit.setBounds(60, 470, 100, 25);
        submit.setBackground(Color.green);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(200, 470, 100, 25);
        cancel.setBackground(Color.red);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        // Add background image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/vinu.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600, 510, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(-5, -1, 600, 510);
        add(image);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String empId = (String) cEmpId.getSelectedItem();
            String date = ((JTextField) dcdate.getDateEditor().getUiComponent()).getText();
            String duration = ctime.getSelectedItem();
            String leaveType = cleave.getSelectedItem();
            String name = labelname.getText();

            // Validation checks for empty fields
            if (empId.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a Staff ID");
                return;
            }

            if (labelname.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Name not found for the selected Staff ID");
                return;
            }

            if (date.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a date");
                return;
            }

            if (duration.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select the time duration");
                return;
            }

            if (leaveType.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please select a leave type");
                return;
            }

            // Prepare the query for insertion into the database
            String query = "insert into teacherleave (empid, name,date, leave_type, duration) values('"
                            + empId + "', '" + name + "','" + date + "', '" + leaveType + "', '" + duration + "')";

            try {
                Conn c = new Conn();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Leave Confirmed");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false); // Close window when Cancel is clicked
        }
    }

    public static void main(String[] args) {
        new TeacherLeave();
    }
}
