package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class barr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a(Duration duration) {
        if (duration == null) {
            return 0L;
        }
        return duration.toMillis();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Duration b(long j) {
        return j == 0 ? Duration.ZERO : Duration.ofMillis(j);
    }
}
