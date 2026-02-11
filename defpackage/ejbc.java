package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejbc extends eooi implements Runnable {
    public final eosa a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejbc(eosa eosaVar, ejbd ejbdVar) {
        this.a = eosaVar;
        eoqg eoqgVar = eoqg.a;
        eosaVar.b(ejbdVar, eoqgVar);
        eork.r(eosaVar, new ejbb(this), eoqgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }
}
