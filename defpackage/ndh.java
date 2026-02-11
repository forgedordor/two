package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ndh implements ngc {
    public final ngc a;
    public boolean b;
    final /* synthetic */ ndi c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ndh(ndi ndiVar, ngc ngcVar) {
        this.c = ndiVar;
        this.a = ngcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    @Override // defpackage.ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(msa msaVar, mix mixVar, int i) {
        ndi ndiVar = this.c;
        if (ndiVar.p()) {
            return -3;
        }
        if (this.b) {
            mixVar.a = 4;
            return -4;
        }
        long jC = ndiVar.c();
        int iA = this.a.a(msaVar, mixVar, i);
        if (iA != -5) {
            long j = ndiVar.c;
            if (j == Long.MIN_VALUE || ((iA != -4 || mixVar.f < j) && !(iA == -3 && jC == Long.MIN_VALUE && !mixVar.e))) {
                return iA;
            }
            mixVar.eP();
            mixVar.a = 4;
            this.b = true;
            return -4;
        }
        mau mauVar = msaVar.b;
        mee.f(mauVar);
        int i2 = mauVar.J;
        if (i2 != 0) {
            if (ndiVar.b != 0) {
                i2 = 0;
            }
            int i3 = ndiVar.c == Long.MIN_VALUE ? mauVar.K : 0;
            mat matVar = new mat(mauVar);
            matVar.H = i2;
            matVar.I = i3;
            msaVar.b = new mau(matVar);
        } else if (mauVar.K != 0) {
            i2 = 0;
            if (ndiVar.b != 0) {
            }
            if (ndiVar.c == Long.MIN_VALUE) {
            }
            mat matVar2 = new mat(mauVar);
            matVar2.H = i2;
            matVar2.I = i3;
            msaVar.b = new mau(matVar2);
        }
        return -5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngc
    public final int b(long j) {
        if (this.c.p()) {
            return -3;
        }
        return this.a.b(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngc
    public final void c() {
        this.a.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ngc
    public final boolean d() {
        return !this.c.p() && this.a.d();
    }
}
