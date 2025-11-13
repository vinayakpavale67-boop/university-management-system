package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class StudentDetails extends JFrame implements ActionListener {

    JComboBox<String> crollno, ccourse, cbranch;
    JTable table;
    JButton search, print, update, add, cancel;
    JLabel totalLabel;

    StudentDetails() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setResizable(false);
        
       totalLabel = new JLabel("Total Students: 0");
totalLabel.setBounds(20, 620, 200, 30);
totalLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
add(totalLabel);

        JLabel heading = new JLabel("Search by Roll Number");
        heading.setBounds(20, 20, 150, 20);
        add(heading);

        crollno = new JComboBox<>();
        crollno.setBounds(180, 20, 150, 20);
        crollno.setEditable(true);
        add(crollno);

        ((JTextField) crollno.getEditor().getEditorComponent()).addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String text = ((JTextField) crollno.getEditor().getEditorComponent()).getText();

                if (!Character.isDigit(c) || text.length() >= 10) {
                    e.consume();
                }
            }
        });

        // 🔽 NEW: Course and Branch dropdowns
        JLabel courseLabel = new JLabel("Course");
        courseLabel.setBounds(350, 20, 100, 20);
        add(courseLabel);

        ccourse = new JComboBox<>();
        ccourse.setBounds(420, 20, 150, 20);
        add(ccourse);

        JLabel branchLabel = new JLabel("Branch");
        branchLabel.setBounds(590, 20, 100, 20);
        add(branchLabel);

        cbranch = new JComboBox<>();
        cbranch.setBounds(660, 20, 150, 20);
        add(cbranch);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            while (rs.next()) {
                crollno.addItem(rs.getString("rollno"));
                String course = rs.getString("course");
                String branch = rs.getString("branch");
                if (((DefaultComboBoxModel<String>) ccourse.getModel()).getIndexOf(course) == -1)
                    ccourse.addItem(course);
                if (((DefaultComboBoxModel<String>) cbranch.getModel()).getIndexOf(branch) == -1)
                    cbranch.addItem(branch);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 1200, 600);
        add(jsp);

        search = new JButton("Search");
        search.setBounds(20, 70, 80, 20);
        search.addActionListener(this);
        search.setBackground(Color.cyan);
        add(search);

        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        print.setBackground(Color.yellow);
        add(print);

        add = new JButton("Add");
        add.setBounds(220, 70, 80, 20);
        add.addActionListener(this);
        add.setBackground(Color.green);
        add(add);

        update = new JButton("Update");
        update.setBounds(320, 70, 80, 20);
        update.addActionListener(this);
        update.setBackground(Color.MAGENTA);
        add(update);

        cancel = new JButton("Cancel");
        cancel.setBounds(420, 70, 80, 20);
        cancel.addActionListener(this);
        cancel.setBackground(Color.red);
        add(cancel);

        setSize(1280, 700);
        setLocation(0, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String rollno = (String) crollno.getSelectedItem();
            String course = (String) ccourse.getSelectedItem();
            String branch = (String) cbranch.getSelectedItem();

            StringBuilder query = new StringBuilder("select * from student where 1=1");

            if (rollno != null && !rollno.trim().isEmpty())
                query.append(" and rollno = '").append(rollno).append("'");
            if (course != null && !course.trim().isEmpty())
                query.append(" and course = '").append(course).append("'");
            if (branch != null && !branch.trim().isEmpty())
                query.append(" and branch = '").append(branch).append("'");

            try {
                Conn c = new Conn();
                
                ResultSet rs = c.s.executeQuery(query.toString());
                table.setModel(DbUtils.resultSetToTableModel(rs));
                
                
                 // Count total rows in ResultSet
        rs.last(); // Move to last row
        int rowCount = rs.getRow(); // Get row number (count)
        rs.beforeFirst(); // Optional: Reset cursor if needed
        totalLabel.setText("Total Students: " + rowCount);

   
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == add) {
            setVisible(true);
            new AddStudent();
        } else if (ae.getSource() == update) {
            setVisible(true);
            new UpdateStudent();
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentDetails();
    }
}
