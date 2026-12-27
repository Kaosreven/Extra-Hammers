package io.github.kaosreven.extra_hammers.events;

import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.item.ItemStack;
import net.modificationstation.stationapi.api.event.recipe.RecipeRegisterEvent;
import net.modificationstation.stationapi.api.recipe.CraftingRegistry;
import net.modificationstation.stationapi.api.registry.ItemRegistry;
import net.modificationstation.stationapi.api.tag.TagKey;
import net.modificationstation.stationapi.api.util.Identifier;

public class RecipeListener {
    @EventListener
    public void registerRecipes(RecipeRegisterEvent event) {
        if (event.recipeId.equals(RecipeRegisterEvent.Vanilla.CRAFTING_SHAPED.type())) {
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.WoodHammer, 1), "XXX", "XYX", " Y ", 'X', TagKey.of(ItemRegistry.KEY, Identifier.of("c:planks")), 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.StoneHammer, 1), "XXX", "XYX", " Y ", 'X', TagKey.of(ItemRegistry.KEY, Identifier.of("c:cobblestones")), 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.IronHammer, 1), "XXX", "XYX", " Y ", 'X', TagKey.of(ItemRegistry.KEY, Identifier.of("c:ingots/iron")), 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.GoldHammer, 1), "XXX", "XYX", " Y ", 'X', TagKey.of(ItemRegistry.KEY, Identifier.of("c:ingots/gold")), 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
            CraftingRegistry.addShapedRecipe(new ItemStack(ItemListener.DiamondHammer, 1), "XXX", "XYX", " Y ", 'X', TagKey.of(ItemRegistry.KEY, Identifier.of("c:gems/diamond")), 'Y', TagKey.of(ItemRegistry.KEY, Identifier.of("c:sticks/wooden")));
        }
    }
}
