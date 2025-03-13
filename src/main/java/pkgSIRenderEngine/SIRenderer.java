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
    private final int VPT = 4;
    private final int FPV = 2;
    private final int IPV = 6;

    private int shader_program;


    public SIRenderer(final SIWindowManager myWM) {
        viewProjMatrix = new Matrix4f();
        myFloatBuffer = BufferUtils.createFloatBuffer(OGL_MATRIX_SIZE);
        this.myWM = myWM;
        vpMatLocation = 0;
        renderColorLocation = 0;
        winWidthHeight = myWM.getWindowSize();
    }

    public void render(final int offset, final int padding,
                       final int size, final int rows, final int cols) {
        OFFSET = offset;
        PADDING = padding;
        SIZE = size;
        NUM_ROWS = rows;
        NUM_COLS = cols;
        myWM.updateContextToThis();

        renderLoop();
        myWM.destroyGlfwWindow();
    }

    private void renderLoop(){
        glfwPollEvents();
        initOpenGL();
        renderObjects();
        /* Process window messages in the main thread */
        while (!myWM.isGlfwWindowClosed()) {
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
        while (!myWM.isGlfwWindowClosed()) {
            glfwPollEvents();
            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
            int vbo = glGenBuffers();
            int ibo = glGenBuffers();
            /*
            float[] vertices = {OFFSET, winWidthHeight[1] - OFFSET - SIZE,
                    OFFSET + SIZE, winWidthHeight[1] - OFFSET - SIZE,
                    OFFSET + SIZE, winWidthHeight[1] - OFFSET,
                    OFFSET, winWidthHeight[1] - OFFSET};
            int[] indices = {0, 1, 2, 0, 2, 3};

             */
            float[] vertices = generateTileVertices(NUM_ROWS, NUM_COLS);
            int[] indices = generateTileIndices(NUM_ROWS, NUM_COLS);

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

        }
    }

    private float[] generateTileVertices(final int rowTiles, final int columnTiles){
        /*
        float[] verticies = {OFFSET, winWidthHeight[1] - OFFSET - SIZE,
                            OFFSET + SIZE, winWidthHeight[1] - OFFSET - SIZE,
                            OFFSET + SIZE, winWidthHeight[1] - OFFSET,
                            OFFSET, winWidthHeight[1] - OFFSET};
        */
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
    private int[] generateTileIndices(final int rows, final int cols) {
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

