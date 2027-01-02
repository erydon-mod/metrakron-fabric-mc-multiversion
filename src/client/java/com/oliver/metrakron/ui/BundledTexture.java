package com.oliver.metrakron.ui;

//? if >=26.4 {
/*import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureProvider2d;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;

// Consume the validated image once. On resource reload, reopen its bundled PNG
// instead of keeping a second copy of the decoded animation sheet in memory.
final class BundledTexture extends TextureProvider2d implements AutoCloseable {
    private NativeImage initial;
    private final String resource;
    private final TextureMetadataSection metadata;

    BundledTexture(NativeImage initial, String resource, boolean smooth) {
        this.initial = initial;
        this.resource = resource;
        this.metadata = new TextureMetadataSection(smooth, true, MipmapStrategy.AUTO,
                TextureMetadataSection.DEFAULT_ALPHA_CUTOFF_BIAS);
    }

    void register(Minecraft client, Identifier id) {
        var textures = client.getTextureManager();
        textures.registerProvider(id, this);
        textures.getTexture(id);
    }

    @Override
    public synchronized TextureContents prepareState(ResourceManager manager, Identifier id) throws IOException {
        if (initial != null) {
            var contents = new TextureContents(initial, metadata);
            initial = null;
            return contents;
        }
        try (var stream = BundledTexture.class.getResourceAsStream(resource)) {
            if (stream == null) throw new IOException("Missing Metrakron image " + resource);
            return new TextureContents(NativeImage.read(stream), metadata);
        }
    }

    @Override
    public synchronized void close() {
        if (initial != null) initial.close();
        initial = null;
    }
}
*///?}
