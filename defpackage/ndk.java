package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ndk extends nec {
    private final long c;
    private final long d;
    private final long e;
    private final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ndk(mcl mclVar, long j, long j2) throws ndl {
        super(mclVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new ndl(2, j, j2);
        }
        boolean z = true;
        if (mclVar.b() != 1) {
            throw new ndl(0);
        }
        mck mckVarP = mclVar.p(0, new mck());
        long jMax = Math.max(0L, j);
        if (!mckVarP.k && jMax != 0 && !mckVarP.h) {
            throw new ndl(1);
        }
        long jMax2 = j2 == Long.MIN_VALUE ? mckVarP.m : Math.max(0L, j2);
        long j3 = mckVarP.m;
        if (j3 != -9223372036854775807L) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                jMax = jMax2;
            }
        }
        this.c = jMax;
        this.d = jMax2;
        this.e = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
        if (!mckVarP.i) {
            z = false;
        } else if (jMax2 != -9223372036854775807L) {
            long j4 = mckVarP.m;
            if (j4 == -9223372036854775807L || jMax2 != j4) {
            }
        }
        this.f = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nec, defpackage.mcl
    public final mcj d(int i, mcj mcjVar, boolean z) {
        this.b.d(0, mcjVar, z);
        long j = mcjVar.e - this.c;
        long j2 = this.e;
        mcjVar.n(mcjVar.a, mcjVar.b, j2 != -9223372036854775807L ? j2 - j : -9223372036854775807L, j);
        return mcjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nec, defpackage.mcl
    public final mck e(int i, mck mckVar, long j) {
        this.b.e(0, mckVar, 0L);
        long j2 = mckVar.p;
        long j3 = this.c;
        mckVar.p = j2 + j3;
        mckVar.m = this.e;
        mckVar.i = this.f;
        long j4 = mckVar.l;
        if (j4 != -9223372036854775807L) {
            long jMax = Math.max(j4, j3);
            mckVar.l = jMax;
            long j5 = this.d;
            if (j5 != -9223372036854775807L) {
                jMax = Math.min(jMax, j5);
            }
            mckVar.l = jMax;
            mckVar.l = jMax - j3;
        }
        String str = mgb.a;
        long j6 = mckVar.e;
        long jB = mgb.B(j3);
        if (j6 != -9223372036854775807L) {
            mckVar.e = j6 + jB;
        }
        long j7 = mckVar.f;
        if (j7 != -9223372036854775807L) {
            mckVar.f = j7 + jB;
        }
        return mckVar;
    }
}
