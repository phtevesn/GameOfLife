package pkgSIUtils;

public class SIPingPongArrayLive extends SIPingPongArray {

    public SIPingPongArrayLive() {
        intializeVariables(DEFAULT_SIZE, DEFAULT_SIZE, DEAD, LIVE);
    }

    public SIPingPongArrayLive(final int numRows, final int numCols, final int numLiveCells){
        intializeVariables(numRows, numCols, DEAD, LIVE);
        DEFAULT_INT = 0;
        addLiveCells(numLiveCells);
        randomizeViaFisherYatesKnuth();
    } //  public SIPingPongArrayLive(final int numRows, final int numCols, final int numLiveCells)

    public int countLiveDegreeTwoNeighbors(int row, int col){
        int sum = sumOfNN(row, col);
        RCPair[] degreeOne = getNearestNeighborsArray(row, col);
        for (int index = 0; index < degreeOne.length; index++){
            RCPair[] degreeTwo = getNearestNeighborsArray(degreeOne[index].row(), degreeOne[index].col());
            sum += liveArray[degreeTwo[index].row()][degreeTwo[index].col()];
            sum += liveArray[degreeTwo[(index+1)%8].row()][degreeTwo[(index+1)%8].col()];
        } //  for (int index = 0; index < degreeOne.length; index++)
        return sum;
    } //  public int countLiveDegreeTwoNeighbors(int row, int col)

    public void invertArray(){
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                if(nextArray[row][col] == DEAD){
                    nextArray[row][col] = LIVE;
                } else {
                    nextArray[row][col] = DEAD;
                }
            } // for (int col = 0; col < COLS; col++)
        } // for (int row = 0; row < ROWS; row++)
    } // public void invertArray()

    private void addLiveCells(final int liveCells){
        int count = 0;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (count >= liveCells){
                    return;
                }
                nextArray[row][col] = LIVE;
                count++;
            } // for (int col = 0; col < COLS; col++)
        } // for (int row = 0; row < ROWS; row++)
    } // private void addLiveCells(final int liveCells)

    public boolean compareArrays(final int[][] otherArray){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (liveArray[row][col] != otherArray[row][col]){
                    return false;
                }
            } // for (int col = 0; col < COLS; col++)
        } // for (int row = 0; row < ROWS; row++)
        return true;
    } // public boolean compareArrays(final int[][] otherArray)

    public int getDefaultValue(){
        return DEFAULT_INT;
    }

} // public class SIPingPongArrayLive extends SIPingPongArray
