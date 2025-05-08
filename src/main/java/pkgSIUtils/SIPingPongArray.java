package pkgSIUtils;

import java.io.*;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class SIPingPongArray {
    protected int ROWS;
    protected int COLS;
    private int RAND_MIN;
    private int RAND_MAX;
    protected int[][] liveArray;
    protected int[][] nextArray;
    protected int DEFAULT_INT;
    private final Random rand = new Random();
    protected record RCPair(int row, int col){}
    protected final String pathToFiles = "src\\main\\resources\\";
    protected final int DEFAULT_SIZE = 5;
    protected final int DEAD = 0;
    protected final int LIVE = 1;

    public SIPingPongArray(){
        intializeVariables(DEFAULT_SIZE, DEFAULT_SIZE, 0, DEFAULT_SIZE*DEFAULT_SIZE);
        randomizeInRandRange();
    } //public SIPingPongArray()

    public SIPingPongArray(final int numRows, final int numCols) {
        intializeVariables(numRows, numCols, 0, numRows*numCols);
        randomizeInRandRange();
    } //public SIPingPongArray(final int numRows, final int numCols)

    public SIPingPongArray(final int numRows, final int numCols,
                           final int randMin, final int randMax) {
        intializeVariables(numRows, numCols, randMin, randMax);
        randomizeInRandRange();
    } //  public SIPingPongArray(final int numRows, final int numCols ... )

    protected void intializeVariables(final int numRows, final int numCols){
        ROWS = numRows;
        COLS = numCols;
        liveArray = new int[ROWS][COLS];
        nextArray = new int[ROWS][COLS];
        DEFAULT_INT = 99;
    } // protected void intializeVariables(final int numRows, final int numCols)

    protected void intializeVariables(final int numRows, final int numCols,
                                    final int randMin, final int randMax) {
        intializeVariables(numRows, numCols);
        RAND_MIN = randMin;
        RAND_MAX = randMax;
    } // protected void intializeVariables(final int numRows, final int numCols...)

    public void swapLiveAndNext(){
        int[][] temp = liveArray;
        liveArray = nextArray;
        nextArray = temp;
        copyToNextArray();
    } //public void swapLiveAndNext()

    public void printArray(){
        for (int row = 0; row < ROWS; row++) {
            System.out.print("\t"+ row + "\t");
            for (int col = 0; col < COLS; col++) {

                System.out.print(liveArray[row][col] + "\t");
            } // for (int col = 0; col < COLS; col++
            System.out.println();
        } // for (int row = 0; row < ROWS; row++)
    } // public void printArray()

    public void setCell(int row, int col, int value){
        nextArray[row][col] = value;
    }

    public void randomizeViaFisherYatesKnuth(){
        for (int index = 0; index < ROWS * COLS; index++) {
            int curRow = (int) (index / COLS);
            int curCol = index % COLS;

            int randIndex = rand.nextInt(index, ROWS * COLS );
            int nextRow = (int) (randIndex / COLS);
            int nextCol = randIndex % COLS;

            int temp = nextArray[curRow][curCol];
            nextArray[curRow][curCol] = nextArray[nextRow][nextCol];
            nextArray[nextRow][nextCol] = temp;
        } // for (int index = 0; index < ROWS * COLS; index++)
    } // public void randomizeViaFisherYatesKnuth()

    public void loadFile(String fileName){
        String pathName = pathToFiles + fileName;
        try {
            BufferedReader myReader = new BufferedReader(new FileReader(pathName));
            DEFAULT_INT = Integer.parseInt(myReader.readLine());
            String[] size = myReader.readLine().split("\\s+");
            ROWS = Integer.parseInt(size[0]);
            COLS = Integer.parseInt(size[1]);
            nextArray = new int[ROWS][COLS];
            liveArray = new int[ROWS][COLS];

            String line;
            while ((line = myReader.readLine()) != null) {
                int[] readRow = Arrays.stream(line.split("\\s+"))
                        .mapToInt(Integer::parseInt)
                        .toArray();
                int curRow = readRow[0];

                for (int curCol = 1; curCol < readRow.length; ++curCol) {
                    nextArray[curRow][curCol-1] = readRow[curCol];
                } //  for(int curCol = 0; curCol < readRow.length; ++curCol)

                if (ROWS+1 - readRow.length > 0){
                    for (int finishCol = readRow.length - 1; finishCol < ROWS; ++finishCol) {
                        nextArray[curRow][finishCol] = DEFAULT_INT;
                    }
                }
            }  //  while ((line = myReader.readLine()) != null)
            myReader.close();
            swapLiveAndNext();
            copyToNextArray();
        } catch (IOException e) {
            e.printStackTrace();
        }
    } //loadFile(String fileName)

    public RCPair[] getNearestNeighborsArray(final int orgRow, final int orgCol){
        final int NUM_NN = 8;
        RCPair myRc = new RCPair(orgRow, orgCol);
        RCPair[] neighbors = new RCPair[NUM_NN];
        int nextRow = (orgRow + 1) % ROWS;
        int nextCol = (orgCol + 1) % COLS;
        int prevRow = (ROWS + orgRow- 1) % ROWS;
        int prevCol = (ROWS + orgCol - 1) % COLS;
        int[][] directions ={{nextRow, prevCol}, {nextRow, orgCol}, {nextRow, nextCol},
                {orgRow,nextCol},{prevRow, nextCol}, {prevRow, orgCol}, {prevRow, prevCol},
                {orgRow, prevCol}};
        for (int index = 0; index < NUM_NN; index++) {
            neighbors[index] = new RCPair(directions[index][0], directions[index][1]);
        } // for (int index = 0; index < NUM_NN; index++)
        return neighbors;
    } // public RCPair[] getNearestNeighborsArray(final int orgRow, final int orgCol)

    public void updateToNearestNNSum(){
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                int sum = sumOfNN(row, col);
                nextArray[row][col] = sum;
            }// for (int col = 0; col < COLS; col++)
        }// for (int row = 0; row < ROWS; row++)
    } //  public void updateToNearestNNSum()

    protected int sumOfNN(int row, int col){
        int sum = 0;
        RCPair[] neighbors = getNearestNeighborsArray(row, col);
        for (int index = 0; index < neighbors.length; index++){
            int neighborRow = neighbors[index].row;
            int neighborCol = neighbors[index].col;
            sum += liveArray[neighborRow][neighborCol];
        } //  for (int index = 0; index < neighbors.length; index++)
        return sum;
    } // protected int sumOfNN(int row, int col)

    public void save(final String dataFileName){
        String pathName = pathToFiles + dataFileName;
        File file = new File(pathName);

        try(BufferedWriter myWriter = new BufferedWriter(new FileWriter(file))){
            myWriter.write(Integer.toString(DEFAULT_INT));
            myWriter.newLine();
            myWriter.write(Integer.toString(ROWS) + " " + Integer.toString(COLS));
            myWriter.newLine();
            int lineNumber = 0;
            for (int[] myRow: liveArray){
                myWriter.write(lineNumber++ + " ");
                for (int myVal : myRow){
                    myWriter.write(myVal + " ");
                }
                //fill with defaultInt here
                if (myRow.length < ROWS){
                    for (int defaultIntFill = 0; defaultIntFill <
                            ROWS - myRow.length; defaultIntFill++){
                        myWriter.write(DEFAULT_INT + " ");
                    } //for (int defaultIntFill = 0; defaultIntFill...)
                } // for (int myVal : myRow){
                myWriter.newLine();
            } // for (int[] myRow: liveArray){
        } catch (IOException e){
            e.printStackTrace();
        }
    } // public void save(final String dataFileName)

    public void save(){
        String fileName = "ppa_data.txt";
        save(fileName);
    } //   public void save()

    public int[][] getArray(){
            return Arrays.stream(liveArray)
            .map(int[]::clone).toArray(int[][]::new);
    } // public int[][] getArray()

    private void fillNextFromInput(int[] flatArray){
        int flatArrayIndex = 0;
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                nextArray[row][col] = flatArray[flatArrayIndex];
                flatArrayIndex++;
            } // for (int col = 0; col < COLS; col++)
        } //  for (int row = 0; row < ROWS; row++)
    } // private void fillNextFromInput(int[] flatArray)

    private void copyToNextArray(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                nextArray[row][col] = liveArray[row][col];
            }  // for (int col = 0; col < COLS; col++)
        } // for (int row = 0; row < ROWS; row++)
    } // Customize Toolbar…

    private void randomizeInRandRange(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                nextArray[row][col] = rand.nextInt(RAND_MIN, RAND_MAX);
            } //for (int col = 0; col < COLS; col++)
        } // for (int row = 0; row < ROWS; row++)
    } // private void randomizeInRandRange()
}