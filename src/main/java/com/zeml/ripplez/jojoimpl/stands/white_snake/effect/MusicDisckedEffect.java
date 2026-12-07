package com.zeml.ripplez.jojoimpl.stands.white_snake.effect;

import com.github.standobyte.jojo.client.sound.ClientsideSoundsHelper;
import com.github.standobyte.jojo.entityattachment.custom_effect.EntityCustomEffectType;
import com.github.standobyte.jojo.powersystem.standpower.effect.StandEffectInstance;
import com.github.standobyte.jojo.util.functions.NBTUtil;
import com.zeml.ripplez.jojoimpl.stands.white_snake.client.WhiteSnakeMusicInstance;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxPlayable;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class MusicDisckedEffect extends StandEffectInstance {
    private ItemStack disc;
    private int ticksTotal;

    public MusicDisckedEffect(@NotNull EntityCustomEffectType<?> effectType) {
        super(effectType);
        needsTarget = true;
    }

    @Override
    protected void start() {
        if (getTarget() instanceof LivingEntity living) {
            if (!disc.isEmpty()) {
                JukeboxPlayable jukeboxplayable = disc.get(DataComponents.JUKEBOX_PLAYABLE);
                if (jukeboxplayable != null) {
                    Optional<Holder<JukeboxSong>> optional = JukeboxSong.fromStack(this.level.registryAccess(), disc);
                    SoundEvent soundEvent = optional.map(jukeboxSongHolder -> {
                        JukeboxSong song = jukeboxSongHolder.value();
                        Holder<SoundEvent> soundEventHolder = song.soundEvent();
                        ticksTotal = jukeboxSongHolder.value().lengthInTicks();
                        return soundEventHolder.value();
                    }).orElse(null);
                    if (soundEvent != null && level.isClientSide) {
                        WhiteSnakeMusicInstance sound = new WhiteSnakeMusicInstance(soundEvent, living.getSoundSource(), 1, 1, living, level);
                        ClientsideSoundsHelper.playNonVanillaClassSound(sound);
                    }
                }
            }
        }
    }

    @Override
    protected void tick() {
        if (getTarget() instanceof LivingEntity living) {
            if (tickCount >= ticksTotal) {
                this.remove();
            }
            if (!level.isClientSide) {
                if (tickCount % 20L == 0L) {
                    if (level instanceof ServerLevel serverlevel) {
                        level.gameEvent(living, GameEvent.JUKEBOX_PLAY, living.position());
                        Vec3 vec3 = living.getEyePosition();
                        float f = (float) level.getRandom().nextInt(4) / 24.0F;
                        serverlevel.sendParticles(ParticleTypes.NOTE, vec3.x(), living.getBbHeight() + living.getY(), vec3.z(), 0, f, 0.0, 0.0, 1.0);
                    }
                }
            }
        }
    }

    @Override
    protected void stop() {

    }

    @Override
    public void remove() {
        super.remove();
        if (getTarget() instanceof LivingEntity living) {

        }
    }

    public MusicDisckedEffect setStack(ItemStack stack) {
        this.disc = stack;
        return this;
    }


    @Override
    public void readAdditionalPacketData(FriendlyByteBuf buf, boolean clientIsUser) {
        super.readAdditionalPacketData(buf, clientIsUser);
        this.disc = ItemStack.STREAM_CODEC.decode((RegistryFriendlyByteBuf) buf);
    }

    @Override
    public void writeAdditionalPacketData(FriendlyByteBuf buf, boolean sendingToUser) {
        super.writeAdditionalPacketData(buf, sendingToUser);
        ItemStack.STREAM_CODEC.encode((RegistryFriendlyByteBuf) buf, this.disc);
    }

    @Override
    protected void writeAdditionalSaveData(CompoundTag nbt, HolderLookup.Provider registries) {
        super.writeAdditionalSaveData(nbt);
        nbt.putInt("ticksTotal", this.ticksTotal);
        if (!this.disc.isEmpty()) {
            nbt.put("Item", disc.save(registries));
        }

    }

    @Override
    protected void readAdditionalSaveData(CompoundTag nbt, HolderLookup.Provider registries) {
        super.readAdditionalSaveData(nbt);
        this.ticksTotal = nbt.getInt("ticksTotal");
        this.disc = NBTUtil.getCompoundOptional(nbt, "Item").map(
                        itemNbt -> ItemStack.parseOptional(registries, itemNbt))
                .orElse(ItemStack.EMPTY);
    }
}