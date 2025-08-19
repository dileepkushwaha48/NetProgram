import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateStudent extends JFrame implements ActionListener {
    private JTextField rollField, newValueField;
    private JComboBox<String> fieldCombo;
    private JButton updateButton;
    public UpdateStudent() {
        setTitle("Update Student Record");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 5, 5)); 
        rollField = new JTextField();
        fieldCombo = new JComboBox<>(new String[] { "name", "faculty", "year", "contact" });
        newValueField = new JTextField();
        updateButton = new JButton("Update");
        add(new JLabel("Roll Number:"));
        add(rollField);
        add(new JLabel("Field to Update:"));
        add(fieldCombo);
        add(new JLabel("New Value:"));
        add(newValueField);
        add(new JLabel()); 
        add(updateButton);
        updateButton.addActionListener(this);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String rollText = rollField.getText().trim();
        String field = (String) fieldCombo.getSelectedItem();
        String newValue = newValueField.getText().trim();
        if (rollText.isEmpty() || newValue.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }
        try {
            int roll = Integer.parseInt(rollText);
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/MIS", "root", "");
            String query = "UPDATE registration SET " + field + " = ? WHERE roll = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, newValue);
            ps.setInt(2, roll);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Record Updated Successfully!");
                rollField.setText("");
                newValueField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Roll number not found!");
            }
            con.close();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Roll must be a number!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new UpdateStudent();
    }
}
