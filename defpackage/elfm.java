package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class elfm extends elfo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elfm(Duration duration, double d, int i) {
        super(duration, d, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwf ejwfVar = new ejwf("exponentialBackoff");
        ejwfVar.g("firstDelayMs", this.b.toMillis());
        ejwfVar.d("multiplier", this.c);
        ejwfVar.f("tries", this.a);
        return ejwfVar.toString();
    }
}
