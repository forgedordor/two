package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import defpackage.bls;

/* compiled from: PG */
/* loaded from: classes.dex */
public class SizeCannotEncodeVideoQuirk implements bls {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean a() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }
}
