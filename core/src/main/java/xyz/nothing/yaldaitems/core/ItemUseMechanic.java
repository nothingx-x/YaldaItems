package xyz.nothing.yaldaitems.core;


public interface ItemUseMechanic<P, I> extends Mechanic {
    void onUse(Ctx<P, I> ctx);
}
