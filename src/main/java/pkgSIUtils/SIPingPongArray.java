package pkgSIUtils;

import java.util.Random;

public class SIPingPongArray {
    private int ROWS;
    private int COLS;
    private int RAND_MIN;
    private int RAND_MAX;
    private int[][] liveArray;
    private int[][] nextArray;
    private final int DEFAULT_INT = 99;
    private Random rand;

    public SIPingPongArray(final int numRows, final int numCols,
                           final int randMin, final int randMax) {
        ROWS = numRows;
        COLS = numCols;
        RAND_MIN = randMin;
        RAND_MAX = randMax;
        liveArray = new int[ROWS][COLS];
        nextArray = new int[ROWS][COLS];
        rand = new Random();
        randomizeInRandRange();
    }

    public void swapLiveAndNext(){
        int[][] temp = liveArray;
        liveArray = nextArray;
        nextArray = temp;
        fillNextFromLive();
    }

    public void printArray(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                System.out.print(liveArray[row][col] + " ");
            }
            System.out.println();
        }
    }

    public void setCell(int row, int col, int value){
        nextArray[row][col] = value;
    }

    public void randomizeViaFisherYatesKnuth(){
        randomize();
    }

    private void fillNextFromLive(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                nextArray[row][col] = liveArray[row][col];
            }
        }
    }

    private void randomize() {
        for (int index = 0; index < ROWS * COLS; index++) {
            int curRow = (int) (index / COLS);
            int curCol = index % COLS;

            int randIndex = rand.nextInt(index, ROWS * COLS );
            int nextRow = (int) (randIndex / COLS);
            int nextCol = randIndex % COLS;

            int temp = nextArray[curRow][curCol];
            nextArray[curRow][curCol] = nextArray[nextRow][nextCol];
            nextArray[nextRow][nextCol] = temp;
        }
    }

    private void randomizeInRange(){
        int nextArrayIndex = 0;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                nextArray[row][col] = nextArrayIndex;
                nextArrayIndex++;
            }
        }
        randomize();
    }

    private void randomizeInRandRange(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                nextArray[row][col] = rand.nextInt(RAND_MIN, RAND_MAX);
            }
        }
        randomize();
    }



}