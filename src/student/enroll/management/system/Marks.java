package student.enroll.management.system;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.awt.event.*;
import java.awt.print.*;

public class Marks extends JFrame implements ActionListener, Printable {

    String rollno;
    JButton cancel, printButton;
    JLabel lblsemester, sub1, sub2, sub3, sub4, sub5;
    JLabel marks1, marks2, marks3, marks4, marks5;
    JLabel totalMarks, percentage;

    Marks(String rollno) {
        this.rollno = rollno;

        setSize(600, 650);  // Increased height for better alignment with new fields
        setLocation(300, 1);
        setLayout(null);

        getContentPane().setBackground(Color.WHITE);
         setResizable(false);

        JLabel heading = new JLabel("Shivaji University");
        heading.setBounds(190, 10, 500, 25);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel subheading = new JLabel("Result of Examination 2024");
        subheading.setBounds(160, 50, 500, 20);
        subheading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(subheading);

        JLabel lblrollno = new JLabel("Roll Number " + rollno);
        lblrollno.setBounds(60, 100, 500, 20);
        lblrollno.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblrollno);

        lblsemester = new JLabel();
        lblsemester.setBounds(60, 130, 500, 20);
        lblsemester.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblsemester);

        // Labels for subjects
        sub1 = new JLabel();
        sub1.setBounds(60, 200, 300, 20);
        sub1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub1);

        sub2 = new JLabel();
        sub2.setBounds(60, 230, 300, 20);
        sub2.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub2);

        sub3 = new JLabel();
        sub3.setBounds(60, 260, 300, 20);
        sub3.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub3);

        sub4 = new JLabel();
        sub4.setBounds(60, 290, 300, 20);
        sub4.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub4);

        sub5 = new JLabel();
        sub5.setBounds(60, 320, 300, 20);
        sub5.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(sub5);

        // Labels for marks (right side)
        marks1 = new JLabel();
        marks1.setBounds(380, 200, 150, 20);
        marks1.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(marks1);

        marks2 = new JLabel();
        marks2.setBounds(380, 230, 150, 20);
        marks2.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(marks2);

        marks3 = new JLabel();
        marks3.setBounds(380, 260, 150, 20);
        marks3.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(marks3);

        marks4 = new JLabel();
        marks4.setBounds(380, 290, 150, 20);
        marks4.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(marks4);

        marks5 = new JLabel();
        marks5.setBounds(380, 320, 150, 20);
        marks5.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(marks5);

        // New Labels for Total and Percentage
        JLabel totalLabel = new JLabel("Total Marks:");
        totalLabel.setBounds(60, 400, 200, 20);
        totalLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(totalLabel);

        totalMarks = new JLabel();
        totalMarks.setBounds(380, 400, 150, 20);
        totalMarks.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(totalMarks);

        JLabel percentageLabel = new JLabel("Percentage:");
        percentageLabel.setBounds(60, 430, 200, 20);
        percentageLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(percentageLabel);

        percentage = new JLabel();
        percentage.setBounds(380, 430, 150, 20);
        percentage.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(percentage);

        try {
            Conn c = new Conn();

            // Fetching subjects from the database
            ResultSet rs1 = c.s.executeQuery("select * from subject where rollno = '" + rollno + "'");
            while (rs1.next()) {
                sub1.setText(rs1.getString("subject1"));
                sub2.setText(rs1.getString("subject2"));
                sub3.setText(rs1.getString("subject3"));
                sub4.setText(rs1.getString("subject4"));
                sub5.setText(rs1.getString("subject5"));
            }

            // Fetching marks from the database
            ResultSet rs2 = c.s.executeQuery("select * from marks where rollno = '" + rollno + "'");
            while (rs2.next()) {
                marks1.setText(rs2.getString("marks1"));
                marks2.setText(rs2.getString("marks2"));
                marks3.setText(rs2.getString("marks3"));
                marks4.setText(rs2.getString("marks4"));
                marks5.setText(rs2.getString("marks5"));
                lblsemester.setText("Semester " + rs2.getString("semester"));

                // Calculate total marks
                int m1 = Integer.parseInt(rs2.getString("marks1"));
                int m2 = Integer.parseInt(rs2.getString("marks2"));
                int m3 = Integer.parseInt(rs2.getString("marks3"));
                int m4 = Integer.parseInt(rs2.getString("marks4"));
                int m5 = Integer.parseInt(rs2.getString("marks5"));

                int total = m1 + m2 + m3 + m4 + m5;
                totalMarks.setText(String.valueOf(total));

                // Calculate percentage
                double percentageValue = (total / 400.0) * 100;
                percentage.setText(String.format("%.2f", percentageValue) + "%");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // "Back" Button
        cancel = new JButton("Back");
        cancel.setBounds(320, 500, 120, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        // "Print" Button
        printButton = new JButton("Print");
        printButton.setBounds(80, 500, 120, 25);
        printButton.setBackground(Color.BLACK);
        printButton.setForeground(Color.WHITE);
        printButton.addActionListener(this);
        printButton.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(printButton);
        
        getContentPane().setBackground(Color.YELLOW);

        setVisible(true);
    }

    // Action listener for "Back" and "Print" buttons
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == cancel) {
            setVisible(false);  // Close the window when the "Back" button is pressed
        } else if (ae.getSource() == printButton) {
            try {
                PrinterJob job = PrinterJob.getPrinterJob();
                job.setPrintable(this); // Set the content to be printed
                if (job.printDialog()) {
                    job.print();  // Start the printing process
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Implementing the Printable interface's print method
    public int print(Graphics g, PageFormat pf, int pageIndex) throws PrinterException {
        if (pageIndex > 0) {
            return NO_SUCH_PAGE;  // Only print the first page
        }

        // Set up the graphics context to print the content
        g.translate((int) pf.getImageableX(), (int) pf.getImageableY());
        g.setFont(new Font("Tahoma", Font.PLAIN, 18));

        // Print the content (heading, subjects, marks, total, percentage)
        g.drawString("Shivaji University", 150, 10);
        g.drawString("Result of Examination 2024", 120, 50);
        g.drawString("Roll Number: " + rollno, 60, 100);
        g.drawString("Semester: " + lblsemester.getText(), 60, 130);

        g.drawString("Subject 1: " + sub1.getText() + " | Marks: " + marks1.getText(), 60, 200);
        g.drawString("Subject 2: " + sub2.getText() + " | Marks: " + marks2.getText(), 60, 230);
        g.drawString("Subject 3: " + sub3.getText() + " | Marks: " + marks3.getText(), 60, 260);
        g.drawString("Subject 4: " + sub4.getText() + " | Marks: " + marks4.getText(), 60, 290);
        g.drawString("Subject 5: " + sub5.getText() + " | Marks: " + marks5.getText(), 60, 320);

        g.drawString("Total Marks: " + totalMarks.getText(), 60, 400);
        g.drawString("Percentage: " + percentage.getText(), 60, 430);

        return PAGE_EXISTS;
    }

    public static void main(String[] args) {
        new Marks("");  // Passing an empty string for rollno just for testing
    }
}
