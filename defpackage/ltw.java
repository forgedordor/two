package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ltw {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float f;
    public final float g;
    public long h;
    private final lsz i;
    private final float j;
    private final float k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ltw(long j, long j2, long j3, lsz lszVar) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.i = lszVar;
        long jG = ltt.g(j, j2);
        long jG2 = ltt.g(j3, j2);
        float fB = ltt.b(jG);
        float fB2 = ltt.b(jG2);
        if (fB <= 0.0f || fB2 <= 0.0f) {
            this.d = csy.a(0.0f, 0.0f);
            this.e = csy.a(0.0f, 0.0f);
            this.f = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.g = 0.0f;
        } else {
            long jE = ltt.e(jG, fB);
            this.d = jE;
            long jE2 = ltt.e(jG2, fB2);
            this.e = jE2;
            float f = lszVar != null ? lszVar.b : 0.0f;
            this.f = f;
            this.j = lszVar != null ? lszVar.c : 0.0f;
            float fA = ltt.a(jE, jE2);
            this.k = fA;
            float f2 = lub.a;
            float fSqrt = (float) Math.sqrt(1.0f - (fA * fA));
            this.g = ((double) fSqrt) > 0.001d ? (f * (fA + 1.0f)) / fSqrt : 0.0f;
        }
        this.h = csy.a(0.0f, 0.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ltb c(float f, float f2, long j, long j2, long j3, long j4, long j5, float f3) {
        csy csyVar;
        long jF = ltt.f(ltt.g(j2, j));
        long jH = ltt.h(j, ltt.i(ltt.i(jF, f), 1.0f + f2));
        long jE = ltt.e(ltt.h(j3, j4), 2.0f);
        long jA = csy.a(lub.b(ltt.c(j3), ltt.c(jE), f2), lub.b(ltt.d(j3), ltt.d(jE), f2));
        long jH2 = ltt.h(j5, ltt.i(lub.c(ltt.c(jA) - ltt.c(j5), ltt.d(jA) - ltt.d(j5)), f3));
        long jD = lub.d(lub.d(ltt.g(jH2, j5)));
        float fA = ltt.a(jF, jD);
        if (Math.abs(fA) < 1.0E-4f) {
            csyVar = null;
        } else {
            float fA2 = ltt.a(ltt.g(jH2, j2), jD);
            if (Math.abs(fA) >= Math.abs(fA2) * 1.0E-4f) {
                csyVar = new csy(ltt.h(j2, ltt.i(jF, fA2 / fA)));
            }
        }
        long j6 = csyVar != null ? csyVar.a : j3;
        long jE2 = ltt.e(ltt.h(jH, ltt.i(j6, 2.0f)), 3.0f);
        return new ltb(new float[]{ltt.c(jH), ltt.d(jH), ltt.c(jE2), ltt.d(jE2), ltt.c(j6), ltt.d(j6), ltt.c(jH2), ltt.d(jH2)});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(float f) {
        if (f > b()) {
            return this.j;
        }
        float f2 = this.g;
        if (f <= f2) {
            return 0.0f;
        }
        return (this.j * (f - f2)) / (b() - f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float b() {
        return (this.j + 1.0f) * this.g;
    }
}
