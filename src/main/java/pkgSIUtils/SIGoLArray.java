package pkgSIUtils;

public class SIGoLArray extends SIPingPongArray{
    final private int DEFAULT_SIZE = 50;
    public int liveCellCount;

    public SIGoLArray(final String myDataFile){
        loadFile(myDataFile);
        liveCellCount = countLiveCells();
    }
    public SIGoLArray(final int rows, final int cols){
        intializeVariables(rows, cols);
        liveCellCount = (rows * cols)/5; //20% of will be live cells
        fillLive();
    }
    public SIGoLArray(final int rows, final int cols, final int numAlive){
        intializeVariables(rows, cols);
        liveCellCount = numAlive;
        fillLive();
    }
    public void onTickUpdate(){
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                int sumNN = sumOfNN(row, col);
                if (liveArray[row][col] == LIVE){
                    if (sumNN == 2){
                        nextArray[row][col] = LIVE;
                    } else if (sumNN == 3) {
                        nextArray[row][col] = LIVE;
                    } else {
                        nextArray[row][col] = DEAD;
                    }
                } else {
                    if (sumNN == 3){
                        nextArray[row][col] = LIVE;
                    } else {
                        nextArray[row][col] = DEAD;
                    }
                }
            }
        }
        swapLiveAndNext();
        liveCellCount = countLiveCells();
    }
    private int countLiveCells(){
        int liveCells = 0;
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                if (liveArray[row][col] == 1){
                    liveCells++;
                }
            }
        }
        return liveCells;
    }
    private void fillLive(){
        int index = 0;
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                if(index >= liveCellCount) {
                    break;
                }
                nextArray[row][col] = LIVE;
                index++;
            }
        }
        randomizeViaFisherYatesKnuth();
        swapLiveAndNext();
    }

}
