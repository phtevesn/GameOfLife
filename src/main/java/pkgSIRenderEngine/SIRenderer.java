package pkgSIRenderEngine;
import pkgSIUtils.SIGoLArray;
import pkgSIUtils.SIPingPongArray;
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
    private SIWindowManager myWM;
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
    private int[] winWidthHeight;
    private int shader_program;
    private SIGeometryManager myGM;
    private SIGoLArray myGoLA;

    public SIRenderer(final SIWindowManager myWM) {
        this.myWM = myWM;
        intialize();
    } //public SIRenderer(final SIWindowManager myWM

    public SIRenderer(final SIWindowManager myWM, final SIGoLArray golArray) {
        this(myWM);
        myGoLA = golArray;
    } // public SIRenderer(final SIWindowManager myWM ...)

    private void intialize(){
        viewProjMatrix = new Matrix4f();
        myFloatBuffer = BufferUtils.createFloatBuffer(OGL_MATRIX_SIZE);
        vpMatLocation = 0;
        renderColorLocation = 0;
        winWidthHeight = myWM.getWindowSize();
    } //  private void intialize()

    public void render(){
        myWM.updateContextToThis();
        renderLoop();
        myWM.destroyGlfwWindow();
    } // render()

    public void render(final int offset, final int padding,
                      final int size, final int rows, final int cols) {
        setParameters(offset, padding, size, rows, cols);
        render();
    } //  render(final int offset, final int padding ... )

    public void setParameters(final int offset, final int padding,
                              final int size, final int rows, final int cols){
        OFFSET = offset;
        PADDING = padding;
        SIZE = size;
        NUM_ROWS = rows;
        NUM_COLS = cols;
        myGM = new SIGeometryManager(NUM_ROWS, NUM_COLS, OFFSET, SIZE, PADDING, winWidthHeight);
    } // public void setParameters(final int offset, final int padding...)

    public void setGoLArray(final SIGoLArray golArray){
        myGoLA = golArray;
    } //  public void setGoLArray(final SIGoLArray golArray)

    private void renderLoop(){
        glfwPollEvents();
        initOpenGL();
        renderObjects();
        while (!myWM.isGlfwWindowClosed()) {
            glfwWaitEvents();
        } // while (!myWM.isGlfwWindowClosed())
    } // private void renderLoop()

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
    } // private void initOpenGL()

    private void renderObjects(){
        while (!myWM.isGlfwWindowClosed()) {
            try {
                Thread.sleep(100);
            } catch(InterruptedException e) {
                e.printStackTrace();
            }
            glfwPollEvents();
            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
            int vbo = glGenBuffers();
            int ibo = glGenBuffers();
            float[] vertices;
            int[] indices;

            vertices = myGM.generateTileVertices(myGoLA);
            indices = myGM.generateTileIndices(myGoLA);


            glBindBuffer(GL_ARRAY_BUFFER, vbo);
            glBufferData(GL_ARRAY_BUFFER, (FloatBuffer) BufferUtils.
                    createFloatBuffer(vertices.length).
                    put(vertices).flip(), GL_STATIC_DRAW);
            glEnableClientState(GL_VERTEX_ARRAY);
            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, ibo);
            glBufferData(GL_ELEMENT_ARRAY_BUFFER, (IntBuffer) BufferUtils.
                    createIntBuffer(indices.length).
                    put(indices).flip(), GL_STATIC_DRAW);
            glVertexPointer(2, GL_FLOAT, 0, 0L);
            viewProjMatrix.setOrtho(0, winWidthHeight[0], 0, winWidthHeight[1], 0, 10);
            glUniformMatrix4fv(vpMatLocation, false,
                    viewProjMatrix.get(myFloatBuffer));
            glUniform3f(renderColorLocation, 1.0f, 0.498f, 0.153f);
            glPolygonMode(GL_FRONT_AND_BACK, GL_FILL);
            int VTD = 6 * NUM_ROWS * NUM_COLS; // need to process 6 Vertices To Draw 2 triangles
            glDrawElements(GL_TRIANGLES, VTD, GL_UNSIGNED_INT, 0L);
            myWM.swapBuffers();
            myGoLA.onTickUpdate();
        } // while (!myWM.isGlfwWindowClosed())
    } // private void renderObjects()
} // public class SIRenderer

