/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2026 juicefries
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 *
 */

import io.github.juicefries.fct.lwjgl.GLUtil;
import io.github.juicefries.fct.lwjgl.LwjglConfig;
import io.github.juicefries.fct.lwjgl.LwjglContainer;
import io.github.juicefries.fct.lwjgl.WindowHint;
import io.github.juicefries.fct.lwjgl.callback.Event;
import io.github.juicefries.fct.lwjgl.callback.event.CloseEvent;
import io.github.juicefries.fct.lwjgl.callback.listener.*;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL11;

void main() {
    if (!GLFW.glfwInit()) {
        throw new IllegalStateException("GLFW initialization failed!");
    }
    LwjglConfig lwjglConfig = new LwjglConfig(true);
    lwjglConfig.setTitle("window");
    lwjglConfig.setCenter(true);
    lwjglConfig.setHint(WindowHint.SAMPLES.set(8));
    lwjglConfig.setHint(WindowHint.CONTEXT_VERSION_MAJOR.set(3));
    lwjglConfig.setHint(WindowHint.CONTEXT_VERSION_MINOR.set(3));
    lwjglConfig.setHint(WindowHint.OPENGL_PROFILE.set(GLFW.GLFW_OPENGL_CORE_PROFILE));
    lwjglConfig.setHint(WindowHint.OPENGL_FORWARD_COMPAT.set(true));
    lwjglConfig.setAutomaticBindCallbackContainer(false); // 默认值就是false，这里只是展示
    long window = LwjglContainer.create(lwjglConfig);
    Event.bind(window); // AutomaticBindCallbackContainer的值为true时不许要写，后续的Event.free()也不需要
    boolean[] close = {false};

    CloseAdapter.mount(_ -> close[0] = true);
    KeyAdapter.press(e -> {
        if (e.key() == GLFW.GLFW_KEY_ESCAPE) {
//            CloseEvent closeEvent = CloseEvent.close(e.window());
//            closeEvent.push();       // 按当前上下文推送
//            closeEvent.push(window); // 发给指定的窗口
//            Event.push(window,e);    // 通过API发送给指定窗口
//            Event.push(e);           // 推送到当前上下文的窗口
//            CloseEvent.send(window); // CloseEvent额外有发送方法
            CloseEvent.send(); // 无参数，直接在当前上下文发送
        }
    });
    FrameBufferSizeAdapter.mount(e -> {
        int width = e.width();
        int height = e.height();
        GLUtil.viewport(width,height);
    });

    /*
     * Refresh事件仅在窗口有变化时触发，
     * 如果不在循环中写的话，
     * 只会在窗口显示的时候触发一次，
     * 在GLFW的行为中处理事件回调并不会去每帧触发Refresh事件，
     * 在一些阻塞事件中，
     * 事件本身回调会阻塞循环所以需要用这个让事件循环被阻塞时能正常渲染，
     * 对于游戏不需要该事件，
     * 除了被动触发渲染基本不需要。
     */
    RefreshAdapter.mount(e -> loop(e.window()));

    float[] background = {1.0f,1.0f,1.0f,1.0f};
    GLUtil.setClearColor(background);
    GLFW.glfwShowWindow(window);
    while (!close[0]) {
        Event.run(window);
        loop(window);
    }
    GLFW.glfwHideWindow(window);
    Event.free(window);
    LwjglContainer.free(window);
    GLFW.glfwTerminate();
}

void loop(long window) {
    GLUtil.clear(GL11.GL_COLOR_BUFFER_BIT);
    GLFW.glfwSwapBuffers(window);
}