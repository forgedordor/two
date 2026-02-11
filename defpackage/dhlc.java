package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhlc {
    public static dhlc a;
    private final Context b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhlc(Context context) {
        this.b = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dhlc a() {
        dhlc dhlcVar = a;
        if (dhlcVar != null) {
            return dhlcVar;
        }
        throw new IllegalStateException("WakeLockThreadFactory was not initialized");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Thread b(String str, Runnable runnable, long j) {
        return new dhlb(str, this.b, runnable, j);
    }
}
