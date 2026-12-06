package com.jogajdosik.maintainaddon.glyphs;

import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.hollingsworth.arsnouveau.api.spell.*;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ChatType;
import net.minecraft.network.chat.OutgoingChatMessage;
import net.minecraft.network.chat.PlayerChatMessage;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMaintenanceMachine;

import javax.annotation.Nonnull;

import java.util.Set;

import static com.jogajdosik.maintainaddon.GregicArsAddon.prefix;

public class MaintainEffect extends AbstractEffect {

    public static MaintainEffect INSTANCE = new MaintainEffect(prefix("glyph_fix"), "Maintenace");

    public MaintainEffect(ResourceLocation tag, String description) {
        super(tag, description);
    }

    @Override
    public int getDefaultManaCost() {
        return 100;
    }

    void msg(String message){
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        PlayerChatMessage msg = PlayerChatMessage.unsigned(player.getUUID(), message);
        player.createCommandSourceStack().sendChatMessage(new OutgoingChatMessage.Player(msg), false, ChatType.bind(ChatType.CHAT, player));
    }

    @Override
    public void onResolveBlock(BlockHitResult rayTraceResult, Level world, @NotNull LivingEntity shooter, SpellStats spellStats, SpellContext spellContext, SpellResolver resolver) {
        if (rayTraceResult.getType() != HitResult.Type.BLOCK) return;
        var maint = GTCapabilityHelper.getMaintenanceMachine(world, rayTraceResult.getBlockPos(), null);
        if (maint == null) return;
        maint.setMaintenanceProblems(IMaintenanceMachine.NO_PROBLEMS);
    }


    @Nonnull
    @Override
    public Set<AbstractAugment> getCompatibleAugments() {
        return augmentSetOf();
    }
}
