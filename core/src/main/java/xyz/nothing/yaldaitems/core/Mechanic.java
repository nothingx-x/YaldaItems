package xyz.nothing.yaldaitems.core;


public interface Mechanic {
    String getId();

    Priority getPriority();

    record Ctx<P, I>(P player, I item) {

    }
}
