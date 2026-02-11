package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cac implements bll {
    private bin a;
    private boolean b = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cac(bin binVar) {
        this.a = binVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        bin binVar = this.a;
        if (binVar == null) {
            bbs.a("VideoCapture", "SourceStreamRequirementObserver#isSourceStreamRequired: Received new data despite being closed already");
        } else if (z) {
            binVar.x();
        } else {
            binVar.u();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bll
    public final void a(Throwable th) {
        bbs.g("VideoCapture", "SourceStreamRequirementObserver#onError", th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bll
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        lcg.d(box.d(), "SourceStreamRequirementObserver can be updated from main thread only");
        d(Boolean.TRUE.equals((Boolean) obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        lcg.d(box.d(), "SourceStreamRequirementObserver can be closed from main thread only");
        bbs.a("VideoCapture", "SourceStreamRequirementObserver#close: mIsSourceStreamRequired = " + this.b);
        if (this.a == null) {
            bbs.a("VideoCapture", "SourceStreamRequirementObserver#close: Already closed!");
        } else {
            d(false);
            this.a = null;
        }
    }
}
