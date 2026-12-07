package com.zeml.ripplez.init.power;

import com.github.standobyte.jojo.core.JojoRegistries;

import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.init.power.ModStandAbilities;
import com.zeml.ripplez.RipplezAddon;
import com.zeml.ripplez.jojoimpl.stands.white_snake.effect.DiscOutEffect;
import com.zeml.ripplez.jojoimpl.stands.white_snake.effect.MusicDisckedEffect;
import com.zeml.ripplez.jojoimpl.stands.white_snake.effect.NoMemoryEffect;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class AddonStandEffects {
	public static final DeferredRegister<EntityCustomEffectType<?>> STAND_EFFECT_TYPES = DeferredRegister.create(JojoRegistries.STAND_EFFECTS_REG, RipplezAddon.MOD_ID);

	public static final DeferredHolder<EntityCustomEffectType<?>, EntityCustomEffectType<MusicDisckedEffect>> MUSIC_DISC_EFFECT = ModStandAbilities.STAND_EFFECT_TYPES.register(
			"music_disc", key -> new EntityCustomEffectType<>(key, MusicDisckedEffect::new));

	public static final DeferredHolder<EntityCustomEffectType<?>, EntityCustomEffectType<DiscOutEffect>> DISC_OUT_EFFECT = ModStandAbilities.STAND_EFFECT_TYPES.register(
			"disc_out", key -> new EntityCustomEffectType<>(key, DiscOutEffect::new));

	public static final DeferredHolder<EntityCustomEffectType<?>, EntityCustomEffectType<NoMemoryEffect>> NO_MEMORY_EFFECT = ModStandAbilities.STAND_EFFECT_TYPES.register(
			"no_memory", key -> new EntityCustomEffectType<>(key, NoMemoryEffect::new));

}