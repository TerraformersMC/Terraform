package com.terraformersmc.terraform.boat.impl.item;

import com.terraformersmc.terraform.boat.impl.data.TerraformBoatDataImpl;
import net.minecraft.core.Registry;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.core.dispenser.PlaceBoatDispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.DispenseBehaviors;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.entity.vehicle.boat.ChestRaft;
import net.minecraft.world.entity.vehicle.boat.Raft;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.DispenserBlock;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

public final class TerraformBoatItemHelperImpl {
	@SuppressWarnings("UnnecessaryReturnStatement")
	private TerraformBoatItemHelperImpl() {
		return;
	}

	private static EntityType.EntityFactory<Boat> getBoatFactory(Supplier<Item> itemSupplier) {
		return (type, level) -> new Boat(type, level, itemSupplier);
	}

	private static EntityType.EntityFactory<ChestBoat> getChestBoatFactory(Supplier<Item> itemSupplier) {
		return (type, level) -> new ChestBoat(type, level, itemSupplier);
	}

	private static EntityType.EntityFactory<Raft> getRaftFactory(Supplier<Item> itemSupplier) {
		return (type, level) -> new Raft(type, level, itemSupplier);
	}

	private static EntityType.EntityFactory<ChestRaft> getChestRaftFactory(Supplier<Item> itemSupplier) {
		return (type, level) -> new ChestRaft(type, level, itemSupplier);
	}

	private static <T extends Entity> EntityType.Builder<T> createEntityTypeBuilder(EntityType.EntityFactory<T> factory) {
		return EntityType.Builder.of(factory, MobCategory.MISC)
				.noLootTable()
				.sized(1.375f, 0.5625f)
				.eyeHeight(0.5625f)
				.clientTrackingRange(10);
	}

	private static <T extends Entity> EntityType<T> registerEntityType(ResourceKey<EntityType<?>> key, EntityType.Builder<T> type) {
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type.build(key));
	}

	private static <T extends AbstractBoat> BoatItem registerBoat(Identifier id, ResourceKey<Item> itemKey, ResourceKey<EntityType<?>> entityTypeKey, Item.Properties properties, Function<Supplier<Item>, EntityType.EntityFactory<T>> factory, BiConsumer<Identifier, EntityType<T>> registry) {
		DelayedItemSupplier itemSupplier = new DelayedItemSupplier();
		EntityType<T> entityType = registerEntityType(entityTypeKey, createEntityTypeBuilder(factory.apply(itemSupplier)));
		BoatItem item = Registry.register(
			BuiltInRegistries.ITEM, itemKey,
			new BoatItem(
				properties
					.setId(itemKey)
					.spawns(entityType)
					.dispensed(DispenseBehaviorIds.BOAT)
			)
		);
		itemSupplier.set(item);

		registry.accept(id, entityType);
		return item;
	}


	public static BoatItem registerBoatItem(Identifier id, Item.Properties properties, boolean chest, boolean raft) {
		TerraformBoatDataImpl boatData = TerraformBoatDataImpl.empty(id);

		if (raft) {
			if (chest) {
				return registerBoat(id, boatData.chestRaftKey(), boatData.chestRaftEntityTypeKey(), properties,
						TerraformBoatItemHelperImpl::getChestRaftFactory, TerraformBoatDataImpl::addChestRaft);
			} else {
				return registerBoat(id, boatData.raftKey(), boatData.raftEntityTypeKey(), properties,
						TerraformBoatItemHelperImpl::getRaftFactory, TerraformBoatDataImpl::addRaft);
			}
		} else {
			if (chest) {
				return registerBoat(id, boatData.chestBoatKey(), boatData.chestBoatEntityTypeKey(), properties,
						TerraformBoatItemHelperImpl::getChestBoatFactory, TerraformBoatDataImpl::addChestBoat);
			} else {
				return registerBoat(id, boatData.boatKey(), boatData.boatEntityTypeKey(), properties,
						TerraformBoatItemHelperImpl::getBoatFactory, TerraformBoatDataImpl::addBoat);
			}
		}
	}

	/**
	 * @deprecated As of Minecraft 26.4, dispenser behavior is defined through the
	 * {@code minecraft:dispense_behavior} data component.
	 * See <a href="https://www.minecraft.net/de-de/article/minecraft-java-edition-26-4#:~:text=water%20in%20front%20of%20the%20Dispenser-,The%20entity%20type%20is%20determined%20by%20the%20minecraft%3Aentity_data%20component%20of%20the%20item,-%2C%20and%20needs%20to%20be%20a%20Boat">changelog 26.4</a>
	 * <p/>
	 * This method does nothing!
	 */
	@Deprecated(since = "20.0.0-alpha.1", forRemoval = true)
	public static void registerBoatDispenseItemBehavior(ItemLike item, EntityType<? extends AbstractBoat> boatEntity) {
		//DispenserBlock.registerBehavior(item, new BoatDispenseItemBehavior(boatEntity));
	}


	private static class DelayedItemSupplier implements Supplier<Item> {
		Item value = Items.AIR;

		public void set(Item value) {
			this.value = value;
		}

		@Override
		public Item get() {
			return this.value;
		}
	}
}
