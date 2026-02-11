package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eihw implements Runnable {
    final /* synthetic */ eifn a;
    final /* synthetic */ Runnable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eihw(eifn eifnVar, Runnable runnable) {
        this.a = eifnVar;
        this.b = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() {
        eifn eifnVarI = eidc.i(eidc.b(), this.a);
        try {
            this.b.run();
        } finally {
        }
    }
}
