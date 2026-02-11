package defpackage;

import android.os.SystemClock;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rvd {
    public static final /* synthetic */ int a = 0;
    private static final double b = 1.0d / Math.pow(10.0d, 6.0d);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static double a(long j) {
        return (SystemClock.elapsedRealtimeNanos() - j) * b;
    }
}
