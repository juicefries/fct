package io.github.juicefries.fct.lwjgl.callback.listener;

import io.github.juicefries.fct.lwjgl.callback.event.CharEvent;

/**
 * 字符输入监听器
 *
 * <p>
 *     用于处理字符输入事件
 * </p>
 *
 * @since 1.0.6
 * @author juicefries
 */
@FunctionalInterface
public interface CharListener extends CallbackListener {

    /**
     * 输入事件
     *
     * <p>
     *     重写此方法以处理字符输入。
     * </p>
     *
     * @param e 事件
     * @since 1.0.6
     */
    void input(CharEvent e);

    @Override
    default Class<? extends CallbackListener> getMountType() {
        return CharListener.class;
    }

}
