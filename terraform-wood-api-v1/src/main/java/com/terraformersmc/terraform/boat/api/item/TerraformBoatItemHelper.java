package com.terraformersmc.terraform.boat.api.item;

import com.terraformersmc.terraform.boat.impl.item.TerraformBoatItemHelperImpl;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

@SuppressWarnings("unused")
public final class TerraformBoatItemHelper {
	@SuppressWarnings("UnnecessaryReturnStatement")
	private TerraformBoatItemHelper() {
		return;
	}

	/**
	 * Creates and registers a {@linkplain BoatItem boat item} and associated
	 * {@linkplain net.minecraft.world.entity.vehicle.boat.Boat boat entity} of the requested type
	 * and with the default {@linkplain Item.Properties}.  This method assumes the type is a boat
	 * instead of a raft.
	 * <p/>
	 * This method should be called once for each boat type.
	 * Created items and entities will have identifiers similar to
	 * {@code id.withSuffix("_boat")} and {@code id.withPrefix("chest_raft/")}.
	 *
	 * <pre>{@code
	 *     BoatItem boat = TerraformBoatItemHelper.registerBoatItem(Identifier.fromNamespaceAndPath("examplemod", "mahogany"), false);
	 *     BoatItem chestBoat = TerraformBoatItemHelper.registerBoatItem(Identifier.fromNamespaceAndPath("examplemod", "mahogany"), true);
	 * }</pre>
	 *
	 * @param id The identifier of the boat family
	 * @param chest Whether the boat is a chest boat
	 * @return The created, registered boat item
	 */
	public static BoatItem registerBoatItem(Identifier id, boolean chest) {
		return registerBoatItem(id, chest, false);
	}

	/**
	 * Creates and registers a {@linkplain BoatItem boat item} and associated
	 * {@linkplain net.minecraft.world.entity.vehicle.boat.Boat boat entity} of the requested type
	 * and with the default {@linkplain Item.Properties}.
	 * <p/>
	 * This method should be called once for each boat type.  Both boat and raft may be registered
	 * for the same wood type, if desired.  Created items and entities will have identifiers similar to
	 * {@code id.withSuffix("_boat")} and {@code id.withPrefix("chest_raft/")}.
	 *
	 * <pre>{@code
	 *     BoatItem boat = TerraformBoatItemHelper.registerBoatItem(Identifier.fromNamespaceAndPath("examplemod", "mahogany"), false, false);
	 *     BoatItem chestBoat = TerraformBoatItemHelper.registerBoatItem(Identifier.fromNamespaceAndPath("examplemod", "mahogany"), true, false);
	 * }</pre>
	 *
	 * @param id The identifier of the boat family
	 * @param chest Whether the boat is a chest boat
	 * @param raft Whether the boat is a raft
	 * @return The created, registered boat item
	 */
	public static BoatItem registerBoatItem(Identifier id, boolean chest, boolean raft) {
		return registerBoatItem(id, new Item.Properties().stacksTo(1), chest, raft);
	}

	/**
	 * Creates and registers a {@linkplain BoatItem boat item} and associated
	 * {@linkplain net.minecraft.world.entity.vehicle.boat.Boat boat entity} of the requested type
	 * and with the provided {@linkplain Item.Properties}.
	 * <p/>
	 * This method should be called once for each boat type.  Both boat and raft may be registered
	 * for the same wood type, if desired.  Created items and entities will have identifiers similar to
	 * {@code id.withSuffix("_boat")} and {@code id.withPrefix("chest_raft/")}.
	 *
	 * <pre>{@code
	 *     BoatItem boat = TerraformBoatItemHelper.registerBoatItem(Identifier.fromNamespaceAndPath("examplemod", "mahogany"), properties, false, false);
	 *     BoatItem chestBoat = TerraformBoatItemHelper.registerBoatItem(Identifier.fromNamespaceAndPath("examplemod", "mahogany"), properties, true, false);
	 * }</pre>
	 *
	 * @param id The identifier of the boat family
	 * @param properties Non-default item properties (f.e. changing stack size)
	 * @param chest Whether the boat is a chest boat
	 * @param raft Whether the boat is a raft
	 * @return The created, registered boat item
	 */
	public static BoatItem registerBoatItem(Identifier id, Item.Properties properties, boolean chest, boolean raft) {
		return TerraformBoatItemHelperImpl.registerBoatItem(id, properties, chest, raft);
	}

	/**
	 * @deprecated As of Minecraft 26.4, dispenser behavior is defined through the
	 * {@code minecraft:dispense_behavior} data component.
	 * <p/>
	 * See <a href="https://www.minecraft.net/de-de/article/minecraft-java-edition-26-4#:~:text=water%20in%20front%20of%20the%20Dispenser-,The%20entity%20type%20is%20determined%20by%20the%20minecraft%3Aentity_data%20component%20of%20the%20item,-%2C%20and%20needs%20to%20be%20a%20Boat">Minecraft 26.4 changelog</a>
	 * <p/>
	 * Use {@code properties.dispensed(DispenseBehaviorIds.BOAT)} instead.
	 * This registration is performed automatically by the {@linkplain TerraformBoatItemHelper#registerBoatItem}
	 * methods of this class.
	 */
	@Deprecated(since = "20.0.0-alpha.1", forRemoval = true)
	public static void registerBoatDispenseItemBehavior(ItemLike item, EntityType<? extends AbstractBoat> boatEntity) {
		//TerraformBoatItemHelperImpl.registerBoatDispenseItemBehavior(item, boatEntity);
	}
}
