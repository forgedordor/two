package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class aoi extends bhr {
    final /* synthetic */ kog a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aoi(kog kogVar) {
        this.a = kogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void a(int i) {
        this.a.c(new bbg("Capture request is cancelled because camera is closed", null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void b(int i, bib bibVar) {
        this.a.b(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void c(int i, bhv bhvVar) {
        "ERROR".toString();
        this.a.c(new bbg("Capture request failed with reason ERROR", null));
    }
}
