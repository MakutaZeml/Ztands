package com.zeml.ripplez.jojoimpl.stands.white_snake.effect;

import com.github.standobyte.jojo.client.ClientGlobals;
import com.github.standobyte.jojo.client.sound.ClientsideSoundsHelper;
import com.github.standobyte.jojo.client.sound.sounds.EntityLingeringSoundInstance;
import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import com.zeml.ripplez.init.AddonSoundEvents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class DiscOutEffect extends StandEffectInstance {

    public DiscOutEffect(@NotNull EntityCustomEffectType<?> effectType) {
        super(effectType);
        needsTarget = true;
    }

    @Override
    protected void start() {
        if (level.isClientSide && ClientGlobals.canHearStands && userPower != null) {
            if (getTarget() instanceof LivingEntity living) {
                EntityLingeringSoundInstance soundInstance = new EntityLingeringSoundInstance(ClientsideSoundsHelper.withStandSkin(AddonSoundEvents.CD_OUT.get(), userPower), living.getSoundSource(), 1, 1, living, level);
                ClientsideSoundsHelper.playNonVanillaClassSound(soundInstance);
            }
        }

    }

    @Override
    protected void tick() {
        if (getTarget() instanceof LivingEntity) {
            if (tickCount >= 1200) {
                this.remove();
            }
        } else {
            this.remove();
        }
    }

    @Override
    protected void stop() {

    }


    @Override
    protected void writeAdditionalSaveData(CompoundTag nbt) {
        super.writeAdditionalSaveData(nbt);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
    }


    @Override
    public void writeAdditionalPacketData(FriendlyByteBuf buf, boolean sendingToUser) {
        super.writeAdditionalPacketData(buf, sendingToUser);
    }

    @Override
    public void readAdditionalPacketData(FriendlyByteBuf buf, boolean clientIsUser) {
        super.readAdditionalPacketData(buf, clientIsUser);
    }
}