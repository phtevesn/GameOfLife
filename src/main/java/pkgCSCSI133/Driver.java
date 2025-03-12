
package pkgCSCSI133;
import pkgSIRenderEngine.SIRenderer;
import pkgSIUtils.SIWindowManager;
public class Driver {
    public static void main(String[] args) {
        final int numRows = 6, numCols = 7, polyLength = 50, polyOffset = 10,
                polyPadding = 20;
        final int winWidth = (polyLength + polyPadding) * numCols + 2 * polyOffset;
        final int winHeight = (polyLength + polyPadding) * numRows + 2 *
                polyOffset;
        final int winOrgX = 50, winOrgY = 80;
        final SIWindowManager myWM = SIWindowManager.get(winWidth, winHeight,
                winOrgX, winOrgY);
        final SIRenderer myRenderer = new SIRenderer(myWM);
        myRenderer.render(polyOffset, polyPadding, polyLength, numRows, numCols);
    } // public static void main(String[] args)
} // public class Driver
