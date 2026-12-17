package io.github.mortuusars.thief;

import com.mojang.logging.LogUtils;
import io.github.mortuusars.mortaar.Register;
import io.github.mortuusars.mortaar.Registrar;
import io.github.mortuusars.thief.advancement.trigger.CrimeCommitedTrigger;
import io.github.mortuusars.thief.advancement.trigger.GuardAttacksCriminalTrigger;
import io.github.mortuusars.thief.advancement.trigger.VillagerGiftTrigger;
import io.github.mortuusars.thief.network.packet.clientbound.VillagerGossipsS2CP;
import io.github.mortuusars.thief.network.packet.clientbound.VillagerReputationS2CP;
import io.github.mortuusars.thief.network.packet.serverbound.QueryVillagerReputationC2SP;
import net.minecraft.resources.Identifier;
import net.minecraft.stats.StatFormatter;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.slf4j.Logger;

import java.util.function.Supplier;

public class Thief {
    public static final String ID = "thief";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final Registrar REGISTRAR = Register.registrar(ID);

    public static void init() {
        CriteriaTriggers.init();
        Stats.init();

        Register.serverboundPacket(QueryVillagerReputationC2SP.TYPE, QueryVillagerReputationC2SP.STREAM_CODEC);

        Register.clientboundPacket(VillagerGossipsS2CP.TYPE, VillagerGossipsS2CP.STREAM_CODEC);
        Register.clientboundPacket(VillagerReputationS2CP.TYPE, VillagerReputationS2CP.STREAM_CODEC);
    }

    /**
     * Creates resource location in the mod namespace with the given path.
     */
    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(ID, path);
    }

    public static class CriteriaTriggers {
        public static Supplier<CrimeCommitedTrigger> CRIME_COMMITED =
              REGISTRAR.criterionTrigger("crime_committed", CrimeCommitedTrigger::new);
        public static Supplier<VillagerGiftTrigger> VILLAGER_GIFT =
              REGISTRAR.criterionTrigger("villager_gift", VillagerGiftTrigger::new);
        public static Supplier<GuardAttacksCriminalTrigger> GUARD_ATTACKS_CRIMINAL =
              REGISTRAR.criterionTrigger("guard_attacks_criminal", GuardAttacksCriminalTrigger::new);

        public static void init() {
        }
    }

    public static class Stats {
        public static final Supplier<Identifier> CAUGHT_COMMITING_LIGHT_CRIMES =
              REGISTRAR.stat(identifier("caught_commiting_light_crimes"), StatFormatter.DEFAULT);
        public static final Supplier<Identifier> CAUGHT_COMMITING_MEDIUM_CRIMES =
              REGISTRAR.stat(identifier("caught_commiting_medium_crimes"), StatFormatter.DEFAULT);
        public static final Supplier<Identifier> CAUGHT_COMMITING_HEAVY_CRIMES =
              REGISTRAR.stat(identifier("caught_commiting_heavy_crimes"), StatFormatter.DEFAULT);

        public static void init() { }
    }

    public static class Tags {
        public static class Items {
            public static final TagKey<Item> VILLAGER_GIFTS =
                    TagKey.create(net.minecraft.core.registries.Registries.ITEM, identifier("villager_gifts"));
        }

        public static class Blocks {
            public static final TagKey<Block> BREAK_PROTECTED_LIGHT =
                    TagKey.create(net.minecraft.core.registries.Registries.BLOCK, identifier("break_protected/light"));
            public static final TagKey<Block> BREAK_PROTECTED_MEDIUM =
                    TagKey.create(net.minecraft.core.registries.Registries.BLOCK, identifier("break_protected/medium"));
            public static final TagKey<Block> BREAK_PROTECTED_HEAVY =
                    TagKey.create(net.minecraft.core.registries.Registries.BLOCK, identifier("break_protected/heavy"));

            public static final TagKey<Block> INTERACT_PROTECTED_LIGHT =
                    TagKey.create(net.minecraft.core.registries.Registries.BLOCK, identifier("interact_protected/light"));
            public static final TagKey<Block> INTERACT_PROTECTED_MEDIUM =
                    TagKey.create(net.minecraft.core.registries.Registries.BLOCK, identifier("interact_protected/medium"));
            public static final TagKey<Block> INTERACT_PROTECTED_HEAVY =
                    TagKey.create(net.minecraft.core.registries.Registries.BLOCK, identifier("interact_protected/heavy"));
        }

        public static class EntityTypes {
            public static final TagKey<EntityType<?>> KILLING_PROTECTED_LIGHT =
                    TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("killing_protected/light"));
            public static final TagKey<EntityType<?>> KILLING_PROTECTED_MEDIUM =
                    TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("killing_protected/medium"));
            public static final TagKey<EntityType<?>> KILLING_PROTECTED_HEAVY =
                    TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("killing_protected/heavy"));

            public static final TagKey<EntityType<?>> PICKUP_PROTECTED_LIGHT =
                  TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("pickup_protected/light"));
            public static final TagKey<EntityType<?>> PICKUP_PROTECTED_MEDIUM =
                  TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("pickup_protected/medium"));
            public static final TagKey<EntityType<?>> PICKUP_PROTECTED_HEAVY =
                  TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("pickup_protected/heavy"));

            public static final TagKey<EntityType<?>> WITNESSES =
                    TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("witnesses"));

            public static final TagKey<EntityType<?>> GUARDS =
                    TagKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, identifier("guards"));
        }

        public static class Structures {
            public static final TagKey<Structure> PROTECTED =
                    TagKey.create(net.minecraft.core.registries.Registries.STRUCTURE, identifier("protected"));
        }
    }
}
