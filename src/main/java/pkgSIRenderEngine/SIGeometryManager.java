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
                    for (int direction : directions) {
                        vertices[verticesIndex] = direction;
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
        int verticesIndex = 0;
        float[] vertices = new float[myIndx];
        for (int row = 0; row < rowTiles; row++) {
            for (int column = 0; column < columnTiles; column++) {
                int xmin = OFFSET + (PADDING * column) + (SIZE * column);
                int ymin = winWidthHeight[1] - OFFSET - SIZE - (PADDING * row) - (SIZE * row);
                int[] directions = {xmin, ymin, xmin+SIZE, ymin, xmin+SIZE,
                        ymin+SIZE, xmin, ymin+SIZE};
                for (int direction : directions) {
                    vertices[verticesIndex] = direction;
                    verticesIndex++;
                }
            }
        }
        return vertices;
    }


    protected int[] generateTileIndices(final SIGoLArray myGolA){
        int numIndices = myGolA.liveCellCount * IPV;
        int[] indices = new int[numIndices];
        int tileNum = myGolA.liveCellCount;
        return mapIndices(tileNum, indices);
    }

    protected int[] generateTileIndices(final int rows, final int cols) {
        int numIndices = IPV * rows * cols;
        int[] indices = new int[numIndices];
        int tileNum = rows*cols;
        return mapIndices(tileNum, indices);
    }

    protected int[] mapIndices(int tileNum, int[] indices){
        int indicesIndex = 0;
        for (int tileIndex = 0; tileIndex < tileNum; tileIndex++) {
            int start = tileIndex * VPT; //4
            int[] directions = {start, start+1, start+2, start, start+2, start+3};
            for (int direction : directions) {
                indices[indicesIndex] = direction;
                indicesIndex++;
            }
        }
        return indices;
    }





}
