package org.riezki.nutrisports.shared.domain

import org.jetbrains.compose.resources.DrawableResource
import org.riezki.nutrisports.shared.Resources

/**
 * @author riezky maisyar
 */

enum class Country(
    val dialCode: Int,
    val code: String,
    val flag: DrawableResource
) {
    Serbia(
        dialCode = 381,
        code = "RS",
        flag = Resources.Flag.Serbia
    ),
    India(
        dialCode = 91,
        code = "IN",
        flag = Resources.Flag.India
    ),
    Usa(
        dialCode = 1,
        code = "US",
        flag = Resources.Flag.Usa
    ),
    Indonesia(
        dialCode = 62,
        code = "ID",
        flag = Resources.Flag.Usa
    )
}