package io.github.juicefries.fct.util;

@FunctionalInterface
public interface ActionListener extends Listener {

    void action(EventObject e);

}
