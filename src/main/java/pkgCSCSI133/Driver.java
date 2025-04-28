
package pkgCSCSI133;

import pkgSIUtils.SIGoLArray;
import pkgSIUtils.SIPingPongArray;
import pkgSIRenderEngine.SIRenderer;
import pkgSIUtils.SIWindowManager;

public class Driver {
    public static void main(String[] args) {
        final int DEFAULT_R0WS = 100, DEFAULT_COLS = 100;
        SIGoLArray myGoLA;
        if (args.length >= 1){
            myGoLA = new SIGoLArray(args[0]);
        } else {
            myGoLA = new SIGoLArray(DEFAULT_R0WS, DEFAULT_COLS);
        }
        int[][] goLArray = myGoLA.getArray(); //get the width and height of array when loaded in
        final int numRows = goLArray.length;
        final int numCols = goLArray[0].length;
        final int polyLength = 30, polyOffset = 10,
                polyPadding = 5;
        final int winWidth = (polyLength + polyPadding) * numCols + 2 * polyOffset;
        final int winHeight = (polyLength + polyPadding) * numRows + 2 *
                polyOffset;
        final int winOrgX = 50, winOrgY = 50;
        final SIWindowManager myWM = SIWindowManager.get(winWidth, winHeight,
                winOrgX, winOrgY);
        final SIRenderer myRenderer = new SIRenderer(myWM);
        myRenderer.setGoLArray(myGoLA);
        myRenderer.render(polyOffset, polyPadding, polyLength, numRows, numCols);
    } // public static void main(String[] args)
} // public class Driver

/*
public class Driver {

    public static void main(String[] my_args) {
        final int ROWS = 7, COLS = 7;
        int myMin = 10, myMax = 20;
        SIPingPongArray myBoard = new SIPingPongArray(ROWS, COLS, myMin, myMax);
        myBoard.swapLiveAndNext();
        System.out.println("[10, 20) Board:");
        myBoard.printArray();
        for (int row = 0; row < ROWS; ++row) {
            for (int col = 0; col < COLS; ++col) {
                myBoard.setCell(row, col, col);
            } // for(int col = 0; col < COLS; ++col)
        } // for(int row = 0; row < ROWS; ++row)
        myBoard.swapLiveAndNext();
        System.out.println("\n[0, COLS) Board:");
        myBoard.printArray();
        myBoard.randomizeViaFisherYatesKnuth();
        myBoard.swapLiveAndNext();
        System.out.println("\n[0, COLS) Board Randomized via FYK algorithm:");
        myBoard.printArray();
        myBoard.loadFile("neighbors_test.txt");
        System.out.println("\n[0, 1] data file array:");
        myBoard.swapLiveAndNext();
        myBoard.printArray();
        myBoard.updateToNearestNNSum();
        myBoard.swapLiveAndNext();
        System.out.println("\nNearest Neighbor sum array:");
        myBoard.printArray();
        myBoard.save("test_sum.txt");

    } // public static void main(String[] my_args)
} // public class Driver

*/