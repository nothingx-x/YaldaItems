package xyz.nothing.yaldaitems.registry;


import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.item.YaldaItemFabric;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ItemRegistry {
    private final Map<String, YaldaItemFabric> items = new ConcurrentHashMap<>();

    public YaldaItemFabric getItem(String name) {
        return items.get(name);
    }
}
