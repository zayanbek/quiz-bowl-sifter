package gui.panels;

import model.WordFrequencyCounter;

import javax.swing.*;

public class OutputPanel extends JPanel{

    private final VariableListPanel displayPanel;
    private final ModeSelectionPanel buttonPanel;

    public OutputPanel () {

        this.displayPanel = new VariableListPanel();
        this.buttonPanel = new ModeSelectionPanel(displayPanel);

        this.add(this.buttonPanel);
        this.add(this.displayPanel);

    }

    public void updateQuestions (String[] questions) {
        WordFrequencyCounter frequencyCounter = new WordFrequencyCounter(questions);

        this.displayPanel.updateLists(questions, frequencyCounter.count());
    }

}
