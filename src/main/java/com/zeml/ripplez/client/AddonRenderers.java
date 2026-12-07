package com.zeml.ripplez.client;

import com.zeml.ripplez.RipplezAddon;
import com.zeml.ripplez.init.AddonEntityTypes;
import com.zeml.ripplez.jojoimpl.stands.white_snake.client.render.DiscOutLayer;
import com.zeml.ripplez.jojoimpl.stands.white_snake.client.render.ThrowDiscRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import static com.github.standobyte.jojo.client.ModEntityTypeRenderers.castToHumanoid;

@EventBusSubscriber(modid = RipplezAddon.MOD_ID, value = Dist.CLIENT)
public class AddonRenderers {

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(AddonEntityTypes.THREW_DISC.get(), ThrowDiscRenderer::new);
    }

    @SubscribeEvent
    public static void addLayers(EntityRenderersEvent.AddLayers event) {
        EntityRendererProvider.Context context = event.getContext();
        var renderers = Minecraft.getInstance().getEntityRenderDispatcher();
        for (var renderer : renderers.renderers.values()) {
            castToHumanoid(renderer).ifPresent(a->AddonRenderers.addHumanoidLayers(a,context));
        }
        for (var playerRenderer : renderers.getSkinMap().values()) {
            castToHumanoid(playerRenderer).ifPresent(a->AddonRenderers.addHumanoidLayers(a,context));
        }
    }
    private static <T extends LivingEntity, M extends HumanoidModel<T>> void addHumanoidLayers(LivingEntityRenderer<T, M> renderer, EntityRendererProvider.Context context) {
        renderer.addLayer(new DiscOutLayer<>(renderer,context.getItemInHandRenderer()));


    }

}