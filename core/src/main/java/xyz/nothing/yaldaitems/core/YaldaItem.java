package xyz.nothing.yaldaitems.core;


import xyz.nothing.yaldaitems.core.mechanic.Mechanic;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public interface YaldaItem<T> {
    String getInternalName();
    String getDisplayName();
    void setDisplayName(String displayName);
    default int getMaxStackSize() { return 64; };
    void setMaxStackSize(int maxStackSize);
    List<Mechanic> getMechanics();
    void addMechanic(Mechanic mechanic);
    void setDelegateConstructor(Function<YaldaItem<T>, T> delegate);
    T createItem();
    void setup();
}
