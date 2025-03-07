package pkgSIUtils;

import org.joml.Matrix4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.*;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.system.MemoryUtil.*;

public class SIWindowManager {
    private static GLFWFramebufferSizeCallback resizeWindow =
        new GLFWFramebufferSizeCallback(){
            @Override
            public void invoke(long window, int width, int height){
                glViewport(0,0,width, height);
            }
        };
    private static SIWindowManager my_window;
    private static long glfwWindow = -1;
    private static int win_height;
    private static int win_width;

    private static final int DEFAULT_WIN_HEIGHT = 600;
    private static final int DEFAULT_WIN_WIDTH = 900;


    private SIWindowManager() {
        glfwWindow = glfwCreateWindow(win_width, win_height, "SI Window", NULL, NULL);
    }

    protected static void setWinWidth(int width, int height) {
        win_width = width;
        win_height = height;
        if (glfwWindow < 0){
            my_window = new SIWindowManager();
        } else{
            resizeWindow.invoke(glfwWindow, width, height);
        }
    }

    public static SIWindowManager get(){
        setWinWidth(DEFAULT_WIN_WIDTH, DEFAULT_WIN_HEIGHT);
        return my_window;
    }

    public static SIWindowManager get(int width, int height) {
        setWinWidth(width, height);
        return my_window;
    }

    public static void setWindowPosition(int orgX, int orgY) {
        if (glfwWindow > 0) {
            glfwSetWindowPos(glfwWindow, orgX, orgY);
        }  //  if (glfwWindow > 0)
    }  //  public void setWindowPosition(...)

    public static SIWindowManager get(int width, int height, int orgX, int orgY) {
        get(width, height);
        setWindowPosition(orgX, orgY);
        return my_window;
    }  //  public SIWindowManager get(...)

    public void enableResizeWindowCallback() {
        glfwSetFramebufferSizeCallback(glfwWindow, resizeWindow);
    }  //  public void enableResizeWindowCallback(...)


    //for these i probably have to check if a window address is there or not
    public void updateContextToThis(){
        glfwMakeContextCurrent(glfwWindow);
    }

    public void destroyGlfwWindow() {
        glfwDestroyWindow(glfwWindow);
        glfwWindow = -1;
    }
    public boolean isGlfwWindowClosed(){
        return glfwWindowShouldClose(glfwWindow);
    }
    public boolean swapBuffers(){
        if (glfwWindow < 0){
            return false;
        }
        glfwSwapBuffers(glfwWindow);
        return true;
    }
    private static void initGlfwWindow(){

    }
    public int[] getWindowSize(){
        int[] size = new int[2];
        size[0] = win_width;
        size[1] = win_height;
        return size;
    }




}
