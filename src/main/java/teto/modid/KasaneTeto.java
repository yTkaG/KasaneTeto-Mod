package teto.modid;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import teto.modid.entity.ModEntities;
import teto.modid.item.ModItems;

public class KasaneTeto implements ModInitializer {

	public static final String MOD_ID = "kasaneteto";

	public static final Logger LOGGER =
			LoggerFactory.getLogger(MOD_ID);

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {

		ModEntities.initialize();
		ModItems.initialize();

		LOGGER.info("Kasane Teto has arrived!");
	}
}