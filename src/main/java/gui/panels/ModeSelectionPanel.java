package gui.panels;

import javax.swing.*;

public class ModeSelectionPanel extends JPanel {

    private final JButton questionsButton = new JButton("Display Questions");
    private final JButton frequencyButton = new JButton("Display Frequencies");

    public ModeSelectionPanel (VariableListPanel displayPanel) {

        questionsButton.addActionListener(e -> {
            displayPanel.showList("questionsJList");
        });

        frequencyButton.addActionListener(e -> {
            displayPanel.showList("frequencyJList");
        });

        this.add(questionsButton);
        this.add(frequencyButton);

    }

}
