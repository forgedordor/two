package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgdc {
    private static final String a = "fgdc";
    private static fgdb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private fgdc() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0012, B:14:0x0018, B:16:0x0024, B:19:0x002d, B:20:0x0034, B:22:0x0038, B:23:0x003f, B:24:0x0041), top: B:29:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038 A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0012, B:14:0x0018, B:16:0x0024, B:19:0x002d, B:20:0x0034, B:22:0x0038, B:23:0x003f, B:24:0x0041), top: B:29:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fgdb a(Context context, fgcy fgcyVar) {
        fgdb fgdbVar;
        synchronized (fgdc.class) {
            if (b != null || Build.VERSION.SDK_INT < 30) {
                if (b == null) {
                    b = new fgge();
                }
                fgdbVar = b;
            } else {
                boolean z = true;
                if (fgcyVar != fgcy.CRONET_SOURCE_PLATFORM && fgcyVar != fgcy.CRONET_SOURCE_PLAY_SERVICES) {
                    z = false;
                }
                if (fgdd.a(context).getBoolean("android.net.http.EnableTelemetry", z)) {
                    try {
                        b = new fggu();
                    } catch (Exception e) {
                        Log.e(a, "Exception creating an instance of CronetLoggerImpl", e);
                    }
                    if (b == null) {
                    }
                    fgdbVar = b;
                }
            }
        }
        return fgdbVar;
    }
}
