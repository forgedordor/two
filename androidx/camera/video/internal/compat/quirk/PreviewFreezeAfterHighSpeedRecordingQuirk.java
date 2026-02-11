package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import defpackage.bls;
import defpackage.fdgn;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class PreviewFreezeAfterHighSpeedRecordingQuirk implements bls {
    public static final PreviewFreezeAfterHighSpeedRecordingQuirk a = new PreviewFreezeAfterHighSpeedRecordingQuirk();
    public static final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    static {
        boolean z;
        if (fdgn.j(Build.BRAND, "google", true)) {
            String str = Build.MODEL;
            str.getClass();
            z = fdgn.l(str, "Pixel", true);
        }
        b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private PreviewFreezeAfterHighSpeedRecordingQuirk() {
    }
}
