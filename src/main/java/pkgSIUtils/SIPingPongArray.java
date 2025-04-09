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
    private record RCPair(int row, int col){}
    protected final String pathToFiles = "src\\main\\resources\\";
    private final int DEFAULT_SIZE = 5;

    public SIPingPongArray(){
        intializeVariables(DEFAULT_SIZE, DEFAULT_SIZE, 0, DEFAULT_SIZE*DEFAULT_SIZE);
        randomizeInRandRange();
    }

    public SIPingPongArray(final int numRows, final int numCols) {
        intializeVariables(numRows, numCols, 0, numRows*numCols);
        randomizeInRandRange();
    }

    public SIPingPongArray(final int numRows, final int numCols,
                           final int randMin, final int randMax) {
        intializeVariables(numRows, numCols, randMin, randMax);
        randomizeInRandRange();
    }

    protected void intializeVariables(final int numRows, final int numCols,
                                    final int randMin, final int randMax) {
        ROWS = numRows;
        COLS = numCols;
        RAND_MIN = randMin;
        RAND_MAX = randMax;
        liveArray = new int[ROWS][COLS];
        nextArray = new int[ROWS][COLS];
        DEFAULT_INT = 99;
    }

    public void swapLiveAndNext(){
        int[][] temp = liveArray;
        liveArray = nextArray;
        nextArray = temp;
        copyToNextArray();
    }

    public void printArray(){
        for (int row = 0; row < ROWS; row++) {
            System.out.print("\t"+ row + "\t");
            for (int col = 0; col < COLS; col++) {

                System.out.print(liveArray[row][col] + "\t");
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


    public void loadFile(String fileName){
        String pathName = pathToFiles + fileName;
        File file = new File(pathName);
        /*
        try (Scanner scanner = new Scanner(file)) {
            int defaultInt = scanner.nextInt();
            scanner.nextLine(); //flush buffer
            int rows = scanner.nextInt();
            int cols = scanner.nextInt();
            scanner.nextLine(); //flush buffer

            ROWS = rows;
            COLS = cols;
            DEFAULT_INT = defaultInt;
            nextArray = new int[ROWS][COLS];

            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLS; col++) {
                    if (col == 0){
                        scanner.nextInt(); //skip the row labels.
                    }
                    nextArray[row][col] = scanner.nextInt();
                }
                scanner.nextLine(); //flush buffer
            }
            //creating new arrays to adjust for possible size change.
            swapLiveAndNext();
            nextArray = new int[ROWS][COLS];
            copyToNextArray();

        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }

         */

        try {
            BufferedReader myReader = new BufferedReader(new FileReader(pathName));
            DEFAULT_INT = Integer.parseInt(myReader.readLine());
            String[] size = myReader.readLine().split("\\s+");
            ROWS = Integer.parseInt(size[0]);
            COLS = Integer.parseInt(size[1]);

            String line;
            while ((line = myReader.readLine()) != null) {
                // Process each line here
                int[] readRow = Arrays.stream(line.split("\\s+"))
                        .mapToInt(Integer::parseInt)
                        .toArray();
                int curRow = readRow[0];

                for (int curCol = 1; curCol < readRow.length; ++curCol) {
                    nextArray[curRow][curCol-1] = readRow[curCol];
                }  //  for(int curCol = 0; curCol < readRow.length; ++curCol)
            }  //  while ((line = myReader.readLine()) != null)

            myReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
        }
        return neighbors;
    }
    public void updateToNearestNNSum(){
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                int sum = 0;
                RCPair[] neighbors = getNearestNeighborsArray(row, col);
                for (int index = 0; index < neighbors.length; index++){
                    int neighborRow = neighbors[index].row;
                    int neighborCol = neighbors[index].col;
                    sum += liveArray[neighborRow][neighborCol];
                }
                nextArray[row][col] = sum;
            }
        }
    }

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
                    }
                }
                myWriter.newLine();
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    public void save(){
        String fileName = "ppa_data.txt";
        save(fileName);
    }

    public int[][] getArray(){
        return liveArray.clone();
    }

    private void fillNextFromInput(int[] flatArray){
        int flatArrayIndex = 0;
        for (int row = 0; row < ROWS; row++){
            for (int col = 0; col < COLS; col++){
                nextArray[row][col] = flatArray[flatArrayIndex];
                flatArrayIndex++;
            }
        }
    }

    //not sure if this is suppose to be public
    private void copyToNextArray(){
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

    private void randomizeInRandRange(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                nextArray[row][col] = rand.nextInt(RAND_MIN, RAND_MAX);
            }
        }
        //randomize();
    }
}