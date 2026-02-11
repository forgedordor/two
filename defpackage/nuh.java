package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nuh {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    private final mfr g = new mfr(255);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(nns nnsVar, boolean z) throws mby {
        a();
        mfr mfrVar = this.g;
        mfrVar.G(27);
        if (nnv.e(nnsVar, mfrVar.a, 27, z) && mfrVar.r() == 1332176723) {
            if (mfrVar.j() != 0) {
                if (z) {
                    return false;
                }
                throw new mby("unsupported bit stream revision", null, false, 1);
            }
            this.a = mfrVar.j();
            this.b = mfrVar.o();
            mfrVar.p();
            mfrVar.p();
            mfrVar.p();
            int iJ = mfrVar.j();
            this.c = iJ;
            this.d = iJ + 27;
            mfrVar.G(iJ);
            if (nnv.e(nnsVar, mfrVar.a, this.c, z)) {
                for (int i = 0; i < this.c; i++) {
                    int[] iArr = this.f;
                    int iJ2 = mfrVar.j();
                    iArr[i] = iJ2;
                    this.e += iJ2;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(nns nnsVar) {
        return d(nnsVar, -1L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r12 == (-1)) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r0.b >= r12) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r11.c(1) != (-1)) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(nns nnsVar, long j) {
        nni nniVar = (nni) nnsVar;
        mee.a(nniVar.b == nnsVar.e());
        mfr mfrVar = this.g;
        mfrVar.G(4);
        while (true) {
            if ((j != -1 && nniVar.b + 4 >= j) || !nnv.e(nnsVar, mfrVar.a, 4, true)) {
                break;
            }
            mfrVar.K(0);
            if (mfrVar.r() == 1332176723) {
                nnsVar.k();
                return true;
            }
            nnsVar.l(1);
        }
    }
}
