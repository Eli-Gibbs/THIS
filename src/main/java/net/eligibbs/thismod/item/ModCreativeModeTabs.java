package net.eligibbs.thismod.item;

import net.eligibbs.thismod.ThisMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ThisMod.MOD_ID);

    public static final Supplier<CreativeModeTab> THIS_ITEMS_TAB =
            CREATIVE_MODE_TABS.register("this_items_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.thismod.this_items_tab"))
                    .icon(() -> new ItemStack(Items.FEATHER))
                    .displayItems((pParameters, pOutput) -> {
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
