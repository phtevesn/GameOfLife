package pkgSIRenderEngine;

import pkgSIUtils.SIGoLArray;
import pkgSIUtils.SIPingPongArray;

public class SIGeometryManager {
    private final int VPT = 4;
    private final int FPV = 2;
    private final int IPV = 6;
    final private int NUM_COLS, NUM_ROWS;
    final private int PADDING, OFFSET, SIZE;
    private SIPingPongArray myPPArray;
    final private int TOTAL_PRIMS;
    final private int[] winWidthHeight;

    protected SIGeometryManager(final int maxRows, final int maxCols, final int offset,
                                final int size, final int padding, final int[] WinWidthHeight) {
        NUM_COLS = maxCols;
        NUM_ROWS = maxRows;
        PADDING = padding;
        OFFSET = offset;
        SIZE = size;
        this.winWidthHeight = WinWidthHeight;
        TOTAL_PRIMS = NUM_ROWS * NUM_COLS;
        myPPArray = new SIPingPongArray(maxRows, maxCols);
    } //  protected SIGeometryManage()

    protected float[] generateTileVertices(final SIGoLArray myGolA){
        int totalVertices = myGolA.getLiveCellCount() * VPT * FPV;
        int[][] liveArray = myGolA.getArray();
        float[] vertices = new float[totalVertices];
        int verticesIndex = 0;
        for (int row = 0; row < NUM_ROWS; row++){
            for (int col = 0; col < NUM_COLS; col++){
                if (liveArray[row][col] == 1){
                    verticesIndex = mapVertices(row, col, vertices, verticesIndex);
                } // if (liveArray[row][col] == 1)
            } //for (int col = 0; col < NUM_COLS; col++)
        } // for (int row = 0; row < NUM_ROWS; row++)
        return vertices;
    } // protected float[] generateTileVertices(final SIGoLArray myGolA

    protected float[] generateTileVertices(final int rowTiles, final int columnTiles){
        int myIndx = rowTiles * columnTiles * VPT * FPV;
        int verticesIndex = 0;
        float[] vertices = new float[myIndx];
        for (int row = 0; row < rowTiles; row++) {
            for (int column = 0; column < columnTiles; column++) {
                verticesIndex = mapVertices(row, column, vertices, verticesIndex);
            } // for (int column = 0; column < columnTiles; column++)
        } //  for (int row = 0; row < rowTiles; row++)
        return vertices;
    } // protected float[] generateTileVertices(final int rowTiles, final int columnTiles)

    private int mapVertices(final int row, final int col, final float[] vertices,
                            int verticesIndex){
        int xmin = OFFSET + (PADDING * col) + (SIZE * col);
        int ymin = winWidthHeight[1] - OFFSET - SIZE - (PADDING * row) - (SIZE * row);
        int[] directions = {xmin, ymin, xmin+SIZE, ymin, xmin+SIZE,
                ymin+SIZE, xmin, ymin+SIZE};
        for (int direction : directions) {
            vertices[verticesIndex] = direction;
            verticesIndex++;
        } // for (int direction : directions)
        return verticesIndex;
    } // private int  mapVertices(int row, int col, float[] vertices, int verticesIndex)

    protected int[] generateTileIndices(final SIGoLArray myGolA){
        int numIndices = myGolA.getLiveCellCount() * IPV;
        int[] indices = new int[numIndices];
        int tileNum = myGolA.getLiveCellCount();
        mapIndices(tileNum, indices);
        return indices;
    } //protected int[] generateTileIndices(final SIGoLArray myGolA)

    protected int[] generateTileIndices(final int rows, final int cols) {
        int numIndices = IPV * rows * cols;
        int[] indices = new int[numIndices];
        int tileNum = rows*cols;
        mapIndices(tileNum, indices);
        return indices;
    } //protected int[] generateTileIndices(final int rows, final int cols)

    private void mapIndices(final int tileNum, int[] indices){
        int indicesIndex = 0;
        for (int tileIndex = 0; tileIndex < tileNum; tileIndex++) {
            int start = tileIndex * VPT; //4
            int[] directions = {start, start+1, start+2, start, start+2, start+3};
            for (int direction : directions) {
                indices[indicesIndex] = direction;
                indicesIndex++;
            } // for (int direction : directions)
        }  // for (int tileIndex = 0; tileIndex < tileNum; tileIndex++
    } // private void mapIndices(int tileNum, int[] indices
}//public class SIGeometryManager
