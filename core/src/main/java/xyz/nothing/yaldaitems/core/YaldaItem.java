package xyz.nothing.yaldaitems.core;


import xyz.nothing.yaldaitems.core.mechanic.Mechanic;

import java.util.List;

public interface YaldaItem<T> {
    String getInternalName();
    String getDisplayName();
    void setDisplayName(String displayName);
    default int getMaxStackSize() { return 64; };
    void setMaxStackSize(int maxStackSize);
    List<Mechanic> getMechanics();
    void addMechanic(Mechanic mechanic);
    T createItem();
    void setup();
}
