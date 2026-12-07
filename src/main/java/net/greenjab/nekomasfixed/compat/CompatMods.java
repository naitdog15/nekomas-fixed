package net.greenjab.nekomasfixed.compat;

import org.apache.maven.artifact.versioning.DefaultArtifactVersion;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import net.minecraftforge.fml.ModList;

public final class CompatMods {
    public static final String VANILLA_BACKPORT = "vanillabackport";
    public static final String NEW_TRIALS = "ntrials";
    public static final String NO_ADDED_SUGAR = "noaddedsugar";
    public static final String CLOTH_CONFIG = "cloth_config";

    private static final ArtifactVersion HARNESS_TAG_VERSION = new DefaultArtifactVersion("1.1.6");

    private CompatMods() {
    }

    public static boolean vanillaBackportHarnesses() {
        return ModList.get().getModContainerById(VANILLA_BACKPORT)
                .map(container -> container.getModInfo().getVersion().compareTo(HARNESS_TAG_VERSION) >= 0)
                .orElse(false);
    }

    public static boolean vanillaBackportLoaded() {
        return ModList.get().isLoaded(VANILLA_BACKPORT);
    }

    public static boolean newTrialsLoaded() {
        return ModList.get().isLoaded(NEW_TRIALS);
    }
}
