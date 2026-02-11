package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwkr {
    private final fcsu a;
    private final Executor b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwkr(fcsu fcsuVar, eosc eoscVar) {
        this.a = fcsuVar;
        this.b = new eoss(eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final bwko a() {
        return new bwko(this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bwkq b() {
        return a().a();
    }
}
