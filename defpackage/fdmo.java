package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdmo extends fdlx {
    private final fdiu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdmo(fdiu fdiuVar) {
        this.a = fdiuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlx
    public final void a(Throwable th) {
        Object objE = e().E();
        boolean z = fdkb.a;
        if (objE instanceof fdjg) {
            this.a.w(fctl.a(((fdjg) objE).b));
        } else {
            this.a.w(fdmf.b(objE));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlx
    public final boolean b() {
        return false;
    }
}
