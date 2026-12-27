package io.github.kaosreven.extra_hammers.events;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.ItemStack;
import paulevs.bhcreative.api.CreativeTab;
import paulevs.bhcreative.api.SimpleTab;
import paulevs.bhcreative.registry.TabRegistryEvent;

import static io.github.kaosreven.extra_hammers.ExtraHammers.NAMESPACE;

public class CreativeListener {
    public static CreativeTab Hammers;

    @EventListener
    public void onTabInit(TabRegistryEvent event){
        Hammers = new SimpleTab(NAMESPACE.id("hammers"), ItemListener.IronHammer);
        event.register(Hammers);
        Hammers.addItem(new ItemStack(ItemListener.WoodHammer, 1));
        Hammers.addItem(new ItemStack(ItemListener.StoneHammer, 1));
        Hammers.addItem(new ItemStack(ItemListener.IronHammer, 1));
        Hammers.addItem(new ItemStack(ItemListener.GoldHammer, 1));
        Hammers.addItem(new ItemStack(ItemListener.DiamondHammer, 1));
    }
}