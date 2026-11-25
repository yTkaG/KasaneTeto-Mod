package teto.modid.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import teto.modid.KasaneTeto;
import teto.modid.client.model.TetoModel;
import teto.modid.entity.TetoEntity;

public class TetoRenderer extends MobRenderer<TetoEntity, TetoModel> {

    private static final ResourceLocation TEXTURE =
            KasaneTeto.id("textures/entity/kasane_teto.png");

    public TetoRenderer(EntityRendererProvider.Context context) {

        super(
                context,
                new TetoModel(
                        context.bakeLayer(
                                KasaneTetoClient.TETO_LAYER
                        )
                ),
                0.35F
        );
    }

    @Override
    public ResourceLocation getTextureLocation(TetoEntity entity) {
        return TEXTURE;
    }
}