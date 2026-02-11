package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ipo extends ipk {
    public final ioe a;
    public String b;
    public boolean c;
    public fdae d;
    public final hox e;
    public final hox f;
    public float g;
    public float h;
    private final ioa i;
    private ijf j;
    private long k;
    private final fdap l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ipo(ioe ioeVar) {
        this.a = ioeVar;
        ioeVar.e = new ipl(this);
        this.b = "";
        this.c = true;
        this.i = new ioa();
        this.d = ipn.a;
        hsi hsiVar = hsi.a;
        this.e = new hpl(null, hsiVar);
        this.f = new hpl(new ihz(0L), hsiVar);
        this.k = 9205357640488583168L;
        this.g = 1.0f;
        this.h = 1.0f;
        this.l = new ipm(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ipk
    public final void b(imz imzVar) {
        g(imzVar, 1.0f, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long c() {
        return ((ihz) this.f.a()).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ijf d() {
        return (ijf) this.e.a();
    }

    /* JADX DEBUG: Class process forced to load method for inline: ijr.a(int, int, int):ijp */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(imz imzVar, float f, ijf ijfVar) {
        ijf ijfVarD;
        ioe ioeVar = this.a;
        int i = (ioeVar.a && ioeVar.b != 16 && ipr.a(d()) && ipr.a(ijfVar)) ? 1 : 0;
        if (this.c || !ihz.f(this.k, imzVar.b())) {
            this.j = ijq.b(i, 1) ? new iit(ioeVar.b, 5) : null;
            this.g = Float.intBitsToFloat((int) (imzVar.b() >> 32)) / Float.intBitsToFloat((int) (c() >> 32));
            this.h = Float.intBitsToFloat((int) (imzVar.b() & 4294967295L)) / Float.intBitsToFloat((int) (c() & 4294967295L));
            ioa ioaVar = this.i;
            float fCeil = (float) Math.ceil(Float.intBitsToFloat((int) (imzVar.b() >> 32)));
            float fCeil2 = (float) Math.ceil(Float.intBitsToFloat((int) (imzVar.b() & 4294967295L)));
            kji kjiVarQ = imzVar.q();
            fdap fdapVar = this.l;
            long j = (((int) fCeil) << 32) | (((int) fCeil2) & 4294967295L);
            int i2 = (int) (j >> 32);
            int i3 = (int) (4294967295L & j);
            ijp ijpVarA = ioaVar.a;
            ijb ijbVarB = ioaVar.b;
            if (ijpVarA == null || ijbVarB == null || i2 > ijpVarA.c() || i3 > ijpVarA.b() || !ijq.b(ioaVar.d, i)) {
                ijpVarA = ijr.a(i2, i3, i);
                ijbVarB = iid.b(ijpVarA);
                ioaVar.a = ijpVarA;
                ioaVar.b = ijbVarB;
                ioaVar.d = i;
            }
            ioaVar.c = j;
            imu imuVar = ioaVar.e;
            long jD = kjh.d(j);
            ims imsVar = imuVar.a;
            kio kioVar = imsVar.a;
            kji kjiVar = imsVar.b;
            ijb ijbVar = imsVar.c;
            long j2 = imsVar.d;
            imsVar.a = imzVar;
            imsVar.b = kjiVarQ;
            imsVar.c = ijbVarB;
            imsVar.d = jD;
            ijbVarB.l();
            imuVar.r(ije.a, 0L, (126 & 4) != 0 ? imy.c(imuVar.b(), 0L) : 0L, (126 & 8) != 0 ? 1.0f : 0.0f, (126 & 16) != 0 ? inc.a : null, (126 & 32) != 0 ? null : null, (126 & 64) != 0 ? 3 : 0);
            fdapVar.invoke(imuVar);
            ijbVarB.j();
            imsVar.a = kioVar;
            imsVar.b = kjiVar;
            imsVar.c = ijbVar;
            imsVar.d = j2;
            ijpVarA.d();
            this.c = false;
            this.k = imzVar.b();
        } else {
            ijp ijpVar = this.i.a;
            if (!ijq.b(i, ijpVar != null ? ijpVar.a() : 0)) {
            }
        }
        if (ijfVar != null) {
            ijfVarD = ijfVar;
        } else {
            ijfVarD = d() != null ? d() : this.j;
        }
        ioa ioaVar2 = this.i;
        ijp ijpVar2 = ioaVar2.a;
        if (ijpVar2 == null) {
            itw.d("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        imy.k(imzVar, ijpVar2, ioaVar2.c, 0L, f, ijfVarD, 0, 858);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Params: \tname: " + this.b + "\n\tviewportWidth: " + Float.intBitsToFloat((int) (c() >> 32)) + "\n\tviewportHeight: " + Float.intBitsToFloat((int) (c() & 4294967295L)) + "\n";
    }
}
