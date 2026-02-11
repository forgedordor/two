package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qec {
    public final qcu a;
    private final qmg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qec(qcu qcuVar, qmg qmgVar) {
        qcuVar.getClass();
        qmgVar.getClass();
        this.a = qcuVar;
        this.b = qmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void a(qda qdaVar) {
        b(qdaVar, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final qda qdaVar, final qcd qcdVar) {
        this.b.a(new Runnable() { // from class: qeb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.a.g(qdaVar, qcdVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(qda qdaVar, int i) {
        this.b.a(new qlu(this.a, qdaVar, false, i));
    }
}
