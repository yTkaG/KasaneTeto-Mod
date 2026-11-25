package teto.modid.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import teto.modid.KasaneTeto;

public class ModEntities {

    public static final EntityType<TetoEntity> KASANE_TETO =
            Registry.register(
                    BuiltInRegistries.ENTITY_TYPE,
                    KasaneTeto.id("kasane_teto"),

                    EntityType.Builder.<TetoEntity>of(
                                    TetoEntity::new,
                                    MobCategory.CREATURE
                            )
                            .sized(0.6F, 1.8F)
                            .clientTrackingRange(8)
                            .updateInterval(3)
                            .build("kasane_teto")
            );

    public static void initialize() {

        FabricDefaultAttributeRegistry.register(
                KASANE_TETO,
                TetoEntity.createAttributes()
        );
    }
}