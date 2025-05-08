package pkgSIUtils;

public class SIGoLArray extends SIPingPongArray{
    final private int DEFAULT_SIZE = 50;
    private int liveCellCount;

    public SIGoLArray() {
        intializeVariables(DEFAULT_SIZE, DEFAULT_SIZE);
    }//public SIGoLArray()

    public SIGoLArray(final String myDataFile){
        loadFile(myDataFile);
        liveCellCount = countLiveCells();
    } // public SIGoLArray(final String myDataFile)

    public SIGoLArray(final int rows, final int cols){
        intializeVariables(rows, cols);
        liveCellCount = (rows * cols)/5; //20% of will be live cells
        fillLive();
    } //   public SIGoLArray(final int rows, final int cols

    public SIGoLArray(final int rows, final int cols, final int numAlive){
        intializeVariables(rows, cols);
        liveCellCount = numAlive;
        fillLive();
    } // public SIGoLArray(final int rows, final int cols, final int numAlive

    public void onTickUpdate(){
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                int sumNN = sumOfNN(row, col);
                if (liveArray[row][col] == LIVE){
                    if (sumNN < 2 || sumNN > 3){
                        nextArray[row][col] = DEAD;
                    } // if (sumNN < 2 || sumNN > 3
                } else {
                    if (sumNN == 3){
                        nextArray[row][col] = LIVE;
                    }
                } // if (liveArray[row][col] == LIVE
            } // for (int col = 0; col < COLS; col++)
        } // for (int row = 0; row < ROWS; row++)
        swapLiveAndNext();
        liveCellCount = countLiveCells();
    } // public void onTickUpdate()

    public int getLiveCellCount() {
        liveCellCount = countLiveCells();
        return liveCellCount;
    } // getLiveCellCount()

    private int countLiveCells(){
        int liveCells = 0;
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                if (liveArray[row][col] == 1){
                    liveCells++;
                } // if (liveArray[row][col] == 1)
            } //for (int col = 0; col < COLS; col++)
        }// for (int row = 0; row < ROWS; row++)
        return liveCells;
    } // private int countLiveCells()

    private void fillLive(){
        int index = 0;
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                if(index >= liveCellCount) {
                    break;
                }
                nextArray[row][col] = LIVE;
                index++;
            } // for (int col = 0; col < COLS; col++)
        } // for (int row = 0; row < ROWS; row++)
        randomizeViaFisherYatesKnuth();
        swapLiveAndNext();
    } // private void fillLive()
} //public class SIGoLArray extends SIPingPongArray
