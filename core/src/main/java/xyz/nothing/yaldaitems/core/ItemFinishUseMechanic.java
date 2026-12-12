package xyz.nothing.yaldaitems.core;


public interface ItemFinishUseMechanic<P, I> extends Mechanic {
    void onFinishUse(Ctx<P, I> ctx);

    @Override
    default String getId() {
        return "item_finish_use";
    };
}
