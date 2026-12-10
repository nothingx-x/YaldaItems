package xyz.nothing.yaldaitems.core;


import java.util.List;

public interface YaldaItem<T> {
    String getInternalName();
    String getDisplayName();
    default int getMaxStackSize() { return 64; };
    List<Mechanic> getMechanics();
    T createItemStack();
}
