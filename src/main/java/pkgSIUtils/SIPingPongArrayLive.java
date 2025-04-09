package pkgSIUtils;

public class SIPingPongArrayLive extends SIPingPongArray {

    protected final int DEAD = 0;
    protected final int LIVE = 1;

    public SIPingPongArrayLive(final int numRows, final int numCols, final int numLiveCells){
        intializeVariables(numRows, numCols, 0, 1);
        DEFAULT_INT = 0;
        addLiveCells(numLiveCells);
        randomizeViaFisherYatesKnuth();
    }

    /*
    private void setBoardToDead(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                nextArray[row][col] = DEAD;
            }
        }
    }
     */

    private void addLiveCells(final int liveCells){
        int count = 0;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (count >= liveCells){
                    return;
                }
                nextArray[row][col] = LIVE;
                count++;
            }
        }
    }
    //what is this suppose to accomplish
    public int countLiveDegreeTwoNeighbors(int row, int col){

        return 0;
    }

}
