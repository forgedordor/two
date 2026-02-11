package defpackage;

import j$.time.Instant;
import java.math.RoundingMode;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eonw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Instant.ofEpochMilli(Long.MAX_VALUE);
        Instant.ofEpochMilli(Long.MIN_VALUE);
        b(Long.MAX_VALUE);
        b(Long.MIN_VALUE);
        c(Long.MAX_VALUE);
        c(Long.MIN_VALUE);
        Instant.MIN.getEpochSecond();
        Instant.MAX.getEpochSecond();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a(Instant instant) {
        return instant.getEpochSecond() < -9223372036854L ? eolp.b(eolp.c(instant.getEpochSecond() + 1, 1000000L), (instant.getNano() / 1000) - 1000000) : eolp.b(eolp.c(instant.getEpochSecond(), 1000000L), instant.getNano() / 1000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Instant b(long j) {
        return Instant.ofEpochSecond(eolp.e(j, 1000000L, RoundingMode.FLOOR), eolp.a(j, 1000000) * 1000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(long j) {
        Instant.ofEpochSecond(eolp.e(j, 1000000000L, RoundingMode.FLOOR), eolp.a(j, 1000000000));
    }
}
