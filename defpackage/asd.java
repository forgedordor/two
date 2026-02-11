package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class asd implements bpu {
    final /* synthetic */ asf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asd(asf asfVar) {
        this.a = asfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final void a(Throwable th) {
        bbs.d("ProcessingCaptureSession", "open session failed ", th);
        asf asfVar = this.a;
        asfVar.f();
        asfVar.p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
