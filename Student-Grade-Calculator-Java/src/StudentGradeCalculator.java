
import javax.swing.*;
import java.awt.*;

public class StudentGradeCalculator extends JFrame {

    JTextField nameField, subjectsField;
    JTextArea marksArea, resultArea;

    public StudentGradeCalculator() {
        setTitle("Student Grade Calculator");
        setSize(600,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(0,1));

        JLabel title = new JLabel("STUDENT GRADE CALCULATOR", JLabel.CENTER);
        panel.add(title);

        panel.add(new JLabel("Student Name"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Number of Subjects"));
        subjectsField = new JTextField();
        panel.add(subjectsField);

        panel.add(new JLabel("Enter Marks (one per line)"));
        marksArea = new JTextArea();

        JButton calc = new JButton("Calculate");
        JButton reset = new JButton("Reset");

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        calc.addActionListener(e -> calculate());
        reset.addActionListener(e -> {
            nameField.setText("");
            subjectsField.setText("");
            marksArea.setText("");
            resultArea.setText("");
        });

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(marksArea), BorderLayout.CENTER);

        JPanel south = new JPanel(new BorderLayout());
        JPanel btns = new JPanel();
        btns.add(calc);
        btns.add(reset);

        south.add(btns, BorderLayout.NORTH);
        south.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        add(south, BorderLayout.SOUTH);
        setVisible(true);
    }

    void calculate() {
        try {
            String name = nameField.getText();
            int subjects = Integer.parseInt(subjectsField.getText());

            String[] marks = marksArea.getText().split("\\n");

            int total = 0;
            for(String m : marks)
                total += Integer.parseInt(m.trim());

            double avg = (double) total / subjects;

            String grade;
            if(avg>=90) grade="A+";
            else if(avg>=80) grade="A";
            else if(avg>=70) grade="B";
            else if(avg>=60) grade="C";
            else if(avg>=50) grade="D";
            else grade="F";

            resultArea.setText(
                "Name: "+name+
                "\nTotal Marks: "+total+
                "\nAverage: "+String.format("%.2f",avg)+"%"+
                "\nGrade: "+grade
            );
        } catch(Exception ex){
            JOptionPane.showMessageDialog(this,"Invalid Input");
        }
    }

    public static void main(String[] args) {
        new StudentGradeCalculator();
    }
}
