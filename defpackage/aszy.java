package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aszy implements aszw {
    final /* synthetic */ aszw a;
    final /* synthetic */ aszw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aszy(aszw aszwVar, aszw aszwVar2) {
        this.a = aszwVar;
        this.b = aszwVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Duration c(Duration duration, Duration duration2) {
        return duration.compareTo(duration2) < 0 ? duration : duration2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aszw
    public final Duration a() {
        return c(this.a.a(), this.b.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aszw
    public final Duration b() {
        return c(this.a.b(), this.b.b());
    }
}
