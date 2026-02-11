package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcal implements fcap {
    public final fbng a;
    public Status b;
    final /* synthetic */ fcam c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcal(fcam fcamVar, fbng fbngVar) {
        this.c = fcamVar;
        this.a = fbngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcap
    public final void a(Status status, fcao fcaoVar, fbrg fbrgVar) {
        int i = fcsr.a;
        fcam fcamVar = this.c;
        fbol fbolVarB = fcamVar.b();
        if (status.getCode() == Status.Code.CANCELLED && fbolVarB != null && fbolVarB.g()) {
            status = fcamVar.f.b();
            fbrgVar = new fbrg();
        }
        fcamVar.c.execute(new fcaj(this, status, fbrgVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Status status) {
        this.b = status;
        this.c.h.c(status);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcap
    public final void c(fbrg fbrgVar) {
        int i = fcsr.a;
        this.c.c.execute(new fcah(this, fbrgVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmp
    public final void d(fcmo fcmoVar) {
        int i = fcsr.a;
        this.c.c.execute(new fcai(this, fcmoVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcmp
    public final void e() {
        fcam fcamVar = this.c;
        if (fcamVar.b.a.a()) {
            return;
        }
        int i = fcsr.a;
        fcamVar.c.execute(new fcak(this));
    }
}
