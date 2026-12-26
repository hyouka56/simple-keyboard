/*
 * Copyright (C) 2012 The Android Open Source Project
 * Copyright (C) 2017 Raimondas Rimkus
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package rkr.simplekeyboard.inputmethod.latin.utils

import android.text.InputType
import android.view.inputmethod.EditorInfo

object InputTypeUtils {
    private const val WEB_TEXT_PASSWORD_INPUT_TYPE =
        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD
    private const val NUMBER_PASSWORD_INPUT_TYPE =
        InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_VARIATION_PASSWORD
    private const val TEXT_PASSWORD_INPUT_TYPE =
        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
    private const val TEXT_VISIBLE_PASSWORD_INPUT_TYPE =
        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
    private val SUPPRESSING_AUTO_SPACES_FIELD_VARIATION = intArrayOf(
        InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS,
        InputType.TYPE_TEXT_VARIATION_PASSWORD,
        InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD,
        InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD
    )
    const val IME_ACTION_CUSTOM_LABEL = EditorInfo.IME_MASK_ACTION + 1

    @JvmStatic
    fun isEmailVariation(variation: Int): Boolean =
        variation == InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS ||
            variation == InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS

    // Please refer to TextView.isPasswordInputType
    @JvmStatic
    fun isPasswordInputType(inputType: Int): Boolean {
        val masked = inputType and (InputType.TYPE_MASK_CLASS or InputType.TYPE_MASK_VARIATION)
        return masked == TEXT_PASSWORD_INPUT_TYPE ||
            masked == WEB_TEXT_PASSWORD_INPUT_TYPE ||
            masked == NUMBER_PASSWORD_INPUT_TYPE
    }

    // Please refer to TextView.isVisiblePasswordInputType
    @JvmStatic
    fun isVisiblePasswordInputType(inputType: Int): Boolean {
        val masked = inputType and (InputType.TYPE_MASK_CLASS or InputType.TYPE_MASK_VARIATION)
        return masked == TEXT_VISIBLE_PASSWORD_INPUT_TYPE
    }

    @JvmStatic
    fun isAutoSpaceFriendlyType(inputType: Int): Boolean {
        if (InputType.TYPE_CLASS_TEXT != (InputType.TYPE_MASK_CLASS and inputType)) return false
        val variation = InputType.TYPE_MASK_VARIATION and inputType
        return variation !in SUPPRESSING_AUTO_SPACES_FIELD_VARIATION
    }

    @JvmStatic
    fun getImeOptionsActionIdFromEditorInfo(editorInfo: EditorInfo): Int = when {
        (editorInfo.imeOptions and EditorInfo.IME_FLAG_NO_ENTER_ACTION) != 0 ->
            EditorInfo.IME_ACTION_NONE
        editorInfo.actionLabel != null -> IME_ACTION_CUSTOM_LABEL
        // This is different from editorInfo.actionId, hence "ImeOptionsActionId".
        else -> editorInfo.imeOptions and EditorInfo.IME_MASK_ACTION
    }
}
