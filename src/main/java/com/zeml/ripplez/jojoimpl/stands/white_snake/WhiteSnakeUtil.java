package com.zeml.ripplez.jojoimpl.stands.white_snake;

import com.github.standobyte.jojo.init.ModItemDataComponents;
import com.github.standobyte.jojo.mechanics.standdisc.StandDiscItem;
import com.github.standobyte.jojo.mechanics.standdisc.StandWrittenOnDisc;
import com.github.standobyte.jojo.powersystem.Power;
import com.github.standobyte.jojo.powersystem.PowerClass;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import com.zeml.ripplez.init.power.AddonStandEffects;
import com.zeml.ripplez.jojoimpl.stands.white_snake.effect.MusicDisckedEffect;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxPlayable;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class WhiteSnakeUtil {


    public static boolean isADisc(ItemStack stack) {
        if (!stack.isEmpty()) {
            return stack.get(ModItemDataComponents.DISC_STAND.get()) != null || stack.get(DataComponents.JUKEBOX_PLAYABLE) != null;

        }
        return false;
    }

    public static void putDisc(LivingEntity target, @Nullable StandPower userPower, ItemStack disc, @Nullable Entity attacker) {
        if (disc.getItem() instanceof StandDiscItem) {
            if (StandPower.get(target) != null) {
                StandPower standPower = StandPower.get(target);
                if (standPower != null && standPower.getStandInstance().isPresent()) {
                    ItemStack newDisc = StandDiscItem.withStand(standPower.getStandInstance().get());
                    if (!target.level().isClientSide) {
                        Vec3 pos = attacker == null ? target.position() : attacker.position();

                        ItemEntity itemEntity = new ItemEntity(target.level(), pos.x, pos.y, pos.z, newDisc);
                        itemEntity.setPickUpDelay(100);
                        if (attacker != null) {
                            itemEntity.setDeltaMovement(attacker.getDeltaMovement().scale(.75));
                        }
                        target.level().addFreshEntity(itemEntity);
                    }
                }
            }
            StandWrittenOnDisc discStand = disc.get(ModItemDataComponents.DISC_STAND.get());
            if (discStand != null && discStand.isValid()) {
                PowerClass.STAND.attachPower(target);
                StandPower stand = PowerClass.STAND.get(target);
                if (stand != null) {
                    stand.setStandInstance(Optional.of(discStand.copyStandInstance()));
                }
            }
        }
        JukeboxPlayable jukeboxplayable = disc.get(DataComponents.JUKEBOX_PLAYABLE);
        if (jukeboxplayable != null) {
            MusicDisckedEffect musicDisckedEffect = AddonStandEffects.MUSIC_DISC_EFFECT.get().create(target.level()).setStack(disc);
            if (userPower != null) {
                userPower.userStandEffects.addEffect(musicDisckedEffect.withTarget(target));
            }
        }
    }

}