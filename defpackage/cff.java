package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cff {
    final /* synthetic */ akv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cff(akv akvVar) {
        this.a = akvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        return ((Long) this.a.a(Long.valueOf(TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos())))).longValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b() {
        return ((Long) this.a.a(Long.valueOf(TimeUnit.NANOSECONDS.toMicros(System.nanoTime())))).longValue();
    }
}
