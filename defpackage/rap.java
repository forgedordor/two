package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class rap extends qzo {
    private final Object m;
    private qzt n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String.format("application/json; charset=%s", "utf-8");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rap(String str, qzt qztVar, qzs qzsVar) {
        super(str, qzsVar);
        this.m = new Object();
        this.n = qztVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qzo
    public final void e() {
        super.e();
        synchronized (this.m) {
            this.n = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qzo
    protected final void f(Object obj) {
        qzt qztVar;
        synchronized (this.m) {
            qztVar = this.n;
        }
        if (qztVar != null) {
            qztVar.a(obj);
        }
    }
}
