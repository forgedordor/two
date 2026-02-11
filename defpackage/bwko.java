package defpackage;

import j$.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwko {
    private final fcsu a;
    private final Executor b;
    private Optional c = Optional.empty();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwko(fcsu fcsuVar, Executor executor) {
        this.a = fcsuVar;
        this.b = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final bwkq a() {
        return new bwkq(this.a, this.c, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(elss elssVar) {
        this.c = Optional.of(elssVar);
    }
}
