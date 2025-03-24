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
                    win_width  = width;
                    win_height = height;
                    glViewport(0,0,width, height);
                }
            };
    private static SIWindowManager my_window;
    private static long glfwWindow = -1;
    private static int win_height;
    private static int win_width;

    private SIWindowManager(){
        initGlfwWindow();
    }

    //before calling this function i need to set the height and width
    private static void initGlfwWindow(){
        GLFWErrorCallback errorCallback;
        GLFWKeyCallback keyCallback;
        //GLFWFramebufferSizeCallback fbCallback;
        glfwSetErrorCallback(errorCallback =
                GLFWErrorCallback.createPrint(System.err));
        if (!glfwInit())
            throw new IllegalStateException("Unable to initialize GLFW");
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        glfwWindowHint(GLFW_SAMPLES, 8);

        glfwWindow = glfwCreateWindow(win_width, win_height, "CSC 133", NULL, NULL);

        if (glfwWindow == NULL)
            throw new RuntimeException("Failed to create the GLFW window");
        glfwSetKeyCallback(glfwWindow, keyCallback = new GLFWKeyCallback() {
            @Override
            public void invoke(long window, int key, int scancode, int action, int
                    mods) {
                if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE)
                    glfwSetWindowShouldClose(window, true);
            }
        });

        glfwSetFramebufferSizeCallback(glfwWindow, resizeWindow);
        GLFWVidMode vidmode = glfwGetVideoMode(glfwGetPrimaryMonitor());
        //glfwSetWindowPos(glfwWindow, 0, 0);
        glfwMakeContextCurrent(glfwWindow);
        int VSYNC_INTERVAL = 1;
        glfwSwapInterval(VSYNC_INTERVAL);
        glfwShowWindow(glfwWindow);
    } // private void initGLFWindow()

    public void enableResizeWindowCallback() {
        glfwSetFramebufferSizeCallback(glfwWindow, resizeWindow);
    } // public void enableResizeWindowCallback(...)

    public void updateContextToThis(){
        if (glfwWindow > 0) {
            glfwMakeContextCurrent(glfwWindow);
        }
    }
    public void destroyGlfwWindow(){
        if (glfwWindow > 0) {
            glfwDestroyWindow(glfwWindow);
        }
        glfwWindow = -1;
    }
    public boolean isGlfwWindowClosed(){
        if (glfwWindow > 0){
            return glfwWindowShouldClose(glfwWindow);
        }
        return false;
    }
    public void swapBuffers(){
        if (glfwWindow > 0) {
            glfwSwapBuffers(glfwWindow);
        }
    }
    public int[] getWindowSize(){
        int[] size = {0,0};
        if (glfwWindow > 0){
            size[0] = win_width;
            size[1] = win_height;
        }
        return size.clone();
    }
    public static SIWindowManager get(){
        if (glfwWindow < 0){
            int width = 900;
            int height = 600;
            setWinWidth(width, height);
            my_window = new SIWindowManager();
        }
        return my_window;
    }
    public static SIWindowManager get(final int width, final int height){
        setWinWidth(width, height);
        if (glfwWindow < 0){
            my_window = new SIWindowManager();
        } else if (win_width != width || win_height != height) {
            //resize window
            glfwSetWindowSize(glfwWindow, width, height);
        }
        return my_window;
    }
    public static SIWindowManager get(final int width, final int height, final int orgX, final int orgY) {
        my_window = get(width, height);
        setWindowPosition(orgX, orgY);
        return my_window;
    }  //  public SlWindowManager get(...)
    protected static void setWinWidth(int width, int height){
        win_width = width;
        win_height = height;
    }

    public static void setWindowPosition(int orgX, int orgY) {
        if (glfwWindow > 0) {
            glfwSetWindowPos(glfwWindow, orgX, orgY);
        }  //  if (glfwWindow > 0)
    }  //  public void setWindowPosition(...)

}
