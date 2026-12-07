package com.zeml.ripplez.init.power;

import static com.github.standobyte.jojo.core.JojoRegistries.ABILITY_TYPES;

import com.github.standobyte.jojo.powersystem.ability.Ability;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;

import com.zeml.ripplez.jojoimpl.stands.hand.EraseAbility;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class AddonStandAbilities {
    public static void load() {
    }

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> ERASURE = ABILITY_TYPES.register(
            "erasure", key -> new AbilityType<>(key, EraseAbility::new));
}