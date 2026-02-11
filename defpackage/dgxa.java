package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgxa {
    public static final long a = TimeUnit.MINUTES.toMillis(1);
    public final long b;
    public final long c = SystemClock.elapsedRealtime();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgxa(long j) {
        this.b = j;
    }
}
