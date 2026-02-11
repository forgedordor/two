package defpackage;

import j$.time.Duration;
import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class elfq implements Serializable {
    public static final Duration d = Duration.ofMillis(-1);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static elfq c(Duration duration, double d2, int i) {
        duration.getClass();
        return new elfm(duration, d2, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [elfo.b(int):boolean] */
    static /* bridge */ /* synthetic */ void d(int i) {
        ejwl.h(i >= 0, "%s (%s) must be >= 0", "tries", i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [elfo.<init>(j$.time.Duration, double, int):void] */
    static /* bridge */ /* synthetic */ void e(int i) {
        ejwl.h(i > 0, "%s (%s) must be > 0", "numAttempts", i);
    }

    public abstract Duration a(int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean b(int i) {
        return a(i).compareTo(Duration.ZERO) >= 0;
    }
}
