package com.zeml.ripplez.jojoimpl.stands.white_snake.entity;

import com.github.standobyte.jojo.customobjects.entity_projectile.ModdedProjectileEntity;
import com.zeml.ripplez.init.AddonEntityTypes;
import com.zeml.ripplez.jojoimpl.stands.white_snake.WhiteSnakeUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.neoforged.neoforge.attachment.AttachmentType;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class ThrewDiscEntity extends ModdedProjectileEntity implements ItemSupplier {
    protected ItemStack disc;

    public ThrewDiscEntity(EntityType<? extends ThrewDiscEntity> type, Level level) {
        super(type, level);
    }

    public ThrewDiscEntity(LivingEntity shooter, Level level, ItemStack disc) {
        super(AddonEntityTypes.THREW_DISC.get(), shooter, level);
        this.disc = disc;
    }

    public void setDisc(ItemStack disc) {
        this.disc = disc;
    }


    @Override
    protected void onHitEntity(EntityHitResult entityRayTraceResult) {
        super.onHitEntity(entityRayTraceResult);

    }

    @Override
    protected void afterEntityHit(EntityHitResult entityRayTraceResult, boolean entityHurt) {
        if (entityHurt) {
            Entity entity = entityRayTraceResult.getEntity();
            if (entity instanceof LivingEntity living) {
                WhiteSnakeUtil.putDisc(living, userStandPower.get(), disc, this);
            }

        }
    }

    @Override
    public int ticksLifespan() {
        return 100;
    }

    @Override
    protected float getBaseDamage() {
        return 0;
    }

    @Override
    protected float getMaxHardnessBreakable() {
        return 0.3F;
    }

    @Override
    public boolean standDamage() {
        return false;
    }

    @Override
    public @NotNull ItemStack getItem() {
        return disc != null ? disc : new ItemStack(Items.MUSIC_DISC_13);
    }

    @Override
    public void writeSpawnData(RegistryFriendlyByteBuf buffer) {
        super.writeSpawnData(buffer);
        ItemStack.STREAM_CODEC.encode(buffer, disc);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag nbt) {
        super.addAdditionalSaveData(nbt);
        if (disc != null) {
            nbt.put("disc", disc.save(this.registryAccess()));
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag nbt) {
        super.readAdditionalSaveData(nbt);
        if (nbt.contains("disc", 10)) {
            CompoundTag compoundtag = nbt.getCompound("disc");
            this.setDisc(ItemStack.parse(this.registryAccess(), compoundtag).orElse(new ItemStack(Items.MUSIC_DISC_13)));
        }
    }

    @Override
    public void syncData(Supplier<? extends AttachmentType<?>> type) {
        super.syncData(type);


    }

    @Override
    public void readSpawnData(RegistryFriendlyByteBuf additionalData) {
        super.readSpawnData(additionalData);
        disc = ItemStack.STREAM_CODEC.decode(additionalData);
    }
}
