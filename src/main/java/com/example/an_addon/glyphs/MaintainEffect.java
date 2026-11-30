package com.example.an_addon.glyphs;

import com.hollingsworth.arsnouveau.api.spell.*;
import com.hollingsworth.arsnouveau.common.spell.augment.AugmentAmplify;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMaintenanceMachine;

import javax.annotation.Nonnull;

import java.util.Set;

import static com.example.an_addon.ExampleANAddon.prefix;

public class MaintainEffect extends AbstractEffect {

    public static MaintainEffect INSTANCE = new MaintainEffect(prefix("glyph_test"), "Maintain");

    public MaintainEffect(ResourceLocation tag, String description) {
        super(tag, description);
    }

    @Override
    public int getDefaultManaCost() {
        return 100;
    }

    @Override
    public void onResolveBlock(BlockHitResult rayTraceResult, Level world, @NotNull LivingEntity shooter, SpellStats spellStats, SpellContext spellContext, SpellResolver resolver) {
        if (rayTraceResult.getType() != HitResult.Type.BLOCK) {
            return;
        }
        /*if (world.getBlockEntity(rayTraceResult.getBlockPos()) instanceof IMaintenanceMachine maintenanceMachine){
            maintenanceMachine.setMaintenaceProblems(IMaintenanceMachine.NO_PROBLEMS);
        }*/

    }


    @Nonnull
    @Override
    public Set<AbstractAugment> getCompatibleAugments() {
        return augmentSetOf(AugmentAmplify.INSTANCE);
    }
}
