package defpackage;

import j$.time.DateTimeException;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class akd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Instant a(long j) {
        try {
            return Instant.ofEpochMilli(j);
        } catch (DateTimeException unused) {
            return Instant.EPOCH;
        }
    }
}
