package app.fyfix.patches.vneditor.premium

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import app.fyfix.patches.vneditor.shared.Constants.COMPATIBILITY_VN

/**
 * Adapted from Paresh-Maheshwari/paresh-patches (GPLv3).
 *
 * Everything gated behind the VN Pro entitlement is client-side checked
 * through the premium flag hooked below: premium filters, effects,
 * transitions, templates, fonts and stickers and graphics, custom LUT (.cube)
 * import, chroma key and mask tools, project folders, project/sharing
 * limits and export presets.
 *
 * The Pro tab and upgrade prompts are handled by [hideProUiPatch] so they
 * can be hidden without unlocking anything.
 *
 * Cloud-side features (AI credits, VN Cloud sync, account-bound purchases)
 * stay locked because they are verified server-side.
 */
@Suppress("unused")
val vnPremiumPatch = bytecodePatch(
    name = "Unlock VN Premium",
    description = "Spoofs the VN Pro entitlement check. Unlocks premium filters, effects, " +
        "transitions, templates, fonts and stickers, custom LUT import, chroma key and masks, " +
        "project folders, removes project and sharing limits, and unlocks export presets. " +
        "Server-side features (AI credits, cloud sync) stay locked.",
    default = true
) {
    compatibleWith(COMPATIBILITY_VN)

    execute {
        // Return true for isPremium — unlocks premium assets, project limits, export presets.
        IsPremiumFingerprint.method.addInstructions(0, """
            const/4 v0, 0x1
            return v0
        """)
    }
}
