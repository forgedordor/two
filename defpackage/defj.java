package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class defj implements defo, defh, defe, deey {
    public final defm a;
    private final Executor b;
    private final defv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public defj(Executor executor, defm defmVar, defv defvVar) {
        this.b = executor;
        this.a = defmVar;
        this.c = defvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.deey
    public final void a() {
        this.c.x();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.defo
    public final void c(defn defnVar) {
        this.b.execute(new defi(this, defnVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.defe
    public final void d(Exception exc) {
        this.c.u(exc);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.defh
    public final void e(Object obj) {
        this.c.v(obj);
    }
}
