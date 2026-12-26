package io.github.StarlitHorizon.blades_of_the_stars;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BladesOfTheStars implements ModInitializer {
	public static final String ID = "blades_of_the_stars";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		LOGGER.info("[Blades of The Stars] the stars are aligned");
	}
}
