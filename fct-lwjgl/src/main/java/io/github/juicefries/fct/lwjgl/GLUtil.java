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

//
// Created by juicefries
// The project name is fct
// Data 2026/09/06 08:49
//

package io.github.juicefries.fct.lwjgl;

import io.github.juicefries.fct.sign.ApiSign;
import io.github.juicefries.fct.util.Array;
import org.joml.Vector2i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL33;

@ApiSign.InternalApi
public class GLUtil {

    public static void viewport(int width,int height) {
        GL33.glViewport(0,0,width,height);
    }

    public static void viewport(Vector2i size) {
        if (size == null) {
            throw new NullPointerException("size is null!");
        }
        viewport(size.x,size.y);
    }

    public static void setClearColor(float[] color) {
        if (color == null) {
            throw new NullPointerException("color is null!");
        }
        Array.requireArrayLengthEqualTo(color,4);
        float red = Math.clamp(color[0],0.0f,1.0f);
        float green = Math.clamp(color[1],0.0f,1.0f);
        float blue = Math.clamp(color[2],0.0f,1.0f);
        float alpha = Math.clamp(color[3],0.0f,1.0f);
        GL11.glClearColor(red,green,blue,alpha);
    }

    public static void clear(int mask,float[] color) {
        setClearColor(color);
        GL11.glClear(mask);
    }

    public static void clear(int mask) {
        GL11.glClear(mask);
    }

}
