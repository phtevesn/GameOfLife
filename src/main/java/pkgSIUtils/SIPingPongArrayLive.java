package pkgSIUtils;

public class SIPingPongArrayLive extends SIPingPongArray {

    protected final int DEAD = 0;
    protected final int LIVE = 1;

    public SIPingPongArrayLive() {
        intializeVariables(DEFAULT_SIZE, DEFAULT_SIZE, DEAD, LIVE);
    }

    public SIPingPongArrayLive(final int numRows, final int numCols, final int numLiveCells){
        intializeVariables(numRows, numCols, DEAD, LIVE);
        DEFAULT_INT = 0;
        addLiveCells(numLiveCells);
        randomizeViaFisherYatesKnuth();
    }

    //sum of the second degree
    public int countLiveDegreeTwoNeighbors(int row, int col){
        int sum = sumOfNN(row, col);
        RCPair[] degreeOne = getNearestNeighborsArray(row, col);
        for (int index = 0; index < degreeOne.length; index++){
            RCPair[] degreeTwo = getNearestNeighborsArray(degreeOne[index].row(), degreeOne[index].col());
            sum += nextArray[degreeTwo[index].row()][degreeTwo[index].col()];
            sum += nextArray[degreeTwo[(index+1)%8].row()][degreeTwo[(index+1)%8].col()];
        }
        return sum;
    }

    public void invertArray(){
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                if(nextArray[row][col] == DEAD){
                    nextArray[row][col] = LIVE;
                } else {
                    nextArray[row][col] = DEAD;
                }
            }
        }
    }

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


    public boolean compareArrays(int[][] otherArray){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (liveArray[row][col] != otherArray[row][col]){
                    return false;
                }
            }
        }
        return true;
    }

    public int getDefaultValue(){
        return DEFAULT_INT;
    }


}
