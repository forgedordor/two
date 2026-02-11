package androidx.camera.core.impl.utils;

import android.view.Surface;

/* compiled from: PG */
/* loaded from: classes.dex */
public class SurfaceUtil {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        System.loadLibrary("surface_util_jni");
    }

    public static native int[] nativeGetSurfaceInfo(Surface surface);
}
