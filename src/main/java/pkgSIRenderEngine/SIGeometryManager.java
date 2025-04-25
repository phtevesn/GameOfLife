package pkgSIRenderEngine;

import pkgSIUtils.SIGoLArray;
import pkgSIUtils.SIPingPongArray;

public class SIGeometryManager {
    final private int NUM_COLS, NUM_ROWS;
    final private int PADDING, OFFSET, SIZE;
    private SIPingPongArray myPPArray;
    final private int TOTAL_PRIMS; //the no of squares that can exist
    final private int[] WinWidthHeight;

    protected SIGeometryManager(int maxRows, int maxCols, int offset, int size,
                                int padding, int[] WinWidthHeight) {
        NUM_COLS = maxCols;
        NUM_ROWS = maxRows;
        PADDING = padding;
        OFFSET = offset;
        SIZE = size;
        this.WinWidthHeight = WinWidthHeight;
        TOTAL_PRIMS = NUM_ROWS * NUM_COLS;
        myPPArray = new SIPingPongArray(maxRows, maxCols); //unsure what this is for
    }
    /*
    protected float[] generateTilesVertices(final int rowTiles, final int colTiles) {}
    protected boolean fillArrayWithTileVertices(float[] vertices, int startIndex, float xmin, float ymin){}
    protected int[] generateTileIndices(final int totalTiles){}
    protected float[] generateTilesVertices(final SIGoLArray myGolA, float[] vertices){}

     */
}
