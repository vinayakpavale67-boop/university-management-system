package student.enroll.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class TeacherDetails extends JFrame implements ActionListener {

    JTable table;
    JButton search, print, update, add, cancel;
    JComboBox<String> cEmpId, cEducation, cDepartment;

    TeacherDetails() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setResizable(false);

        JLabel heading1 = new JLabel("Search by Staff Id");
        heading1.setBounds(20, 20, 150, 20);
        add(heading1);

        cEmpId = new JComboBox<>();
        cEmpId.setBounds(150, 20, 120, 20);
        cEmpId.setEditable(true);
        add(cEmpId);

        JLabel heading2 = new JLabel("Education");
        heading2.setBounds(290, 20, 80, 20);
        add(heading2);

        cEducation = new JComboBox<>();
        cEducation.setBounds(370, 20, 150, 20);
        cEducation.setEditable(true);
        add(cEducation);

        JLabel heading3 = new JLabel("Department");
        heading3.setBounds(540, 20, 100, 20);
        add(heading3);

        cDepartment = new JComboBox<>();
        cDepartment.setBounds(630, 20, 150, 20);
        cDepartment.setEditable(true);
        add(cDepartment);
        

        // Populate dropdowns from database
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from teacher");

            while (rs.next()) {
    String empId = rs.getString("empId");
    String education = rs.getString("education");
    String department = rs.getString("department");

    if (((DefaultComboBoxModel<String>) cEmpId.getModel()).getIndexOf(empId) == -1)
        cEmpId.addItem(empId);

    if (((DefaultComboBoxModel<String>) cEducation.getModel()).getIndexOf(education) == -1)
        cEducation.addItem(education);

    if (((DefaultComboBoxModel<String>) cDepartment.getModel()).getIndexOf(department) == -1)
        cDepartment.addItem(department);


            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from teacher");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 1190, 1500);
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
        setLocation(-7, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String empId = (String) cEmpId.getSelectedItem();
            String Education = (String) cEducation.getSelectedItem();
            String Department = (String) cDepartment.getSelectedItem();

            
            
             StringBuilder query = new StringBuilder("select * from teacher where 1=1");

            if (empId != null && !empId.trim().isEmpty())
                query.append(" and empId = '").append(empId).append("'");
            if (Education != null && !Education.trim().isEmpty())
                query.append(" and Education = '").append(Education).append("'");
            if ( Department!= null && !Department.trim().isEmpty())
                query.append(" and Department = '").append(Department).append("'");

           try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query.toString());
                table.setModel(DbUtils.resultSetToTableModel(rs));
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
            new AddTeacher();
        } else if (ae.getSource() == update) {
            setVisible(true);
            new UpdateTeacher();
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new TeacherDetails();
    }
}
