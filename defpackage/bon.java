package defpackage;

import android.os.Handler;
import android.os.Looper;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bon {
    private static volatile Handler a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private bon() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Handler a() {
        if (a == null) {
            synchronized (bon.class) {
                if (a == null) {
                    a = laf.a(Looper.getMainLooper());
                }
            }
        }
        return a;
    }
}
