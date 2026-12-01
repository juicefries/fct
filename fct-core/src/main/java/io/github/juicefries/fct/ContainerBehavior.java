//
// Created by juicefries
// The project name is fct
// Data 2026/11/18 18:07
//

package io.github.juicefries.fct;

public class ContainerBehavior extends UIBehavior {


    public ContainerBehavior() {

    }

    Container container;

    public void bind(Container container) {
        if (container == null) {
            throw new NullPointerException("container is null!");
        }
        this.container = container;
    }

    public void free() {
        if (container != null) {
            container = null;
        }
    }

    public void paintBackground(Graphics g) {
        if (container.isOpaque()) {
            g.setColor(container.getBackground());
            g.fillRect(0, 0, container.getWidth(), container.getHeight());
        }
    }

    public void paintComponents(Graphics g) {
        if (g == null) return;

        for (Component comp : container.getComponents()) {
            if (comp == null) continue;
            if (!comp.isVisible()) continue;
            g.save();
            //noinspection deprecation
            var location = comp.getAbsoluteLocation();
            int cx = (int) Math.floor(location.x);
            int cy = (int) Math.floor(location.y);
            int cw = (int) Math.ceil(location.x + comp.getWidth()) - cx;
            int ch = (int) Math.ceil(location.y + comp.getHeight()) - cy;
            g.clip(cx, cy, cw, ch);

            g.translate(comp.getX(), comp.getY());
            comp.paint(g);
            g.unclip();
            g.restore();
            g.update();
        }
    }

    public void paintForeground(Graphics g) {

    }

    public Component getComponentAt(float x, float y) {
        if (!container.contains(x, y)) {
            return null;
        }

        Component[] arr = container.getComponents();
        for (int i = arr.length - 1; i >= 0; i--) {   // 从后往前 = 最上层优先
            Component comp = arr[i];
            if (comp == null || !comp.isVisible()) continue;

            float lx = x - comp.getX();
            float ly = y - comp.getY();

            if (comp instanceof Container container) {
                Component deeper = container.getComponentAt(lx, ly);
                if (deeper != null) return deeper;
            } else {
                if (comp.contains(lx, ly)) return comp;
            }
        }
        return container;
    }

}
