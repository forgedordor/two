package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fmd implements fjz {
    private final boolean a;
    private final int b;
    private final int c;
    private final fil d;
    private final fij e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fmd(boolean z, int i, int i2, fil filVar, fij fijVar) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = filVar;
        this.e = fijVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int b() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int c() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // defpackage.fjz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ctu d(fil filVar) {
        boolean z = filVar.c;
        if (!z) {
            if (filVar.a.a <= filVar.b.a) {
                if (z) {
                    if (filVar.a.a <= filVar.b.a) {
                        filVar = fil.a(filVar, null, null, !z, 3);
                    }
                }
            }
        }
        return ctv.b(this.e.a, filVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij e() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij f() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij g() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fij i() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final fil j() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final boolean l() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final boolean m(fjz fjzVar) {
        if (this.d == null || fjzVar == null || !(fjzVar instanceof fmd)) {
            return true;
        }
        fmd fmdVar = (fmd) fjzVar;
        return (this.b == fmdVar.b && this.c == fmdVar.c && this.a == fmdVar.a && !this.e.e(fmdVar.e)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fjz
    public final int o() {
        int i = this.b;
        int i2 = this.c;
        if (i < i2) {
            return 2;
        }
        if (i > i2) {
            return 1;
        }
        return this.e.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.a + ", crossed=" + ((Object) fhz.a(o())) + ", info=\n\t" + this.e + ')';
    }

    @Override // defpackage.fjz
    public final void k(fdap fdapVar) {
    }
}
