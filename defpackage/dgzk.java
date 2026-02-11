package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgzk implements dgvo {
    final /* synthetic */ dgzn a;
    private final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgzk(dgzn dgznVar, String str) {
        this.a = dgznVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void a(dgvm dgvmVar) {
        dhja.d(dgzn.B, "Reference accepted", new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void c(dgvm dgvmVar, dgvn dgvnVar) {
        dhja.d(dgzn.B, "Reference delivery failed", new Object[0]);
        this.a.aK(this.b, new dgzc(dgvnVar.a, dgvnVar.getMessage()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void d(dgvm dgvmVar, int i, String str) {
        dhja.d(dgzn.B, "Reference delivery failed", new Object[0]);
        this.a.aK(this.b, new dgzc(i, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void e() {
        dhja.d(dgzn.B, "ConferenceInvitationListener.referenceNotify", new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgvo
    public final void f() {
        dhja.d(dgzn.B, "ConferenceInvitationListener.referenceTerminated", new Object[0]);
    }
}
