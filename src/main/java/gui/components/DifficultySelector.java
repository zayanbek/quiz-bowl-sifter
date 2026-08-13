package gui.components;

import javax.swing.*;
import java.awt.event.ItemEvent;
import java.util.ArrayList;

public class DifficultySelector {

    private final int[] DIFFICULTIES = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    public DifficultySelector() {
        super();
    }

    public int[] getSelectedDifficulties() {
        return new int[]{2,3,4,5};
    }

}