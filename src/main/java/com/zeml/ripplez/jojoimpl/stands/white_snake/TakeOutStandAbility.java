package com.zeml.ripplez.jojoimpl.stands.white_snake;

import com.github.standobyte.jojo.customobjects.DamageSourceModified;
import com.github.standobyte.jojo.mechanics.standdisc.StandDiscItem;
import com.github.standobyte.jojo.powersystem.Power;
import com.github.standobyte.jojo.powersystem.ability.Ability;
import com.github.standobyte.jojo.powersystem.ability.AbilityId;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;
import com.github.standobyte.jojo.powersystem.ability.condition.AvailableAbilities;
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
import com.zeml.ripplez.powersystem.entityaction.ActionCL;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class TakeOutStandAbility extends StandEntityHeavyPunchChargedAbility {

    public TakeOutStandAbility(AbilityType<?> abilityType, AbilityId abilityId) {
        super(abilityType, abilityId);
        createActionObj = TakeStand::new;
    }


    @Nullable
    @Override
    public Ability replaceWithSubAbility(Power<?> context, AvailableAbilities abilities) {
        LivingEntity user = context.getUser();
        if (user != null) {
            Vec3 lookVec = user.getLookAngle();
            Vec3 startPos = user.getEyePosition();
            double distance = 3.0;
            Vec3 endPos = startPos.add(lookVec.scale(distance));
            AABB searchBox = user.getBoundingBox().inflate(distance).move(lookVec.scale(distance * 0.5));
            EntityHitResult result = ProjectileUtil.getEntityHitResult(user, startPos, endPos, searchBox,
                    entity -> entity != user && entity instanceof LivingEntity, distance * distance);
            if (result != null && result.getEntity() instanceof LivingEntity living) {
                if (StandEffectsTarget.isTargetedBy(living, AddonStandEffects.DISC_OUT_EFFECT.get())) {
                    StandPower standPower = StandPower.get(living);
                    if (standPower != null && standPower.getStandInstance().isPresent()) {
                        abilities.replaceOtherAbilityWith(context, "discfy", this);
                    }
                }
            }
        }
        return super.replaceWithSubAbility(context, abilities);
    }

    public static class TakeStand extends StandEntityHeavyPunchChargedAbility.StandEntityChargedHeavy implements ActionCL {
        public TakeStand(EntityActionType ability) {
            super(ability);
        }


        @Override
        protected boolean hitEntity(ActionTarget target, Level level, StandEntity stand, DamageSource dmgSource, float dmgAmount, float explRadius) {
            Entity targetEntity = target.getMainEntity();
            if (targetEntity instanceof LivingEntity targetLiving) {
                addKnockback(dmgSource);
                StandPower standPower = StandPower.get(targetLiving);
                StandPower userStand = stand.getUserPower();
                if (standPower != null && standPower.getStandInstance().isPresent() && userStand != null) {
                    ItemStack stack = StandDiscItem.withStand(standPower.getStandInstance().get());
                    stand.setItemSlot(EquipmentSlot.MAINHAND, stack);
                    standPower.setStand(null);
                    StandUtil.broadcastSound((ServerLevel) level(), performer.position(),
                            AddonSoundEvents.DISC_TOOK, true, userStand,
                            performer.getSoundSource(), 1, 1);
                }
                return true;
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

        @Override
        public float cancelAmount() {
            return 10;
        }
    }
}