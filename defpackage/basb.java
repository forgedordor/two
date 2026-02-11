package defpackage;

import j$.time.Instant;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class basb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a(Optional optional) {
        if (optional.isEmpty()) {
            return -1L;
        }
        return ((Instant) optional.get()).toEpochMilli();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional b(long j) {
        return j <= -1 ? Optional.empty() : Optional.of(Instant.ofEpochMilli(j));
    }
}
