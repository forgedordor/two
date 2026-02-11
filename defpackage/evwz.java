package defpackage;

import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evwz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static evrj a(Duration duration) {
        return evwy.g(duration.getSeconds(), duration.getNano());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static evvp b(Instant instant) {
        return evxc.f(instant.getEpochSecond(), instant.getNano());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Duration c(evrj evrjVar) {
        return Duration.ofSeconds(evwy.g(evrjVar.b, evrjVar.c).b, r4.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Instant d(evvp evvpVar) {
        return Instant.ofEpochSecond(evxc.f(evvpVar.b, evvpVar.c).b, r4.c);
    }
}
