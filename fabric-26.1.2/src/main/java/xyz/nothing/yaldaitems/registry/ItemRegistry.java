package xyz.nothing.yaldaitems.registry;


import xyz.nothing.yaldaitems.core.YaldaItem;
import xyz.nothing.yaldaitems.item.YaldaItemFabric;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ItemRegistry {
    private final Map<String, YaldaItemFabric> items = new ConcurrentHashMap<>();

    public YaldaItemFabric getItem(String name) {
        return items.get(name);
    }

    public void register(YaldaItemFabric item) {
        items.put(item.getInternalName(), item);
    }

    public Set<YaldaItemFabric> all() {
        return new HashSet<>(items.values());
    }
}
