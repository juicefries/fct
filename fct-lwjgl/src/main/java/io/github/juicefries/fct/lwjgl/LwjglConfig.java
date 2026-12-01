//
// Created by juicefries
// The project name is fct
// Data 2026/11/13 18:37
//

package io.github.juicefries.fct.lwjgl;

import io.github.juicefries.fct.sign.CopyFailedException;
import io.github.juicefries.fct.sign.Copyable;
import io.github.juicefries.fct.util.Settings;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.system.MemoryUtil;

/**
 * <h2>GLFW Window Configuration</h2>
 * <p>
 *     Provides the parameters and behavior configurations required when creating a window for {@link LwjglContainer}.
 * </p>
 * @since 1.0.6
 * @see #LwjglConfig(boolean)
 * @see #LwjglConfig()
 * @see LwjglContainer
 * @see LwjglContainer#create(LwjglConfig)
 */
public final class LwjglConfig implements Copyable {

    /**
     * The width of the window.
     * @since 1.0.6
     * @see #setSize(int, int)
     * @see #getWidth()
     */
    public final static String WIDTH = "Width";

    /**
     * The height of the window.
     * @since 1.0.6
     * @see #setSize(int, int)
     * @see #getHeight()
     */
    public final static String HEIGHT = "Height";
    public final static String TITLE = "Title";
    public final static String MONITOR = "Monitor";
    public final static String SHARE = "Share";
    public final static String CENTER = "Center";
    public final static String AUTOMATIC_BIND_CALLBACK_CONTAINER = "AutomaticBindCallbackContainer";

    /**
     * The default parameter behavior of this configuration class is constant.
     * @since 1.0.6
     * @see #LwjglConfig(boolean)
     * @see #LwjglConfig()
     */
    private final static Settings defaults = new Settings();

    static {
        defaults.put(WIDTH,800);
        defaults.put(HEIGHT,600);
        defaults.put(TITLE,"");
        defaults.put(MONITOR, MemoryUtil.NULL);
        defaults.put(SHARE,MemoryUtil.NULL);
        defaults.put(CENTER,false);
        defaults.put(AUTOMATIC_BIND_CALLBACK_CONTAINER,false);
        put(WindowHint.VISIBLE.set(false));
    }

    Settings settings = new Settings();

    /**
     * Construct GLFW window configuration.
     * <p>
     *     Configure the parameters and behavior when creating the window for {@link LwjglContainer}.
     * </p>
     * @param loadDefs Loading default configuration.
     * @since 1.0.6
     * @see #defaults
     */
    public LwjglConfig(boolean loadDefs) {
        // 检查是否加载默认配置
        if (loadDefs) {
            // 写入默认配置
            settings.putAll(defaults);
        }
    }

    /**
     * Construct GLFW window configuration.
     * <p>
     *     Configure the parameters and behavior when creating the window for {@link LwjglContainer}.
     *     <br>
     *     This constructor does not load default parameters and behaviors.
     * </p>
     * @since 1.0.6
     * @see #LwjglConfig(boolean)
     */
    public LwjglConfig() {
        this(false);
    }

    /**
     * Reset
     * <p>
     *     Clear all configurations and override all default parameters using {@link #defaults}.
     * </p>
     * @since 1.0.6
     * @see #defaults
     */
    public void reset() {
        // 清除
        settings.clear();
        // 覆写
        settings.putAll(defaults);
    }

    public void setAutomaticBindCallbackContainer(boolean automaticBind) {
        settings.put(AUTOMATIC_BIND_CALLBACK_CONTAINER,automaticBind);
    }

    public boolean isAutomaticBindCallbackContainer() {
        return settings.getBoolean(AUTOMATIC_BIND_CALLBACK_CONTAINER,false);
    }

    /**
     * Set the size of the window.
     * <p>
     *     Used to set the size of the window in the configuration.
     * </p>
     * @param width The window of the width
     * @param height The window of height
     * @since 1.0.6
     * @see #WIDTH
     * @see #HEIGHT
     */
    public void setSize(int width,int height) {
        settings.put(WIDTH,width);
        settings.put(HEIGHT,height);
    }

    /**
     * Set window to center
     * <p>
     *     Configure whether the window is centered.
     *     <br>
     *     Its behavior is to modify the window prompt
     *     {@link WindowHint#POSITION_X} and
     *     {@link WindowHint#POSITION_Y}
     *     to achieve the effect.
     *     <br>
     *     The effect is to append the window prompt, which will override the configured window prompt.
     * </p>
     * @param center Whether to center the window.
     * @since 1.0.6
     * @see #CENTER
     */
    public void setCenter(boolean center) {
        settings.put(CENTER,center);
    }

    /**
     * Get width.
     * <p>
     *     Get the width configured for the window.
     * </p>
     * @return Return the width configured for the window.
     * @since 1.0.6
     * @see #WIDTH
     */
    public int getWidth() {
        return settings.getInteger(WIDTH,800);
    }

    /**
     * Get Height.
     * <p>
     *     Get the height configured for the window.
     * </p>
     * @return Return the height configured for the window.
     * @since 1.0.6
     * @see #HEIGHT
     */
    public int getHeight() {
        return settings.getInteger(HEIGHT,600);
    }

    /**
     * Set the title of the window.
     * @param title the title of the window.
     * @since 1.0.6
     * @see #TITLE
     */
    public void setTitle(@NotNull String title) {
        settings.put(TITLE,title);
    }

    public @NotNull String getTitle() {
        return settings.getString(TITLE,"");
    }

    public void setMonitor(long monitor) {
        settings.put("Monitor",monitor);
    }

    public long getMonitor() {
        return settings.getLong("Monitor",MemoryUtil.NULL);
    }

    public void setShare(long share) {
        settings.put("Share",share);
    }

    public long getShare() {
        return settings.getLong("Share",MemoryUtil.NULL);
    }

    public boolean isCenter() {
        return settings.getBoolean("Center",false);
    }

    public void setVisible(boolean visible) {
        setHint(WindowHint.VISIBLE.set(visible));
    }

    public boolean isVisible() {
        return hintFlag(WindowHint.VISIBLE);
    }

    public void setResizable(boolean resizable) {
        setHint(WindowHint.RESIZABLE.set(resizable));
    }

    public boolean isResizable() {
        return hintFlag(WindowHint.RESIZABLE);
    }

    public void setDecorated(boolean decorated) {
        setHint(WindowHint.DECORATED.set(decorated));
    }

    public boolean isDecorated() {
        return hintFlag(WindowHint.DECORATED);
    }

    public void setMaximized(boolean maximized) {
        setHint(WindowHint.MAXIMIZED.set(maximized));
    }

    public boolean isMaximized() {
        return hintFlag(WindowHint.MAXIMIZED);
    }

    public void setFloating(boolean floating) {
        setHint(WindowHint.FLOATING.set(floating));
    }

    public boolean isFloating() {
        return hintFlag(WindowHint.FLOATING);
    }

    public void setFocused(boolean focused) {
        setHint(WindowHint.FOCUSED.set(focused));
    }

    public boolean isFocused() {
        return hintFlag(WindowHint.FOCUSED);
    }

    public void setHint(WindowHint hint) {
        putHint(settings,hint);
    }

    public void setHint(String hint,int value) {
        putHint(settings,WindowHint.create(hint,value));
    }

    public void setHint(String hint,boolean value) {
        putHint(settings,WindowHint.create(hint,value));
    }

    public @NotNull Settings getSettings() {
        var settings = new Settings();
        settings.putAll(this.settings);
        return settings;
    }

    public @NotNull WindowHint getHint(String key) {
        return getHint(settings,key);
    }

    public WindowHint[] toHints() {
        return hints(settings);
    }

    @Override
    public @NotNull LwjglConfig copy() {
        var config = new LwjglConfig();
        config.settings.clear();
        config.settings.putAll(settings);
        return config;
    }

    private static void put(WindowHint hint) {
        putHint(defaults,hint);
    }

    private static void putHint(@NotNull Settings settings, @NotNull WindowHint hint) {
        var name = "Hint-%s".formatted(hint.toName());
        var value = hint.value();
        settings.put(name,value);
    }

    /** 读某个窗口提示的布尔值；配置里没写过就用常量默认值。 */
    private boolean hintFlag(@NotNull WindowHint fallback) {
        var key = "Hint-%s".formatted(fallback.toName());
        var value = settings.containsKey(key) ? settings.getInteger(key,fallback.value()) : fallback.value();
        return WindowHint.convert(value);
    }

    private static @NotNull WindowHint getHint(@NotNull Settings settings, String hint) {
        var key = "Hint-%s".formatted(hint);
        if (!settings.containsKey(key)) {
            throw new IllegalArgumentException("Nonexistent hint!");
        }
        var val = settings.getInteger(key,0);
        return WindowHint.create(hint,val);
    }

    private static WindowHint[] hints(@NotNull Settings settings) {
        if (settings.isEmpty()) {
            return new WindowHint[0];
        }

        final String prefix = "Hint-";
        java.util.List<WindowHint> hints = new java.util.ArrayList<>();
        for (String key : settings.keySet()) {
            if (key == null || !key.startsWith(prefix)) {
                continue;
            }
            String hint = key.substring(prefix.length());
            if (hint.isEmpty()) {
                continue;
            }
            hints.add(WindowHint.create(hint, settings.getInteger(key, 0)));
        }
        return hints.toArray(WindowHint[]::new);
    }

}
