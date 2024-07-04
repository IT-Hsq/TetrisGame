package com.jyu.domain;

import com.jyu.game.GameJFrame;
import com.jyu.util.Cell;
import com.jyu.util.RotateStatus;

public class Z extends Tetris {
    public Z() {
        cells[0] = new Cell(1, 4, GameJFrame.Z);
        cells[1] = new Cell(0, 3, GameJFrame.Z);
        cells[2] = new Cell(0, 4, GameJFrame.Z);
        cells[3] = new Cell(1, 5, GameJFrame.Z);

        rotateStatuses[0] = new RotateStatus(0, -1, -1, 0, 0, -1, 0, 1);
        rotateStatuses[1] = new RotateStatus(0, -1, 0, 1, 0, 1, 1, 0);
        rotateStatuses[2] = new RotateStatus(0, -1, -1, 0, 0, -1, 0, 1);
        rotateStatuses[3] = new RotateStatus(0, -1, 0, 1, 0, 1, 1, 0);

    }
}
