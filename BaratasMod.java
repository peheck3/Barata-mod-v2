package com.baratas;

import com.baratas.entity.CockroachEntity;
import com.baratas.entity.FlyingCockroachEntity;
import com.baratas.entity.GiantCockroachEntity;
import com.baratas.entity.JumpingCockroachEntity;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaratasMod implements ModInitializer {
    public static final String MOD_ID = "baratas";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // Entities
    public static final EntityType<CockroachEntity> COCKROACH = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "cockroach"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, CockroachEntity::new)
                    .dimensions(EntityDimensions.fixed(0.65f, 0.35f))
                    .build()
    );

    public static final EntityType<GiantCockroachEntity> GIANT_COCKROACH = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "giant_cockroach"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, GiantCockroachEntity::new)
                    .dimensions(EntityDimensions.fixed(1.75f, 0.95f))
                    .build()
    );

    public static final EntityType<FlyingCockroachEntity> FLYING_COCKROACH = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "flying_cockroach"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, FlyingCockroachEntity::new)
                    .dimensions(EntityDimensions.fixed(0.95f, 0.55f))
                    .build()
    );

    public static final EntityType<JumpingCockroachEntity> JUMPING_COCKROACH = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "jumping_cockroach"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, JumpingCockroachEntity::new)
                    .dimensions(EntityDimensions.fixed(0.85f, 0.5f))
                    .build()
    );

    // Items
    public static final Item ROACH_SHELL = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "roach_shell"),
            new Item(new FabricItemSettings())
    );

    public static final Item ROACH_WING = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "roach_wing"),
            new Item(new FabricItemSettings())
    );

    // Spawn Eggs
    public static final Item COCKROACH_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "cockroach_spawn_egg"),
            new SpawnEggItem(COCKROACH, 0x5C2C14, 0x261107, new FabricItemSettings())
    );

    public static final Item GIANT_COCKROACH_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "giant_cockroach_spawn_egg"),
            new SpawnEggItem(GIANT_COCKROACH, 0x2E120A, 0x0F0503, new FabricItemSettings())
    );

    public static final Item FLYING_COCKROACH_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "flying_cockroach_spawn_egg"),
            new SpawnEggItem(FLYING_COCKROACH, 0x7A3D18, 0xC99B63, new FabricItemSettings())
    );

    public static final Item JUMPING_COCKROACH_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "jumping_cockroach_spawn_egg"),
            new SpawnEggItem(JUMPING_COCKROACH, 0x4E3A20, 0x8F7242, new FabricItemSettings())
    );

    @Override
    public void onInitialize() {
        LOGGER.info("Inicializando Baratas Mod 2.0.0!");

        // Attributes
        FabricDefaultAttributeRegistry.register(COCKROACH, CockroachEntity.createCockroachAttributes());
        FabricDefaultAttributeRegistry.register(GIANT_COCKROACH, GiantCockroachEntity.createGiantCockroachAttributes());
        FabricDefaultAttributeRegistry.register(FLYING_COCKROACH, FlyingCockroachEntity.createFlyingCockroachAttributes());
        FabricDefaultAttributeRegistry.register(JUMPING_COCKROACH, JumpingCockroachEntity.createJumpingCockroachAttributes());

        // Spawn Restrictions
        SpawnRestriction.register(COCKROACH, SpawnRestriction.Location.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, CockroachEntity::canCockroachSpawn);
        SpawnRestriction.register(GIANT_COCKROACH, SpawnRestriction.Location.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, CockroachEntity::canCockroachSpawn);
        SpawnRestriction.register(FLYING_COCKROACH, SpawnRestriction.Location.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, CockroachEntity::canCockroachSpawn);
        SpawnRestriction.register(JUMPING_COCKROACH, SpawnRestriction.Location.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, CockroachEntity::canCockroachSpawn);

        // Biome Spawns (Overworld)
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, COCKROACH, 65, 2, 5);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, GIANT_COCKROACH, 22, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, FLYING_COCKROACH, 30, 1, 3);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, JUMPING_COCKROACH, 35, 1, 3);

        // Creative Tabs
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> {
            entries.add(COCKROACH_SPAWN_EGG);
            entries.add(GIANT_COCKROACH_SPAWN_EGG);
            entries.add(FLYING_COCKROACH_SPAWN_EGG);
            entries.add(JUMPING_COCKROACH_SPAWN_EGG);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(ROACH_SHELL);
            entries.add(ROACH_WING);
        });
    }
}
