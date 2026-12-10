package xyz.nothing.yaldaitems.core;


public interface ItemManager<I> {
    YaldaItem<I> findYaldaItem(I itemStack);
}
