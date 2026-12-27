package io.github.kaosreven.extra_hammers.events;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;

import static io.github.kaosreven.extra_hammers.ExtraHammers.NAMESPACE;

public class TextureListener {
    @EventListener
    public static void registerTextures(TextureRegisterEvent event) {
        setItemTextures();
    }
    public static void setItemTextures() {
        ItemListener.WoodHammer.setTexture(NAMESPACE.id("item/wooden_hammer"));
        ItemListener.StoneHammer.setTexture(NAMESPACE.id("item/stone_hammer"));
        ItemListener.IronHammer.setTexture(NAMESPACE.id("item/iron_hammer"));
        ItemListener.GoldHammer.setTexture(NAMESPACE.id("item/golden_hammer"));
        ItemListener.DiamondHammer.setTexture(NAMESPACE.id("item/diamond_hammer"));
    }
}