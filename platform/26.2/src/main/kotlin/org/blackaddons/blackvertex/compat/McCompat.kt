package org.blackaddons.blackvertex.compat

import com.mojang.blaze3d.platform.NativeImage
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.rendertype.RenderSetup
import net.minecraft.client.renderer.texture.DynamicTexture
import net.minecraft.resources.Identifier

/** Registers [image] under [id], replacing (and closing) any previous texture there. Takes ownership of [image]. */
internal fun registerDynamicTexture(id: Identifier, image: NativeImage) {
    Minecraft.getInstance().textureManager.register(id, DynamicTexture({ id.toString() }, image))
}

/** A render setup for [pipeline], drawn outside the OIT stages. */
internal fun renderSetupBuilder(pipeline: RenderPipeline): RenderSetup.RenderSetupBuilder = RenderSetup.builder(pipeline)
