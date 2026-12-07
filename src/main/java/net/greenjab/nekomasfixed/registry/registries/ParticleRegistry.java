package net.greenjab.nekomasfixed.registry.registries;

import net.greenjab.nekomasfixed.ModRegistry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

public class ParticleRegistry {
    public static void registerParticles() {
        System.out.println("register Particles");
    }

    public static final SimpleParticleType NUMBER = registerParticle("number", true);

    private static SimpleParticleType registerParticle(String name, boolean alwaysShow) {
        return ModRegistry.add(Registries.PARTICLE_TYPE, Identifier.parse(name), new SimpleParticleType(alwaysShow));
    }
}
