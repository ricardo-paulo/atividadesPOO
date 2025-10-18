package ricardo_paulo.net;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.UIManager;
import javax.swing.UIManager.LookAndFeelInfo;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class RegistryFormulary extends JFrame {

    private double totalPrice = -1;
    private JTextField nameField;
    private JTextField codeField;
    private JTextField quantityField;
    private JTextField priceField;
    private JLabel totalLabelResult;
    private JTable productsTable;
    private static ArrayList<Product> registeredProducts = new ArrayList<>();

    public RegistryFormulary () {

        int screenWidth = 700;
        int screenHeight = 500;

        setTitle("Registro de Produtos");
        setSize(screenWidth, screenHeight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
//        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();

        // Nome
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 1;
        constraints.gridheight = 1;
        constraints.insets = new Insets(10, 10, 5, 10);
        JLabel nameLabel = new JLabel("Nome");
        Dimension nameSize = new Dimension(170, 20);
        nameLabel.setPreferredSize(nameSize);
        nameLabel.setHorizontalAlignment(JLabel.CENTER);
        add(nameLabel, constraints);

        constraints.gridy = 1;
        constraints.insets = new Insets(0, 0, 0, 0);
        nameField = new JTextField();
        nameField.setPreferredSize(nameSize);
        nameField.setToolTipText("Insira o nome do produto.");
        add(nameField, constraints);

        // Código
        constraints.gridy = 2;
        constraints.insets = new Insets(10, 10, 5, 10);
        JLabel codeLabel = new JLabel("Código");
        codeLabel.setPreferredSize(nameSize);
        codeLabel.setHorizontalAlignment(JLabel.CENTER);
        add(codeLabel, constraints);

        constraints.gridy = 3;
        constraints.insets = new Insets(0, 0, 0, 0);
        codeField = new JTextField();
        codeField.setPreferredSize(nameSize);
        codeField.setToolTipText("Insira o código do produto.");
        add(codeField, constraints);

        // Quantidade
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.insets = new Insets(10, 10, 5, 10);
        JLabel quantityLabel = new JLabel("Quantidade");
        Dimension quantitySize = new Dimension(90, 20);
        quantityLabel.setPreferredSize(quantitySize);
        quantityLabel.setHorizontalAlignment(JLabel.CENTER);
        add(quantityLabel, constraints);

        constraints.gridy = 1;
        constraints.insets = new Insets(0, 0, 0, 0);
        quantityField = new JTextField();
        quantityField.setPreferredSize(quantitySize);
        quantityField.setToolTipText("Insira a quantidade de produtos.");
        add(quantityField, constraints);

        // Preço
        constraints.gridx = 2;
        constraints.gridy = 0;
        constraints.insets = new Insets(10, 10, 5, 10);
        JLabel priceLabel = new JLabel("Preço");
        priceLabel.setPreferredSize(quantitySize);
        priceLabel.setHorizontalAlignment(JLabel.CENTER);
        add(priceLabel, constraints);

        constraints.gridy = 1;
        constraints.insets = new Insets(0, 0, 0, 0);
        priceField = new JTextField();
        priceField.setPreferredSize(quantitySize);
        priceField.setToolTipText("Insira o preço do produto.");
        add(priceField, constraints);

        // Total
        constraints.gridx = 1;
        constraints.gridy = 2;
        constraints.insets = new Insets(10, 10, 5, 10);
        JLabel totalLabel = new JLabel("Total");
        totalLabel.setPreferredSize(quantitySize);
        totalLabel.setHorizontalAlignment(JLabel.CENTER);
        add(totalLabel, constraints);

        constraints.gridy = 3;
        constraints.insets = new Insets(0, 0, 0, 0);
        totalLabelResult = new JLabel("R$ ");
        totalLabelResult.setPreferredSize(quantitySize);
        totalLabelResult.setToolTipText("Valor total da compra.");
        totalLabelResult.setBorder(quantityField.getBorder());
        totalLabelResult.setOpaque(true);
        totalLabelResult.setBackground(quantityField.getBackground());
        Font resultFont = new Font("Arial", Font.PLAIN, 12);
        totalLabelResult.setFont(resultFont);
        add(totalLabelResult, constraints);

        // Botão calcular total
        constraints.gridx = 2;
        constraints.gridy = 2;
        JButton calcButton = new JButton("Calcular");
        Font buttonsFont = new Font(Font.SANS_SERIF, Font.PLAIN, 12);
        calcButton.setFont(buttonsFont);
        calcButton.setPreferredSize(quantitySize);
        calcButton.addActionListener(this::calcButtonAction);
        add(calcButton, constraints);

        // Botão salvar
        constraints.gridy = 3;
        JButton submitButton = new JButton("Salvar");
        submitButton.setFont(buttonsFont);
        calcButton.setPreferredSize(quantitySize);
        submitButton.addActionListener(this::submitButtonAction);
        add(submitButton, constraints);

        // Tabela de produtos registrados
        constraints.gridx = 0;
        constraints.gridy = 4;
        constraints.gridwidth = 3;
        constraints.insets = new Insets(30, 10, 5, 10);

        String[] tableHeadings = {"Nome", "Código", "Quant.", "Preço"};
        DefaultTableModel tableModel = new DefaultTableModel(tableHeadings, 0);
        productsTable = new JTable(tableModel);
        Dimension productsTableSize = new Dimension(450, 250);
        productsTable.setShowVerticalLines(false);

        JScrollPane tableScrollPane = new JScrollPane(productsTable);
        tableScrollPane.setPreferredSize(productsTableSize);
        add(tableScrollPane, constraints);

        setVisible(true);
    }

    public void calcButtonAction (ActionEvent event) {

        double total = 0;
        for (Product product : registeredProducts) {
            total += product.getPrice() * product.getQuantity();
        }

        totalLabelResult.setText(String.valueOf(total));

    }

    public void submitButtonAction (ActionEvent event) {

        if (nameField.getText().isEmpty()) {
            JOptionPane.showInternalMessageDialog(
                    null,
                    "O nome do produto não pode ser vazio!",
                    "Erro de entrada - Name",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (codeIsNotValid())
            return;

        if (quantityIsNotValid()) {
            return;
        }

        if (priceIsNotValid()) {
            return;
        }

        registeredProducts.add(new Product(
                nameField.getText(),
                codeField.getText(),
                quantityField.getText(),
                priceField.getText()
        ));

        String[] newEntry = {
                nameField.getText(),
                codeField.getText(),
                quantityField.getText(),
                priceField.getText()
        };

        DefaultTableModel model = (DefaultTableModel) productsTable.getModel();
        model.addRow(newEntry);

        nameField.setText("");
        codeField.setText("");
        quantityField.setText("");
        priceField.setText("");
    }

    private boolean quantityIsNotValid() {
        int quantity = -1;
        try {
            quantity = Integer.parseInt(quantityField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showInternalMessageDialog(null, e.getMessage(),
                    "Erro de entrada - Quantity",
                    JOptionPane.ERROR_MESSAGE);
        }

        return quantity == -1;
    }

    private boolean priceIsNotValid() {
        double price = -1;
        try {
            String priceText = priceField.getText().replace(',', '.');
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            JOptionPane.showInternalMessageDialog(null, e.getMessage(),
                    "Erro de entrada - Price",
                    JOptionPane.ERROR_MESSAGE);
        }

        return price == -1;
    }

    private boolean codeIsNotValid() {
        double code = -1;
        try {
            code = Integer.parseInt(codeField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showInternalMessageDialog(null, e.getMessage(),
                    "Erro de entrada - Code",
                    JOptionPane.ERROR_MESSAGE);
        }

        return code <= -1;
    }
}
