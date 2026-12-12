package xyz.nothing.yaldaitems.item.builtin.anar;


import xyz.nothing.yaldaitems.core.Builder;
import xyz.nothing.yaldaitems.item.YaldaItemFabric;
import xyz.nothing.yaldaitems.item.YaldaItemFabricImpl;

public class Anar implements Builder<YaldaItemFabric> {
    @Override
    public YaldaItemFabric build() {
        YaldaItemFabric item = new YaldaItemFabricImpl("anar");
        item.setDisplayName("§cAnar");
        item.addMechanic(new AnarUseMechanic());
        return item;
    }
}
