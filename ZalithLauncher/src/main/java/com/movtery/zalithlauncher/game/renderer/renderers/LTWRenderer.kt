/*
 * This file is part of Zaiithlauncher.
 *
 * Zaiithlauncher is free software: you can redistribute it and/or modify it under the terms of the GNU
 * General Public License as published by the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Zaiithlauncher is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without
 * even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 * General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with this program.  If not, see
 * <https://www.gnu.org/licenses/gpl-3.0.txt>.
 */

package com.movtery.zalithlauncher.game.renderer.renderers

import com.movtery.zalithlauncher.game.renderer.RendererInterface

object LTWRenderer : RendererInterface {
    override fun getRendererId(): String = "ltw_angle_vulkan"

    override fun getUniqueIdentifier(): String = "ltw-angle-vulkan-renderer-001"

    override fun getRendererName(): String = "LTW (ANGLE/Vulkan)"

    override fun getRendererSummary(): String = "Large Thin Wrapper with ANGLE Vulkan backend"

    override fun getMinMCVersion(): String? = null
    override fun getMaxMCVersion(): String? = null

    override fun getRendererEnv(): Lazy<Map<String, String>> = lazy {
        mapOf(
            "LIBGL_GLES" to "libGLESv2_angle.so",  // Signal to launcher to load ANGLE
            "LTW_ANGLE" to "1"                      // LTW detect ANGLE mode
        )
    }

    override fun getDlopenLibrary(): Lazy<List<String>> = lazy {
        listOf(
            "libEGL_angle.so",
            "libGLESv2_angle.so"
        )
    }

    override fun getRendererLibrary(): String = "libltw.so"

    override fun getRendererEGL(): String = "libEGL_angle.so"
}
