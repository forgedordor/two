package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qdf implements qdd {
    private final qdd a;
    private final Object b = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qdf(qdd qddVar) {
        this.a = qddVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qdd
    public final qda a(qiw qiwVar) {
        qda qdaVarA;
        synchronized (this.b) {
            qdaVarA = this.a.a(qiwVar);
        }
        return qdaVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qdd
    public final qda b(qiw qiwVar) {
        qda qdaVarB;
        synchronized (this.b) {
            qdaVarB = this.a.b(qiwVar);
        }
        return qdaVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qdd
    public final /* synthetic */ qda c(qjn qjnVar) {
        return qdb.a(this, qjnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qdd
    public final List d(String str) {
        List listD;
        str.getClass();
        synchronized (this.b) {
            listD = this.a.d(str);
        }
        return listD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qdd
    public final boolean e(qiw qiwVar) {
        boolean zE;
        synchronized (this.b) {
            zE = this.a.e(qiwVar);
        }
        return zE;
    }
}
