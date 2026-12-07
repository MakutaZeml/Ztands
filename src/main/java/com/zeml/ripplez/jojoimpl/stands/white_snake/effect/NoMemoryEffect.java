package com.zeml.ripplez.jojoimpl.stands.white_snake.effect;

import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import com.zeml.ripplez.RipplezAddon;
import com.zeml.ripplez.init.AddonDataAttachmentTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.NotNull;

public class NoMemoryEffect extends StandEffectInstance {
    public NoMemoryEffect(@NotNull EntityCustomEffectType<?> effectType) {
        super(effectType);
    }

    @Override
    protected void start() {
        if (getTarget() instanceof LivingEntity living) {
            if (!level.isClientSide) {
                living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, MobEffectInstance.INFINITE_DURATION, 2, false, false, false));
                living.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, MobEffectInstance.INFINITE_DURATION, 1, false, false, false));
                living.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 4, false, false, false));
                living.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 2, false, false, false));
            }
        }
    }

    @Override
    protected void tick() {
        if (getTarget() instanceof LivingEntity living) {
            if (living instanceof Mob psycho) {
                psycho.removeFreeWill();
                psycho.setTarget(null);
            }
        }
    }

    @Override
    protected void stop() {

    }
}