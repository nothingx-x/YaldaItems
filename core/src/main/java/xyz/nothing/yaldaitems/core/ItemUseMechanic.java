package xyz.nothing.yaldaitems.core;


public interface ItemUseMechanic<P, I> extends Mechanic {
    void onUse(Ctx<P, I> ctx);

    @Override
    default String getId() {
        return "item_use";
    }
}
