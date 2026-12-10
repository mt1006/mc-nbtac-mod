package net.mt1006.nbtac.autocomplete.type.compound;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.TypedEntityData;
import net.mt1006.nbtac.autocomplete.NbtTagManager;
import net.mt1006.nbtac.autocomplete.NbtTagMap;
import net.mt1006.nbtac.autocomplete.parser.ParsedCompound;
import net.mt1006.nbtac.utils.RegistryUtils;
import org.jetbrains.annotations.Nullable;

public class SpawnEggType extends ComplexCompoundType
{
	private final @Nullable Identifier id;

	public SpawnEggType(@Nullable String id)
	{
		if (id != null && id.startsWith("item/")) { id = id.substring(5); }
		this.id = id != null ? Identifier.tryParse(id) : null;
	}

	@Override protected void getBasicCompoundSuggestions(@Nullable ParsedCompound parsed, NbtTagMap map)
	{
		if (id == null) { return; }
		Item item = RegistryUtils.ITEM.get(id);

		try
		{
			if (item instanceof SpawnEggItem)
			{
				EntityType<?> type = TypedEntityData.getType(new ItemStack(item));
				if (type == null) { return; }

				NbtTagMap spawnEggTags = NbtTagManager.get("entity/" + RegistryUtils.ENTITY_TYPE.getKey(type));
				map.addAll(spawnEggTags);
			}
		}
		catch (Exception ignore) {}
	}
}
