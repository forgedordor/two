package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class clx implements lun {
    final /* synthetic */ cly a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clx(cly clyVar) {
        this.a = clyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void c(lvj lvjVar) {
        this.a.a.e(lva.ON_PAUSE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void d(lvj lvjVar) {
        this.a.a.e(lva.ON_RESUME);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void f(lvj lvjVar) {
        this.a.a.e(lva.ON_STOP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void fh(lvj lvjVar) {
        this.a.a.e(lva.ON_DESTROY);
        lvjVar.P().d(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void gF(lvj lvjVar) {
        this.a.a.e(lva.ON_CREATE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lun
    public final void gG(lvj lvjVar) {
        this.a.a.e(lva.ON_START);
    }
}
