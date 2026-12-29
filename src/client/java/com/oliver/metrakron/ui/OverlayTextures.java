package com.oliver.metrakron.ui;

//? if >=26.4 {
/*import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.FilterMode;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;

// External providers keep their handles over resource reloads and never free them.
final class OverlayTextures {
    private static final Map<Identifier, TextureResources> owned = new HashMap<>();

    static {
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            owned.values().forEach(TextureResources::close);
            owned.clear();
        });
    }

    static TextureResources upload(String name, NativeImage image, boolean smooth) {
        var filter = smooth ? FilterMode.LINEAR : FilterMode.NEAREST;
        var texture = TextureResources.from2dImage(() -> name, image,
                RenderSystem.getSamplerCache().getClampToEdge(filter));
        image.close();
        return texture;
    }

    static void register(TextureManager manager, Identifier id, TextureResources texture) {
        manager.registerProvider(id, new ExternalTextureProvider(texture));
        var previous = owned.put(id, texture);
        if (previous != null) previous.close();
    }
}
*///?}
