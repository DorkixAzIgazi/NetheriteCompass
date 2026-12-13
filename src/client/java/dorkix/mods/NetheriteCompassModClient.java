package dorkix.mods;

import dorkix.mods.netherite_compass.Constants;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;

public class NetheriteCompassModClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		Registry.register(
				BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE,
				Identifier.fromNamespaceAndPath(Constants.MODID, Constants.MODID),
				NetheriteCompassProperty.CODEC);
	}
}