package com.google.mediapipe.framework;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AndroidAssetUtil {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void a(Context context) {
        nativeInitializeAssetManager(context, context.getCacheDir().getAbsolutePath());
    }

    private static native boolean nativeInitializeAssetManager(Context context, String str);
}
