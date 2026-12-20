package io.github.mammut53.more_babies.legacy;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

import java.util.Map;
import java.util.function.DoubleSupplier;

import static io.github.mammut53.more_babies.config.MoreBabiesConfig.*;

public final class LegacyBabies {
    private LegacyBabies() {}

    public record Settings(DoubleSupplier chance, DoubleSupplier speed) {}

    // Historical saves can contain these babies even though they have no spawn setting.
    public static final Settings SAVED_ONLY = new Settings(() -> 0, () -> 0);

    // Resolve only vanilla IDs present on this runtime. Suppliers read live configuration values.
    private static final Map<String, Settings> SETTINGS = Map.ofEntries(
            Map.entry("bat", SAVED_ONLY),
            Map.entry("salmon", SAVED_ONLY),
            Map.entry("wither", SAVED_ONLY),
            Map.entry("blaze", new Settings(() -> blazeBabySpawnChance, () -> blazeBabySpeedModifier)),
            Map.entry("bogged", new Settings(() -> boggedBabySpawnChance, () -> boggedBabySpeedModifier)),
            Map.entry("breeze", new Settings(() -> breezeBabySpawnChance, () -> breezeBabySpeedModifier)),
            Map.entry("cave_spider", new Settings(() -> caveSpiderBabySpawnChance, () -> caveSpiderBabySpeedModifier)),
            Map.entry("creaking", new Settings(() -> creakingBabySpawnChance, () -> creakingBabySpeedModifier)),
            Map.entry("creeper", new Settings(() -> creeperBabySpawnChance, () -> creeperBabySpeedModifier)),
            //? if <1.21.2 {
            /*// From 1.21.2 these three use vanilla AgeableWaterCreature.
            Map.entry("dolphin", new Settings(() -> dolphinBabySpawnChance, () -> 0)),
            Map.entry("glow_squid", new Settings(() -> glowSquidBabySpawnChance, () -> 0)),
            Map.entry("squid", new Settings(() -> squidBabySpawnChance, () -> 0)),*/
            //?}
            Map.entry("elder_guardian", new Settings(() -> elderGuardianBabySpawnChance, () -> 0)),
            Map.entry("enderman", new Settings(() -> endermanBabySpawnChance, () -> endermanBabySpeedModifier)),
            Map.entry("evoker", new Settings(() -> evokerBabySpawnChance, () -> evokerBabySpeedModifier)),
            Map.entry("ghast", new Settings(() -> ghastBabySpawnChance, () -> 0)),
            Map.entry("giant", new Settings(() -> giantBabySpawnChance, () -> giantBabySpeedModifier)),
            Map.entry("guardian", new Settings(() -> guardianBabySpawnChance, () -> guardianBabySpeedModifier)),
            Map.entry("illusioner", new Settings(() -> illusionerBabySpawnChance, () -> illusionerBabySpeedModifier)),
            Map.entry("iron_golem", new Settings(() -> ironGolemBabySpawnChance, () -> ironGolemBabySpeedModifier)),
            Map.entry("parched", new Settings(() -> parchedBabySpawnChance, () -> parchedBabySpeedModifier)),
            Map.entry("piglin_brute", new Settings(() -> piglinBruteBabySpawnChance, () -> piglinBruteBabySpeedModifier)),
            Map.entry("pillager", new Settings(() -> pillagerBabySpawnChance, () -> pillagerBabySpeedModifier)),
            Map.entry("ravager", new Settings(() -> ravagerBabySpawnChance, () -> ravagerBabySpeedModifier)),
            Map.entry("shulker", new Settings(() -> shulkerBabySpawnChance, () -> 0)),
            Map.entry("skeleton", new Settings(() -> skeletonBabySpawnChance, () -> skeletonBabySpeedModifier)),
            Map.entry("snow_golem", new Settings(() -> snowGolemBabySpawnChance, () -> snowGolemBabySpeedModifier)),
            Map.entry("spider", new Settings(() -> spiderBabySpawnChance, () -> spiderBabySpeedModifier)),
            Map.entry("stray", new Settings(() -> strayBabySpawnChance, () -> strayBabySpeedModifier)),
            Map.entry("vindicator", new Settings(() -> vindicatorBabySpawnChance, () -> vindicatorBabySpeedModifier)),
            Map.entry("wandering_trader", new Settings(() -> wanderingTraderBabySpawnChance, () -> 0)),
            Map.entry("warden", new Settings(() -> wardenBabySpawnChance, () -> wardenBabySpeedModifier)),
            Map.entry("witch", new Settings(() -> witchBabySpawnChance, () -> witchBabySpeedModifier)),
            Map.entry("wither_skeleton", new Settings(() -> witherSkeletonBabySpawnChance, () -> witherSkeletonBabySpeedModifier))
    );

    public static Settings settings(final Entity entity) {
        final var id = EntityType.getKey(entity.getType());
        return id.getNamespace().equals("minecraft") ? SETTINGS.get(id.getPath()) : null;
    }

    // Called only at creation sites that bypass Mob.finalizeSpawn, never on a chunk reload.
    public static void rollBaby(Entity entity) {
        if (!(entity instanceof Mob mob)) return;
        var settings = settings(mob);
        if (settings != null && mob.getRandom().nextFloat() < settings.chance().getAsDouble()) {
            mob.setBaby(true);
        }
    }

    public static boolean isBaby(final Entity entity) {
        return entity instanceof Mob mob && mob.isBaby() && settings(mob) != null;
    }

    // The original skeleton, giant and brute renderers used vanilla humanoid baby proportions.
    public static boolean usesBabyHumanoidModel(Entity entity) {
        return switch (EntityType.getKey(entity.getType()).getPath()) {
            case "skeleton", "stray", "wither_skeleton", "bogged", "parched", "giant", "piglin_brute" -> true;
            default -> false;
        };
    }
}
