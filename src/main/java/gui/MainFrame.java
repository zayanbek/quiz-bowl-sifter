package gui;

import dao.AccessQuestions;
import gui.panels.InputPanel;
import gui.panels.OutputPanel;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private final InputPanel inputPanel = new InputPanel(this);
    private final OutputPanel outputPanel = new OutputPanel();

    public MainFrame () {

        super("Quiz Bowl Sifter");

        this.add(this.inputPanel, BorderLayout.WEST);
        this.add(this.outputPanel, BorderLayout.EAST);

        this.configure();

    }

    public void handleDataSubmission (String answer, int[] difficulties, String category, String subcategory) {

        AccessQuestions db = new AccessQuestions();

        String[] questions = db.select(answer, difficulties, category, subcategory);

        this.outputPanel.updateQuestions(questions);

    }

    private void configure() {
        this.setResizable(false);
        this.setVisible(true);

        int width = 1920, height = 1080;
        this.setLocationRelativeToFrameDimensions(width, height);
        this.setSize(width, height);

        this.setDefaultCloseOperation(this.EXIT_ON_CLOSE);
    }

    // Manually sets the frame location to center of screen
    public void setLocationRelativeToFrameDimensions(int frameWidth, int frameHeight) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double x = (screenSize.getWidth() / 2) - ((double) frameWidth / 2);
        double y = (screenSize.getHeight() / 2) - ((double) frameHeight / 2);
        this.setLocation((int) x, (int) y);
    }

}
