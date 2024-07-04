package com.jyu.domain;

import com.jyu.game.GameJFrame;
import com.jyu.util.Cell;
import com.jyu.util.RotateStatus;

public class S extends Tetris {
    public S() {
        cells[0] = new Cell(0, 4, GameJFrame.S);
        cells[1] = new Cell(0, 5, GameJFrame.S);
        cells[2] = new Cell(1, 3, GameJFrame.S);
        cells[3] = new Cell(1, 4, GameJFrame.S);


        rotateStatuses[0] = new RotateStatus(0, 0, 1, 1, 0, 1, -1, 0);
        rotateStatuses[1] = new RotateStatus(0, 1, -1, 0, 0, 0, -1, -1);
        rotateStatuses[2] = new RotateStatus(0, 0, 1, 1, 0, 1, -1, 0);
        rotateStatuses[3] = new RotateStatus(0, 1, -1, 0, 0, 0, -1, -1);
    }
}
