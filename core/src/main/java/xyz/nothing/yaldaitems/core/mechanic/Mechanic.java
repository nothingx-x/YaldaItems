package xyz.nothing.yaldaitems.core.mechanic;


import xyz.nothing.yaldaitems.core.Priority;

public interface Mechanic {
    String getId();

    Priority getPriority();

    record Ctx<P, I>(P player, I item) {

    }
}
