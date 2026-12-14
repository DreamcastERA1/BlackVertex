package org.blackaddons.blackvertex.compat

import com.mojang.blaze3d.platform.NativeImage
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.rendertype.RenderSetup
import net.minecraft.client.renderer.texture.ExternalTextureProvider
import net.minecraft.client.renderer.texture.TextureResources
import net.minecraft.resources.Identifier

/* ExternalTextureProvider never releases its texture, so the previous one per id is closed here. */
private val registered = HashMap<Identifier, TextureResources>()

/** Registers [image] under [id], replacing (and closing) any previous texture there. Takes ownership of [image]. */
internal fun registerDynamicTexture(id: Identifier, image: NativeImage) {
    val texture = image.use { TextureResources.from2dImage({ id.toString() }, it) }
    Minecraft.getInstance().textureManager.registerProvider(id, ExternalTextureProvider(texture))
    registered.put(id, texture)?.close()
}

/** A render setup for [pipeline], drawn outside the OIT stages. */
internal fun renderSetupBuilder(pipeline: RenderPipeline): RenderSetup.RenderSetupBuilder = RenderSetup.nonOitBuilder(pipeline)
