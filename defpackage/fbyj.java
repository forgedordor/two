package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbyj extends fchx {
    final /* synthetic */ fcmm a;
    final /* synthetic */ Status b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbyj(fcmm fcmmVar, Status status) {
        this.a = fcmmVar;
        this.b = status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fchx, defpackage.fcan
    public final void m(fcap fcapVar) {
        fcmm fcmmVar = this.a;
        fcmmVar.a();
        fcmmVar.n();
        fcapVar.a(this.b, fcao.PROCESSED, new fbrg());
    }
}
