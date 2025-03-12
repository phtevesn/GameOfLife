package pkgSIRenderEngine;
import pkgSIUtils.SIWindowManager;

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

public class SIRenderer {
    private SIWindowManager myVM;
    private Matrix4f viewProjMatrix;
    private FloatBuffer myFloatBuffer;
    private int OFFSET;
    private int PADDING;
    private int SIZE;
    private int NUM_ROWS;
    private int NUM_COLS;
    private static final int OGL_MATRIX_SIZE = 16;
    private int vpMatLocation;
    private int renderColorLocation;
    private int[] winWidthHeight


    private int shader_program;


    public SIRenderer(final SIWindowManager myWM) {
        Matrix4f viewProjMatrix = new Matrix4f();
        FloatBuffer myFloatBuffer = BufferUtils.createFloatBuffer(OGL_MATRIX_SIZE);
        this.myVM = myWM;
        vpMatLocation = 0;
        renderColorLocation = 0;
        winWidthHeight = myVM.getWindowSize();
    }

    public void render(final int offset, final int padding,
                       final int size, final int rows, final int cols) {
        OFFSET = offset;
        PADDING = padding;
        SIZE = size;
        NUM_ROWS = rows;
        NUM_COLS = cols;
    }

    private void renderLoop(){
        glfwPollEvents();
        initOpenGL();
        renderObjects();
        /* Process window messages in the main thread */
        while (!myVM.isGlfwWindowClosed()) {
            glfwWaitEvents();
        }
    }
    //just figure out how to set the width and height
    private void initOpenGL() {
        GL.createCapabilities();
        glEnable(GL_DEPTH_TEST);
        glEnable(GL_CULL_FACE);
        glViewport(0, 0, winWidthHeight[0], winWidthHeight[1]);
        glClearColor(0.0f, 0.0f, 1.0f, 1.0f);
        this.shader_program = glCreateProgram();
        int vs = glCreateShader(GL_VERTEX_SHADER);
        glShaderSource(vs,
                "uniform mat4 viewProjMatrix;" +
                        "void main(void) {" +
                        " gl_Position = viewProjMatrix * gl_Vertex;" +
                        "}");
        glCompileShader(vs);
        glAttachShader(shader_program, vs);
        int fs = glCreateShader(GL_FRAGMENT_SHADER);
        glShaderSource(fs,
                "uniform vec3 color;" +
                        "void main(void) {" +
                        " gl_FragColor = vec4(0.6f, 0.7f, 0.1f, 1.0f);" +
                        "}");
        glCompileShader(fs);
        glAttachShader(shader_program, fs);
        glLinkProgram(shader_program);
        glUseProgram(shader_program);
        vpMatLocation = glGetUniformLocation(shader_program, "viewProjMatrix");
    }
    private void renderObjects(){

    }
}

