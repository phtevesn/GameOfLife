package pkgCSCSI133;

import pkgSIUtils.SIPingPongArrayLive;

import static org.junit.jupiter.api.Assertions.*;

class DriverTest_1 {
    private static boolean ULT_DEBUG = false;
    final private static String inputFile = "ult_a_input.txt";
    final private static String verifyFile = "ult_a_verify.txt";

    public static void main(String[] args) {
        ult_1();
        ult_2();
        ult_3();
        ult_4();
        test();
    } // public static void main(String[] args)



    private static boolean ult_1() {
        boolean retVal = false;
        SIPingPongArrayLive input = new SIPingPongArrayLive();
        SIPingPongArrayLive verify = new SIPingPongArrayLive();
        input.loadFile(inputFile);
        verify.loadFile(verifyFile);
        input.swapLiveAndNext();
        verify.swapLiveAndNext();

        input.invertArray();
        input.swapLiveAndNext();

        int[][] curVerifyArray = verify.getArray();
        if (input.compareArrays(curVerifyArray)) {
            System.out.println("ult_1: PASS");
            retVal = true;
        } else {
            System.out.println("ult_1: FAIL");
        }
        //input.printArray();
        //System.out.println("|------------------------------|");
        //verify.printArray();
        return retVal;
    } //private static boolean ult_1()

    private static boolean ult_2() {
        boolean retVal = false;
        SIPingPongArrayLive checkDefValue = new SIPingPongArrayLive();
        checkDefValue.loadFile(inputFile);
        checkDefValue.swapLiveAndNext();

        int defaultInt = checkDefValue.getDefaultValue();
        //default values should be inputted at coordinates
        //(2,6) (3,3) (3,4) (3,5) (3,6) (4,5) (4,6)
        int[][] coord = {{2,6}, {3,3}, {3,4}, {3,5},
                {3,6},{4,5},{4,6}};
        int[][] curArray = checkDefValue.getArray();
        for (int index = 0; index < coord.length; index++) {
            if (curArray[coord[index][0]][coord[index][1]] != defaultInt){
                System.out.println("ult_2: FAIL");
                return retVal;
            }
        }
        System.out.println("ult_2: PASS");
        retVal = true;
        return retVal;
    } //private static boolean ult_2()

    private static boolean ult_3() {
        boolean retVal = false;
        SIPingPongArrayLive checkSwap = new SIPingPongArrayLive();
        checkSwap.loadFile(inputFile);

        checkSwap.swapLiveAndNext();
        int[][] temp = checkSwap.getArray();
        checkSwap.swapLiveAndNext();
        if (!checkSwap.compareArrays(temp)){
            System.out.println("ult_3: FAIL");
            return retVal;
        }

        checkSwap.setCell(0,0,2);
        checkSwap.swapLiveAndNext();
        if (checkSwap.compareArrays(temp)){
            System.out.println("ult_3: FAIL");
            return retVal;
        }

        temp = checkSwap.getArray();
        checkSwap.swapLiveAndNext();
        if (!checkSwap.compareArrays(temp)){
            System.out.println("ult_3: FAIL");
            return retVal;
        } else {
            System.out.println("ult_3: PASS");
            retVal = true;
        }
        return retVal;
    } //private static boolean ult_3()

    private static boolean ult_4() {
        boolean retVal = false;
        SIPingPongArrayLive testRandomize = new SIPingPongArrayLive();
        int[][][] arrayStorage = new int[10][][];
        testRandomize.loadFile(inputFile);
        testRandomize.swapLiveAndNext();

        for (int index = 0; index < arrayStorage.length; index++) {
            arrayStorage[index] = testRandomize.getArray().clone();
            testRandomize.randomizeViaFisherYatesKnuth();
            testRandomize.swapLiveAndNext();
        }

        for (int index = 0; index < arrayStorage.length; index++) {
            for (int comp_index = index + 1; comp_index < arrayStorage.length; comp_index++) {
                if(!areDifferent(arrayStorage[index], arrayStorage[comp_index])){
                    System.out.println("ult_4: FAIL");
                    return retVal;
                }
            }
        }
        System.out.println("ult_4: PASS");
        retVal = true;
        return retVal;
    } //private static boolean ult_4()

    //for ult_4()
    private static boolean areDifferent(int[][] liveArray, int[][] otherArray){
        int ROWS = liveArray.length;
        int COLS = liveArray[0].length;
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (liveArray[row][col] != otherArray[row][col]){
                    return true;
                }
            }
        }
        return false;
    } //private static boolean areDifferent()
    /*
    private static void printArray(int[][] array){
        for (int row = 0; row < array.length; row++) {
            for (int col = 0; col < array[row].length; col++) {
                System.out.print(array[row][col] + " ");
            }
            System.out.println();
        }
    }
     */

    private static void test(){
        //11 at 3 3
        SIPingPongArrayLive test = new SIPingPongArrayLive();
        test.loadFile(inputFile);
        test.swapLiveAndNext();

        int x = test.countLiveDegreeTwoNeighbors(3,3);
        System.out.println(x);
    }
}