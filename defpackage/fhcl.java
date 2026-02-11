package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fhcl implements fhbn {
    final /* synthetic */ fdis a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhcl(fdis fdisVar) {
        this.a = fdisVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhbn
    public final void onFailure(fhbk fhbkVar, Throwable th) {
        this.a.w(fctl.a(th));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fhbn
    public final void onResponse(fhbk fhbkVar, fhdv fhdvVar) {
        this.a.w(fhdvVar);
    }
}
