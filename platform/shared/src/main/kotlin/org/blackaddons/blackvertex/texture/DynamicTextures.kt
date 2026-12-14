package org.blackaddons.blackvertex.texture

import com.mojang.blaze3d.platform.NativeImage
import net.minecraft.resources.Identifier
import org.blackaddons.blackvertex.compat.registerDynamicTexture

/**
 * Registers baked [NativeImage]s as textures that can be bound. An optional helper, not part of the render core. Call
 * it on the client thread once the game has started.
 */
object DynamicTextures {

    /**
     * Registers [image] under [id], replacing any previous texture there. Takes ownership of the image. Returns [id]
     * for convenience.
     */
    fun register(id: Identifier, image: NativeImage): Identifier {
        registerDynamicTexture(id, image)
        return id
    }
}
