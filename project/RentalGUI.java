import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class RentalGUI extends JFrame {

    private JTextField txtTitle, txtCity, txtRent, txtOwner;
    private JTable table;
    private PropertyDAO dao = new PropertyDAO();
    private String selectedPhotoPath = ""; // store selected image file path

    public RentalGUI() {

        setTitle("Rental Property System (GUI Version)");
        setSize(650, 460);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lbl1 = new JLabel("Title:");
        JLabel lbl2 = new JLabel("City:");
        JLabel lbl3 = new JLabel("Rent:");
        JLabel lbl4 = new JLabel("Owner:");

        lbl1.setBounds(30, 20, 100, 25);
        lbl2.setBounds(30, 60, 100, 25);
        lbl3.setBounds(30, 100, 100, 25);
        lbl4.setBounds(30, 140, 100, 25);

        add(lbl1); add(lbl2); add(lbl3); add(lbl4);

        txtTitle = new JTextField();
        txtCity = new JTextField();
        txtRent = new JTextField();
        txtOwner = new JTextField();

        txtTitle.setBounds(130, 20, 150, 25);
        txtCity.setBounds(130, 60, 150, 25);
        txtRent.setBounds(130, 100, 150, 25);
        txtOwner.setBounds(130, 140, 150, 25);

        add(txtTitle); add(txtCity); add(txtRent); add(txtOwner);

        JButton btnAdd = new JButton("Add Property");
        JButton btnView = new JButton("View All");
        JButton btnPhoto = new JButton("Upload Photo");

        btnAdd.setBounds(320, 20, 150, 35);
        btnPhoto.setBounds(320, 70, 150, 35);
        btnView.setBounds(320, 120, 150, 35);

        add(btnAdd); add(btnPhoto); add(btnView);

        table = new JTable();
        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(30, 200, 580, 220);

        add(pane);

        // ----- PHOTO UPLOAD -----
        btnPhoto.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Select Property Photo");

            int result = chooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedPhotoPath = chooser.getSelectedFile().getAbsolutePath();
                JOptionPane.showMessageDialog(this, "Photo Selected");
            }
        });

        // ----- ADD PROPERTY -----
        btnAdd.addActionListener(e -> {
            try {
                String title = txtTitle.getText();
                String city = txtCity.getText();
                int rent = Integer.parseInt(txtRent.getText());
                String owner = txtOwner.getText();

                Property p = new Property(title, city, rent, owner, selectedPhotoPath);
                dao.addProperty(p);

                JOptionPane.showMessageDialog(this, "Property Added Successfully!");

                // CLEAR FIELDS AFTER ADDING
                txtTitle.setText("");
                txtCity.setText("");
                txtRent.setText("");
                txtOwner.setText("");
                selectedPhotoPath = "";

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // ----- VIEW ALL -----
        btnView.addActionListener(e -> {
            try {
                List<Property> list = dao.getAll();
                DefaultTableModel model = new DefaultTableModel();

                model.addColumn("Title");
                model.addColumn("City");
                model.addColumn("Rent");
                model.addColumn("Owner");
                model.addColumn("Photo");

                for (Property p : list) {
                    model.addRow(new Object[]{
                        p.getTitle(),
                        p.getCity(),
                        p.getRent(),
                        p.getOwner(),
                        p.getPhoto()
                    });
                }

                table.setModel(model);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new RentalGUI();
    }
}
