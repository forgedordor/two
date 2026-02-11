package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class arj extends bhr {
    final /* synthetic */ kog a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public arj(kog kogVar) {
        this.a = kogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void a(int i) {
        this.a.c(new ayw("Camera is closed"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void b(int i, bib bibVar) {
        bbs.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
        this.a.b(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void c(int i, bhv bhvVar) {
        this.a.c(new bim());
    }
}
