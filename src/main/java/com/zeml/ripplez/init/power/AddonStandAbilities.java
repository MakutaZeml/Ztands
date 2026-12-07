package com.zeml.ripplez.init.power;

import static com.github.standobyte.jojo.core.JojoRegistries.ABILITY_TYPES;

import com.github.standobyte.jojo.powersystem.ability.Ability;
import com.github.standobyte.jojo.powersystem.ability.AbilityType;

import com.zeml.ripplez.jojoimpl.stands.hand.*;
import com.zeml.ripplez.jojoimpl.stands.white_snake.DiscOutAbility;
import com.zeml.ripplez.jojoimpl.stands.white_snake.TakeOutMemoryAbility;
import com.zeml.ripplez.jojoimpl.stands.white_snake.TakeOutStandAbility;
import com.zeml.ripplez.jojoimpl.stands.white_snake.ThrowDiscAbility;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class AddonStandAbilities {
    public static void load() {
    }
    //-----------------------------------------------THE HAND--------------------------------------------------------------------------

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> ERASURE = ABILITY_TYPES.register(
            "erasure", key -> new AbilityType<>(key, EraseAbility::new));

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> ERASE_FINISHER = ABILITY_TYPES.register(
            "erase_finisher", key -> new AbilityType<>(key, EraseFinisherAbility::new));

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> ERASE_BARRAGE = ABILITY_TYPES.register(
            "erase_barrage", key -> new AbilityType<>(key, EraseBarrageAbility::new));

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> ERASE_SPACE = ABILITY_TYPES.register(
            "erase_space", key -> new AbilityType<>(key, EraseSpaceAbility::new));

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> ERASE_ITEMS = ABILITY_TYPES.register(
            "erase_items", key -> new AbilityType<>(key, EraseItemsAbility::new));

    //-----------------------------------------------WHITE SNAKE--------------------------------------------------------------------------
    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> DISCFY = ABILITY_TYPES.register(
            "discfy", key -> new AbilityType<>(key, DiscOutAbility::new));

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> TAKE_OUT_MEMORY = ABILITY_TYPES.register(
            "take_memory", key -> new AbilityType<>(key, TakeOutMemoryAbility::new));

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> TAKE_OUT_STAND = ABILITY_TYPES.register(
            "take_stand", key -> new AbilityType<>(key, TakeOutStandAbility::new));

    public static final DeferredHolder<AbilityType<?>, AbilityType<Ability>> THROW_DISC = ABILITY_TYPES.register(
            "throw_disc", key -> new AbilityType<>(key, ThrowDiscAbility::new));
}