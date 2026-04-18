package net.cometti.learningmod.item;

import net.cometti.learningmod.LearningMod;
import net.cometti.learningmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LearningMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> BETAS_TAB = CREATIVE_MODE_TABS.register("beta_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ANT.get()))
                    .title(Component.translatable("creativetab.beta_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.ANT.get());
                        pOutput.accept(ModItems.VIC.get());

                        pOutput.accept(ModBlocks.ANT_BLOCK.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
