package gui.panels;

import gui.MainFrame;
import gui.components.DifficultySelector;

import javax.swing.*;
import java.awt.*;

public class InputPanel extends JPanel {

    private static String NULL_SELECTION = "Select ...";

    private final String[] CATEGORIES = {
            this.NULL_SELECTION,
            "current events",
            "fine arts",
            "geography",
            "history",
            "literature",
            "mythology",
            "other academic",
            "philosophy",
            "pop culture",
            "religion",
            "science",
            "social science"
    };

    private JTextField queryTextField = new JTextField();;
    private JButton submitButton = new JButton("Submit");;
    private JComboBox categoryDropdown = new JComboBox(CATEGORIES);

    private DifficultySelector difficultySelector = new DifficultySelector();
    private MainFrame mainFrame;

    public InputPanel (MainFrame mainFrame) {

        this.mainFrame = mainFrame;

        configure(queryTextField);
        configure(categoryDropdown);
        configure(submitButton);

        this.add(queryTextField);
        this.add(categoryDropdown);
        // this.add(difficultySelector);
        this.add(submitButton);

    }

    private void configure (JTextField textField) {

        textField.setPreferredSize(new Dimension(250,30));

    }

    private void configure (JButton button) {

        button.addActionListener(e -> {
            String query = this.queryTextField.getText();
            int[] difficulties = this.difficultySelector.getSelectedDifficulties();

            String category = (String) this.categoryDropdown.getSelectedItem();

            mainFrame.handleDataSubmission(query, difficulties, category.equals(this.NULL_SELECTION) ? null : category, null);
        });

    }

    private void configure (JComboBox comboBox) {
        comboBox = new JComboBox(CATEGORIES);
    }

}
