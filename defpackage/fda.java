package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fda {
    public final jyi a;
    public ivy b = null;
    public ivy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fda(jyi jyiVar, ivy ivyVar) {
        this.a = jyiVar;
        this.c = ivyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long f(long j) {
        ihu ihuVarO;
        ivy ivyVar = this.b;
        if (ivyVar == null) {
            ihuVarO = ihu.a;
        } else {
            if (ivyVar.u()) {
                ivy ivyVar2 = this.c;
                ihuVarO = ivyVar2 != null ? ivyVar2.o(ivyVar, true) : null;
            } else {
                ihuVarO = ihu.a;
            }
            if (ihuVarO == null) {
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = ihuVarO.b;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            fIntBitsToFloat2 = ihuVarO.d;
            if (Float.intBitsToFloat(i) <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        float fIntBitsToFloat3 = ihuVarO.c;
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= fIntBitsToFloat3) {
            fIntBitsToFloat3 = ihuVarO.e;
            if (Float.intBitsToFloat(i2) <= fIntBitsToFloat3) {
                fIntBitsToFloat3 = Float.intBitsToFloat(i2);
            }
        }
        return (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(long j, boolean z) {
        if (z) {
            j = f(j);
        }
        return this.a.k(b(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b(long j) {
        ivy ivyVar;
        ivy ivyVar2 = this.b;
        if (ivyVar2 == null) {
            return j;
        }
        if (true != ivyVar2.u()) {
            ivyVar2 = null;
        }
        if (ivyVar2 == null || (ivyVar = this.c) == null) {
            return j;
        }
        ivy ivyVar3 = true == ivyVar.u() ? ivyVar : null;
        return ivyVar3 != null ? ivyVar2.h(ivyVar3, j) : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long c(long j) {
        ivy ivyVar;
        ivy ivyVar2 = this.b;
        if (ivyVar2 == null) {
            return j;
        }
        if (true != ivyVar2.u()) {
            ivyVar2 = null;
        }
        if (ivyVar2 == null || (ivyVar = this.c) == null) {
            return j;
        }
        ivy ivyVar3 = true == ivyVar.u() ? ivyVar : null;
        return ivyVar3 != null ? ivyVar3.h(ivyVar2, j) : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(long j) {
        long jB = b(f(j));
        jyi jyiVar = this.a;
        int i = jyiVar.i(Float.intBitsToFloat((int) (4294967295L & jB)));
        int i2 = (int) (jB >> 32);
        return Float.intBitsToFloat(i2) >= jyiVar.c(i) && Float.intBitsToFloat(i2) <= jyiVar.d(i);
    }
}
