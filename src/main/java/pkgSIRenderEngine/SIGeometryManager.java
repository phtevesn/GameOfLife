package pkgSIRenderEngine;

import pkgSIUtils.SIGoLArray;
import pkgSIUtils.SIPingPongArray;

public class SIGeometryManager {
    private final int VPT = 4;
    private final int FPV = 2;
    private final int IPV = 6; //may have to create a spot file for this

    final private int NUM_COLS, NUM_ROWS;
    final private int PADDING, OFFSET, SIZE;
    private SIPingPongArray myPPArray;  //might not use this as of now may not need for implementation
    final private int TOTAL_PRIMS; //the no of squares that can exist
    final private int[] winWidthHeight;

    protected SIGeometryManager(int maxRows, int maxCols, int offset, int size,
                                int padding, int[] WinWidthHeight) {
        NUM_COLS = maxCols;
        NUM_ROWS = maxRows;
        PADDING = padding;
        OFFSET = offset;
        SIZE = size;
        this.winWidthHeight = WinWidthHeight;
        TOTAL_PRIMS = NUM_ROWS * NUM_COLS;
        myPPArray = new SIPingPongArray(maxRows, maxCols);
    }
    /*
    protected float[] generateTilesVertices(final int rowTiles, final int colTiles) {}
    protected boolean fillArrayWithTileVertices(float[] vertices, int startIndex, float xmin, float ymin){}
    protected int[] generateTileIndices(final int totalTiles){}
    protected float[] generateTilesVertices(final SIGoLArray myGolA, float[] vertices){}

     */
    private float[] calculateVertices(final int totalVertices, int[][] liveArray){
        float[] vertices = new float[totalVertices];
        int verticesIndex = 0;
        for (int row = 0; row < NUM_ROWS; row++){
            for (int col = 0; col < NUM_COLS; col++){
                if (liveArray[row][col] == 1){
                    int xmin = OFFSET + (PADDING * col) + (SIZE * col);
                    int ymin = winWidthHeight[1] - OFFSET - SIZE - (PADDING * row) - (SIZE * row);
                    int[] directions = {xmin, ymin, xmin+SIZE, ymin, xmin+SIZE,
                            ymin+SIZE, xmin, ymin+SIZE};
                    for (int index = 0; index < directions.length; index++){
                        vertices[verticesIndex] = directions[index];
                        verticesIndex++;
                    }
                }
            }
        }
        return vertices;
    }

    protected float[] generateTileVertices(final SIGoLArray myGolA){
        int totalVertices = myGolA.liveCellCount * VPT * FPV;
        int[][] liveArray = myGolA.getArray();
        return calculateVertices(totalVertices, liveArray);
    }


    protected float[] generateTileVertices(final int rowTiles, final int columnTiles){
        int myIndx = rowTiles * columnTiles * VPT * FPV;
        int vCount = 0;
        float[] vertices = new float[myIndx];
        for (int row = 0; row < rowTiles; row++) {
            for (int column = 0; column < columnTiles; column++) {
                int xmin = OFFSET + (PADDING * column) + (SIZE * column);
                int ymin = winWidthHeight[1] - OFFSET - SIZE - (PADDING * row) - (SIZE * row);
                vertices[vCount] = xmin;
                vCount++;
                vertices[vCount] = ymin;
                vCount++;
                vertices[vCount] = xmin + SIZE;
                vCount++;
                vertices[vCount] = ymin;
                vCount++;
                vertices[vCount] = xmin + SIZE;
                vCount++;
                vertices[vCount] = ymin + SIZE;
                vCount++;
                vertices[vCount] = xmin;
                vCount++;
                vertices[vCount] = ymin + SIZE;
                vCount++;
            }
        }
        return vertices;
    }

    protected int[] generateTileIndices(final SIGoLArray myGolA){
        int numIndices = myGolA.liveCellCount * IPV;
        int[] indices = new int[numIndices];
        int indicesIndex = 0;
        int tileNum = myGolA.liveCellCount;
        for (int tileIndex = 0; tileIndex < tileNum; tileIndex++){
            int start = tileIndex * VPT;
            int[] directions = {start, start+1, start+2, start, start+2, start+3};
            for (int index = 0; index < directions.length; index++){
                indices[indicesIndex] = directions[index];
                indicesIndex++;
            }
        }
        return indices;
    }

    protected int[] generateTileIndices(final int rows, final int cols) {
        int numIndices = IPV * rows * cols;
        int[] indices = new int[numIndices];
        int indicesCount = 0;
        int tileNum = rows*cols;
        for (int tileNumCount = 0; tileNumCount < tileNum; tileNumCount++) {
            //int startIndex = tileNumCount * IPV; //6
            int startIV = tileNumCount * VPT; //4
            indices[indicesCount] = startIV;
            indicesCount++;
            indices[indicesCount] = startIV + 1;
            indicesCount++;
            indices[indicesCount] = startIV + 2;
            indicesCount++;
            indices[indicesCount] = startIV;
            indicesCount++;
            indices[indicesCount] = startIV + 2;
            indicesCount++;
            indices[indicesCount] = startIV + 3;
            indicesCount++;
        }
        return indices;
    }



}
