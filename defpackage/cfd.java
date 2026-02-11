package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cfd implements bpu {
    final /* synthetic */ cgh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfd(cgh cghVar) {
        this.a = cghVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final void a(Throwable th) {
        this.a.k(0, "Unable to acquire InputBuffer.", th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        cgh cghVar = this.a;
        cgl cglVar = (cgl) obj;
        cglVar.a(cghVar.f());
        cglVar.c();
        cglVar.c = true;
        cglVar.e();
        bqk.i(cglVar.b(), new cfc(this), cghVar.h);
    }
}
