package xyz.nothing.yaldaitems.core;


import java.util.List;

public interface YaldaItem<T> {
    String getInternalName();
    String getDisplayName();
    int getMaxStackSize();
    List<Mechanic> getMechanics();
    T createItemStack();
}
