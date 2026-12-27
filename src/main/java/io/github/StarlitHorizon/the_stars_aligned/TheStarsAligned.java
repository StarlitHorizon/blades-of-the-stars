package io.github.StarlitHorizon.the_stars_aligned;

//import io.github.StarlitHorizon.the_stars_aligned.blocks.TSABlocks;
import io.github.StarlitHorizon.the_stars_aligned.items.TSAItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheStarsAligned implements ModInitializer {
	public static final String ID = "the_stars_aligned";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		TSAItems.initialize();
		//TSABlocks.initialize();
		LOGGER.info("[ToBeDecided] the stars have aligned... (mod initialized)");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
