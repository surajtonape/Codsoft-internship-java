package converter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;

public class CurrencyConverter extends JFrame implements ActionListener {

    JLabel titleLabel, amountLabel, fromLabel, toLabel, resultLabel;
    JTextField amountField;
    JComboBox<String> fromCurrency, toCurrency;
    JButton convertButton;

    String[] currencies = {
            "USD", "INR", "EUR", "GBP",
            "JPY", "AUD", "CAD", "CHF"
    };

    public CurrencyConverter() {

        setTitle("Currency Converter");
        setSize(500, 350);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        titleLabel = new JLabel("Currency Converter");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(130, 20, 300, 30);
        add(titleLabel);

        amountLabel = new JLabel("Enter Amount:");
        amountLabel.setBounds(50, 80, 120, 25);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(180, 80, 200, 25);
        add(amountField);

        fromLabel = new JLabel("From Currency:");
        fromLabel.setBounds(50, 130, 120, 25);
        add(fromLabel);

        fromCurrency = new JComboBox<>(currencies);
        fromCurrency.setBounds(180, 130, 200, 25);
        add(fromCurrency);

        toLabel = new JLabel("To Currency:");
        toLabel.setBounds(50, 180, 120, 25);
        add(toLabel);

        toCurrency = new JComboBox<>(currencies);
        toCurrency.setBounds(180, 180, 200, 25);
        add(toCurrency);

        convertButton = new JButton("Convert");
        convertButton.setBounds(180, 230, 120, 35);
        convertButton.addActionListener(this);
        add(convertButton);

        resultLabel = new JLabel("Converted Amount: ");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setBounds(50, 280, 400, 25);
        add(resultLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            double amount = Double.parseDouble(amountField.getText());

            String from = fromCurrency.getSelectedItem().toString();
            String to = toCurrency.getSelectedItem().toString();

            String apiURL =
                    "https://api.exchangerate-api.com/v4/latest/" + from;

            URL url = new URL(apiURL);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(conn.getInputStream())
                    );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            JSONObject jsonObject =
                    new JSONObject(response.toString());

            JSONObject rates = jsonObject.getJSONObject("rates");

            double rate = rates.getDouble(to);

            double convertedAmount = amount * rate;

            resultLabel.setText(
                    "Converted Amount: "
                            + String.format("%.2f", convertedAmount)
                            + " " + to
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        new CurrencyConverter();
    }
}