package io.github.kaosreven.extra_hammers.events;

import io.github.kaosreven.extra_hammers.items.ItemGenericHammer;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.modificationstation.stationapi.api.event.registry.ItemRegistryEvent;

import static io.github.kaosreven.extra_hammers.ExtraHammers.NAMESPACE;

public class ItemListener {
    public static Item WoodHammer;
    public static Item StoneHammer;
    public static Item IronHammer;
    public static Item GoldHammer;
    public static Item DiamondHammer;

    @EventListener
    public void registerItems(ItemRegistryEvent event) {
        WoodHammer = (new ItemGenericHammer(NAMESPACE.id("wood_hammer"), ToolMaterial.WOOD));
        StoneHammer = (new ItemGenericHammer(NAMESPACE.id("stone_hammer"), ToolMaterial.STONE));
        IronHammer = (new ItemGenericHammer(NAMESPACE.id("iron_hammer"), ToolMaterial.IRON));
        GoldHammer = (new ItemGenericHammer(NAMESPACE.id("gold_hammer"), ToolMaterial.GOLD));
        DiamondHammer = (new ItemGenericHammer(NAMESPACE.id("diamond_hammer"), ToolMaterial.DIAMOND));
    }
}
