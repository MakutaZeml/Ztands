package com.zeml.ripplez.jojoimpl.stands.white_snake;

import com.github.standobyte.jojo.client.ClientGlobals;
import com.github.standobyte.jojo.init.ModSoundEvents;
import com.github.standobyte.jojo.powersystem.Power;
import com.github.standobyte.jojo.powersystem.PowerClass;
import com.github.standobyte.jojo.powersystem.ability.AbilityId;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;
import com.github.standobyte.jojo.powersystem.ability.EntityActionAbility;
import com.github.standobyte.jojo.powersystem.ability.condition.ConditionCheck;
import com.github.standobyte.jojo.powersystem.ability.controls.InputMethod;
import com.github.standobyte.jojo.powersystem.ability.input.ActionInputBuffer;
import com.github.standobyte.jojo.powersystem.entityaction.ActionPhase;
import com.github.standobyte.jojo.powersystem.entityaction.EntityActionInstance;
import com.github.standobyte.jojo.powersystem.entityaction.HeldInput;
import com.github.standobyte.jojo.powersystem.entityaction.type.EntityActionType;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.StandUtil;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import com.zeml.ripplez.jojoimpl.stands.white_snake.entity.ThrewDiscEntity;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ThrowDiscAbility extends EntityActionAbility {

    public ThrowDiscAbility(AbilityType<?> abilityType, AbilityId abilityId) {
        super(abilityType, abilityId, ThrowDisc::new);
        setDefaultPhaseLength(ActionPhase.WINDUP, 6);
        setDefaultPhaseLength(ActionPhase.PERFORM, 1);
        setDefaultPhaseLength(ActionPhase.RECOVERY, 5);
    }


    @Override
    protected LivingEntity getPerformer(LivingEntity user) {
        StandEntity stand = StandUtil.getSummonedStand(user);
        if (stand != null && WhiteSnakeUtil.isADisc(stand.getItemBySlot(EquipmentSlot.MAINHAND))) {
            return stand;
        }
        return user;
    }

    @Override
    public ConditionCheck checkSpecificConditions(Power<?> context) {
        StandPower power = PowerClass.STAND.cast(context);
        if ((power.getSummonedStandEntity() instanceof StandEntity stand && WhiteSnakeUtil.isADisc(stand.getItemBySlot(EquipmentSlot.MAINHAND))) || WhiteSnakeUtil.isADisc(context.getUser().getMainHandItem())
        ) {
            return super.checkSpecificConditions(context);
        }
        return ConditionCheck.NEGATIVE;
    }

    @Override
    public HeldInput onKeyPress(Level level, LivingEntity user, FriendlyByteBuf extraClientInput, InputMethod inputMethod, float clickHoldResolveTime, ActionInputBuffer.BufferingState bufferingState) {
        StandPower power = PowerClass.STAND.get(user);
        if (power == null) return null;
        StandEntity standEntity = power.getSummonedStandEntity();
        if (standEntity == null) {
            return super.onKeyPress(level, user, extraClientInput, inputMethod, clickHoldResolveTime, bufferingState);
        }
        return setOrBufferAction(level, user, standEntity, inputMethod, extraClientInput, clickHoldResolveTime, bufferingState);
    }

    public static class ThrowDisc extends EntityActionInstance {
        public ThrowDisc(EntityActionType ability) {
            super(ability);
        }

        @Override
        public void actionPerformEnd() {
            ItemStack stack = performer.getItemInHand(InteractionHand.MAIN_HAND);
            if (!stack.isEmpty()) {
                ThrewDiscEntity disc = new ThrewDiscEntity(performer, level(), stack);
                if (!level().isClientSide) {
                    disc.shootFromRotation(performer, .75F, .4F);
                    level().addFreshEntity(disc);
                    performer.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
                }
                if (level().isClientSide() && (!(performer instanceof StandEntity) || ClientGlobals.canHearStands)) {
                    level().playLocalSound(performer.getX(), performer.getEyeY(), performer.getZ(), ModSoundEvents.STAND_PUNCH_SWING.get(),
                            performer.getSoundSource(), 1, 1, false);
                }
            }
        }
    }
}