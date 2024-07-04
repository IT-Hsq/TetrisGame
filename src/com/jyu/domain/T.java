package com.jyu.domain;

import com.jyu.game.GameJFrame;
import com.jyu.util.Cell;
import com.jyu.util.RotateStatus;

public class T extends Tetris {
    public T() {
        cells[0] = new Cell(0, 4, GameJFrame.T);
        cells[1] = new Cell(0, 3, GameJFrame.T);
        cells[2] = new Cell(0, 5, GameJFrame.T);
        cells[3] = new Cell(1, 4, GameJFrame.T);


        rotateStatuses[0] = new RotateStatus(0, 0, 0, 1, 0, -1, 1, 0);
        rotateStatuses[1] = new RotateStatus(0, -1, 1, 0, 0, 0, 0, -1);
        rotateStatuses[2] = new RotateStatus(0, 0, 0, -1, 0, 1, -1, 0);
        rotateStatuses[3] = new RotateStatus(0, 1, -1, 0, 0, 0, 0, 1);
    }
}
