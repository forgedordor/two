package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiic implements Runnable {
    final /* synthetic */ fdci a;
    final /* synthetic */ eifn b;
    final /* synthetic */ Runnable c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiic(fdci fdciVar, eifn eifnVar, Runnable runnable) {
        this.a = fdciVar;
        this.b = eifnVar;
        this.c = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() {
        if (((eijh) this.a.a) != null) {
            throw null;
        }
        eifn eifnVar = this.b;
        Runnable runnable = this.c;
        eifn eifnVarH = eidc.h(eidc.b(), eifnVar);
        try {
            runnable.run();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "propagating=[" + this.c + "]";
    }
}
