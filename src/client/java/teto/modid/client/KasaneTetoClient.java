package teto.modid.client;

import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

import net.minecraft.client.model.geom.ModelLayerLocation;

import teto.modid.KasaneTeto;
import teto.modid.client.model.TetoModel;
import teto.modid.entity.ModEntities;

public class KasaneTetoClient implements ClientModInitializer {

	public static final ModelLayerLocation TETO_LAYER =
			new ModelLayerLocation(
					KasaneTeto.id("kasane_teto"),
					"main"
			);

	@Override
	public void onInitializeClient() {

		EntityModelLayerRegistry.registerModelLayer(
				TETO_LAYER,
				TetoModel::createBodyLayer
		);

		EntityRendererRegistry.register(
				ModEntities.KASANE_TETO,
				TetoRenderer::new
		);
	}
}