package net.potato_modding.potato_ror.item;

import it.hurts.sskirillss.relics.items.relics.base.RelicItem;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

import static net.potato_modding.potato_ror.PotatoRoR.MOD_ID;

public abstract class Abstract_PotatoRoR extends RelicItem {
    public Abstract_PotatoRoR(Item.Properties properties) {
        super(properties);
    }

    public Abstract_PotatoRoR() {
        super((new Item.Properties()).rarity(Rarity.RARE).stacksTo(1));
    }

    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        entity.setGlowingTag(true);
        return super.onEntityItemUpdate(stack, entity);
    }

    @Override
    public String getConfigRoute() {
        return MOD_ID;
    }
}