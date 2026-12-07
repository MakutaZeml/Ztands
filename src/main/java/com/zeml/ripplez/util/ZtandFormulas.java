package com.zeml.ripplez.util;

import net.minecraft.world.entity.LivingEntity;

public class ZtandFormulas {

    public static float erasureAmount(LivingEntity target, LivingEntity stand, float multiplier) {
        if (target.getBoundingBox().getSize() < stand.getBoundingBox().getSize() && target.getMaxHealth() < stand.getMaxHealth()) {
            return target.getMaxHealth();
        }
        float percent = (float) Math.clamp((stand.getBoundingBox().getSize()) / (target.getBoundingBox().getSize()), 0.1F, .8F);
        return percent * target.getMaxHealth() * multiplier;
    }

}