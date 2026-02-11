package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eihs implements Runnable {
    final /* synthetic */ eifp a;
    final /* synthetic */ Runnable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eihs(eifp eifpVar, Runnable runnable) {
        this.a = eifpVar;
        this.b = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Type inference failed for: r1v0, types: [eifn, eifp] */
    @Override // java.lang.Runnable
    public final void run() {
        eifn eifnVarH = eidc.h(eidc.b(), this.a);
        try {
            this.b.run();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
