/*
 * SPDX-FileCopyrightText: 2026 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settings.display;

import android.content.Context;
import android.os.Build;
import android.os.SystemProperties;
import android.util.Log;

import com.android.settings.R;
import com.android.settings.core.TogglePreferenceController;

public class AlwaysPalmRejectionPreferenceController extends TogglePreferenceController {
    private static final String TAG = "AlwaysPalmRejection";
    private static final String PROPERTY = "persist.sys.gts9uwifi.always_palm_rejection";

    public AlwaysPalmRejectionPreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public int getAvailabilityStatus() {
        return "gts9uwifi".equals(Build.DEVICE) ? AVAILABLE : UNSUPPORTED_ON_DEVICE;
    }

    @Override
    public boolean isChecked() {
        return SystemProperties.getBoolean(PROPERTY, false);
    }

    @Override
    public boolean setChecked(boolean isChecked) {
        try {
            SystemProperties.set(PROPERTY, isChecked ? "1" : "0");
            return true;
        } catch (RuntimeException e) {
            Log.e(TAG, "Failed to update palm rejection", e);
            return false;
        }
    }

    @Override
    public int getSliceHighlightMenuRes() {
        return R.string.menu_key_display;
    }
}
