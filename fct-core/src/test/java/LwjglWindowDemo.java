import io.github.juicefries.fct.*;
import io.github.juicefries.fct.event.LwjglEventTrigger;
import io.github.juicefries.fct.lwjgl.*;
import io.github.juicefries.fct.lwjgl.callback.Event;
import io.github.juicefries.fct.lwjgl.callback.event.RefreshEvent;
import io.github.juicefries.fct.lwjgl.callback.listener.RefreshListener;
import org.joml.Matrix4f;
import org.joml.Vector2i;
import org.lwjgl.glfw.GLFW;

RootContainer root;
int number = 0;

void main() {
    Toolkit.initialize();
    if (!Sys.isInitialize()) {
        return;
    }

    LwjglConfig config = new LwjglConfig(true);
    config.setSize(800,600);
    config.setCenter(true);
    config.setTitle("LWJGL window demo");
    config.setHint(WindowHint.TRANSPARENT_FRAMEBUFFER.set(true));
    config.setHint(WindowHint.SAMPLES.set(8));
    long window = LwjglContainer.create(config);
    Event.bind(window);

    DrawingState state = new GLDrawingState();
    state.bind(window);

    root = new RootContainer();
    root.setSize(800,600);

    int[] x = new int[1];
    int[] y = new int[1];
    GLFW.glfwGetWindowPos(window,x,y);
    root.setLocation(x[0],y[0]);

    AppContext context = new AppContext();
    context.bind(root);
    AppContext.bind(context);

    LwjglEventTrigger trigger = new LwjglEventTrigger();
    trigger.bind(root);
    trigger.bind(window);
    trigger.initialize();

    GLFW.glfwSwapInterval(GLFW.GLFW_TRUE);
    RefreshListener refresh = this::refresh;
    refresh.mount(window);

    root.setLayout(null);
    Button button = new Button("button");
    button.setLocation(50,50);
    button.setSize(240,120);
    button.setCursorName(UIManager.HAND_CURSOR);
    button.addActionListener(e -> {
        number++;
        IO.println("按钮被点击了%s次！".formatted(number));
    });
    root.add(button);

    GLFW.glfwShowWindow(window);
    while (!GLFW.glfwWindowShouldClose(window)) {
        Event.run(window);
        update();
        draw();
    }
    GLFW.glfwHideWindow(window);
    trigger.dispose();
    context.cleanup();
    AppContext.remove();
    refresh.remove(window);
    Event.free(window);
    LwjglContainer.free(window);
    Sys.terminate();
}

void draw() {
    long window = GLFW.glfwGetCurrentContext();
    Vector2i size = GLFWUtil.getFrameBufferSize(window);
    DrawingState state = Toolkit.getDrawingState();
    Graphics g2d = GLGraphics2D.build(state);
    g2d.setAttribute(Attribute.create());


    Matrix4f matrix4f = new Matrix4f().ortho(0, size.x, size.y, 0, -1, 1);

    g2d.setMatrix4f(matrix4f);
    g2d.update();
    g2d.setColor(Color.NONE);
    g2d.clear();
    root.paint(g2d);
    GLFW.glfwSwapBuffers(window);
}

void refresh(RefreshEvent event) {
    update();
    draw();
}

void update() {
    long window = GLFW.glfwGetCurrentContext();
    Vector2i size = GLFWUtil.getFrameBufferSize(window);
    GLUtil.viewport(size);
    root.setSize(Size.toSize(size));
    int[] x = new int[1];
    int[] y = new int[1];
    GLFW.glfwGetWindowPos(window,x,y);
    root.setLocation(x[0],y[0]);
    root.layout();
}
