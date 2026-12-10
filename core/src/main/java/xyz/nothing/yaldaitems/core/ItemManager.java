package xyz.nothing.yaldaitems.core;


public interface ItemManager<I,S> {
    YaldaItem<S> findYaldaItem(I itemStack);
}
