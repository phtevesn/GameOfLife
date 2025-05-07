
package pkgCSCSI133;

import pkgSIUtils.SIGoLArray;
import pkgSIUtils.SIPingPongArray;
import pkgSIRenderEngine.SIRenderer;
import pkgSIUtils.SIWindowManager;

public class Driver {
    public static void main(String[] args) {
        final int DEFAULT_R0WS = 100, DEFAULT_COLS = 100;
        SIGoLArray myGoLA;
        String filename = "";
        boolean hasInput;

        if (args.length >= 1){
            filename = args[0];
            myGoLA = new SIGoLArray(filename);
            hasInput = true;
        } else {
            myGoLA = new SIGoLArray(DEFAULT_R0WS, DEFAULT_COLS);
            hasInput = false;
        }
        int[][] goLArray = myGoLA.getArray(); //get the width and height of array when loaded in
        final int numRows = goLArray.length;
        final int numCols = goLArray[0].length;
        final int polyLength = 10, polyOffset = 10,
                polyPadding = 5;
        final int winWidth = (polyLength + polyPadding) * numCols + 2 * polyOffset;
        final int winHeight = (polyLength + polyPadding) * numRows + 2 *
                polyOffset;
        final int winOrgX = 50, winOrgY = 50;
        final SIWindowManager myWM = SIWindowManager.get(winWidth, winHeight,
                winOrgX, winOrgY);

        SIRenderer myRenderer = new SIRenderer(myWM, myGoLA);
        myRenderer.render(polyOffset, polyPadding, polyLength, numRows, numCols);
    } // public static void main(String[] args)
} // public class Driver
