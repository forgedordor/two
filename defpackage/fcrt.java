package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcrt extends fcrs {
    private final fcsf a;
    private final fcrq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcrt(fcsf fcsfVar, fcrq fcrqVar) {
        this.a = fcsfVar;
        this.b = fcrqVar;
        if (fcsfVar instanceof fcrx) {
            ((fcrx) fcsfVar).d(fcrqVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void a(Status status, fbrg fbrgVar) {
        if (status.f()) {
            this.a.a();
        } else {
            this.a.b(new fbtf(status, fbrgVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbng
    public final void c(Object obj) {
        this.a.c(obj);
        this.b.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrs
    public final void e() {
        this.b.e();
    }

    @Override // defpackage.fbng
    public final void d() {
    }

    @Override // defpackage.fbng
    public final void b(fbrg fbrgVar) {
    }
}
