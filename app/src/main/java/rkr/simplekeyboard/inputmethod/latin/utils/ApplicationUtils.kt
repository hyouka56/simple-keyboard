/*
 * Copyright (C) 2013 The Android Open Source Project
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

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager.NameNotFoundException
import android.os.Build
import android.util.Log

object ApplicationUtils {
    private const val TAG = "ApplicationUtils"

    @JvmStatic
    fun getActivityTitleResId(context: Context, cls: Class<out Activity>): Int {
        val cn = ComponentName(context, cls)
        return try {
            context.packageManager.getActivityInfo(cn, 0).labelRes
        } catch (e: NameNotFoundException) {
            Log.e(TAG, "Failed to get settings activity title res id.", e)
            0
        }
    }

    /** Returns the application's PackageInfo.versionName. */
    @JvmStatic
    fun getVersionName(context: Context?): String {
        if (context == null) return ""
        return try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: ""
        } catch (e: NameNotFoundException) {
            Log.e(TAG, "Could not find version info.", e)
            ""
        }
    }

    /** Returns the application's PackageInfo.versionCode. */
    @JvmStatic
    fun getVersionCode(context: Context?): Long {
        if (context == null) return 0
        return try {
            val info = context.packageManager.getPackageInfo(context.packageName, 0)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                info.longVersionCode
            } else {
                getLegacyVersionCode(info)
            }
        } catch (e: NameNotFoundException) {
            Log.e(TAG, "Could not find version info.", e)
            0
        }
    }

    // PackageInfo.getLongVersionCode() is unavailable before Android 9 (API 28).
    @Suppress("DEPRECATION")
    private fun getLegacyVersionCode(info: PackageInfo): Long = info.versionCode.toLong()
}
