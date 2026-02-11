package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cukd implements crmf {
    final /* synthetic */ cukf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cukd(cukf cukfVar) {
        this.a = cukfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crmf
    public final void a() {
        cukf.o.r("RECEIVE_WAP_PUSH permission denied");
        ((cmwd) this.a.A.b()).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crmf
    public final void b() {
        cukf.o.m("RECEIVE_WAP_PUSH permission granted");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crmf
    public final /* synthetic */ boolean c() {
        return true;
    }
}
