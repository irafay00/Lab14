package gui;

import javax.swing.*;
import java.awt.*;

public class ProductForm {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Java Swing Example-3");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridBagLayout());  
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        
        JLabel lblName = new JLabel("Product Name:");
        JTextField txtName = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        frame.add(lblName, gbc);

        gbc.gridx = 1;
        frame.add(txtName, gbc);

        // Product Type Label and Radio Buttons
        JLabel lblType = new JLabel("Product Type:");
        JRadioButton rbLocal = new JRadioButton("Local");
        JRadioButton rbForeign = new JRadioButton("Foreign");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbLocal);
        bg.add(rbForeign);

        gbc.gridx = 0;
        gbc.gridy = 1;
        frame.add(lblType, gbc);

        JPanel panelRadio = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelRadio.add(rbLocal);
        panelRadio.add(rbForeign);

        gbc.gridx = 1;
        frame.add(panelRadio, gbc);


        JLabel lblDesc = new JLabel("Description:");
        JTextArea txtDesc = new JTextArea(5, 15);
        JScrollPane scroll = new JScrollPane(txtDesc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        frame.add(lblDesc, gbc);

        gbc.gridx = 1;
        frame.add(scroll, gbc);

        
        JButton btnSubmit = new JButton("Submit");

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.CENTER;
        frame.add(btnSubmit, gbc);


        frame.setVisible(true);
    }
}
