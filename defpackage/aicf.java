package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aicf {
    public final fcsu a;
    private final cogw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aicf(fcsu fcsuVar, cogw cogwVar) {
        fcsuVar.getClass();
        cogwVar.getClass();
        this.a = fcsuVar;
        this.b = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Duration a(Duration duration) {
        Duration durationMinus = Duration.ofMillis(this.b.a()).minus(duration);
        durationMinus.getClass();
        return durationMinus;
    }
}
