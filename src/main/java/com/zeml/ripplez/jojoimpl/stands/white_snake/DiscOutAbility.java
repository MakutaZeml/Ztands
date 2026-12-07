package com.zeml.ripplez.jojoimpl.stands.white_snake;

import com.github.standobyte.jojo.customobjects.DamageSourceModified;
import com.github.standobyte.jojo.powersystem.Power;
import com.github.standobyte.jojo.powersystem.ability.AbilityId;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;
import com.github.standobyte.jojo.powersystem.ability.condition.ConditionCheck;
import com.github.standobyte.jojo.powersystem.entityaction.type.EntityActionType;
import com.github.standobyte.jojo.powersystem.standpower.StandPower;
import com.github.standobyte.jojo.powersystem.standpower.StandUtil;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectsTarget;
import com.github.standobyte.jojo.powersystem.standpower.entity.StandEntity;
import com.github.standobyte.jojo.subsystems.target.ActionTarget;
import com.github.standobyte.jojoimpl.stands._entitybase.StandEntityHeavyPunchChargedAbility;
import com.zeml.ripplez.init.AddonSoundEvents;
import com.zeml.ripplez.init.power.AddonStandEffects;
import com.zeml.ripplez.jojoimpl.stands.white_snake.effect.DiscOutEffect;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class DiscOutAbility extends StandEntityHeavyPunchChargedAbility {
    public DiscOutAbility(AbilityType<?> abilityType, AbilityId abilityId) {
        super(abilityType, abilityId);
        createActionObj = HeavyDisc::new;
    }


    public static class HeavyDisc extends StandEntityHeavyPunchChargedAbility.StandEntityChargedHeavy {
        public HeavyDisc(EntityActionType ability) {
            super(ability);
        }


        @Override
        protected boolean hitEntity(ActionTarget target, Level level, StandEntity stand, DamageSource dmgSource, float dmgAmount, float explRadius) {
            Entity targetEntity = target.getMainEntity();
            if (targetEntity instanceof LivingEntity targetLiving) {
                addKnockback(dmgSource);
                if (!StandEffectsTarget.isTargetedBy(targetLiving, AddonStandEffects.DISC_OUT_EFFECT.get())) {
                    if (standEntityAttack(stand, targetLiving, dmgSource, 0)) {
                        StandPower standPower = stand.getUserPower();
                        if (standPower != null) {
                            DiscOutEffect effect = AddonStandEffects.DISC_OUT_EFFECT.get().create(level());
                            standPower.userStandEffects.addEffect(effect.withTarget(targetLiving));
                            StandUtil.broadcastSound((ServerLevel) level(), performer.position(),
                                    AddonSoundEvents.STEP_BEHIND, true, standPower,
                                    performer.getSoundSource(), 1, 1);
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        @Override
        protected boolean hitBlock(ActionTarget target, Level level, StandEntity stand, DamageSource dmgSource, float dmgAmount, float explRadius) {
            return false;
        }

        protected void addKnockback(DamageSource dmgSource) {
            DamageSourceModified knockback = (DamageSourceModified) dmgSource;
            knockback.jojo_ripples$modifyKnockback(0f, .1f);
        }
    }

}
