package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcdh extends fchx {
    private boolean a;
    private final Status b;
    private final fcao d;
    private final fbnm[] e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcdh(Status status, fcao fcaoVar, fbnm[] fbnmVarArr) {
        ejwl.b(!status.f(), "error must not be OK");
        this.b = status;
        this.d = fcaoVar;
        this.e = fbnmVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fchx, defpackage.fcan
    public final void b(fceg fcegVar) {
        fcegVar.b("error", this.b);
        fcegVar.b("progress", this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fchx, defpackage.fcan
    public final void m(fcap fcapVar) {
        ejwl.m(!this.a, "already started");
        this.a = true;
        int i = 0;
        while (true) {
            fbnm[] fbnmVarArr = this.e;
            if (i >= fbnmVarArr.length) {
                fcapVar.a(this.b, this.d, new fbrg());
                return;
            } else {
                fbnmVarArr[i].e();
                i++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fcdh(Status status, fbnm[] fbnmVarArr) {
        this(status, fcao.PROCESSED, fbnmVarArr);
    }
}
