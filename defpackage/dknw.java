package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dknw implements koa {
    private final int a;
    private final int b;
    private final int c;
    private final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dknw(int i, int i2, int i3, int i4) {
        this.d = i;
        this.a = i2;
        this.b = i3;
        this.c = i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025 A[PHI: r0
      0x0025: PHI (r0v4 int) = (r0v3 int), (r0v2 int) binds: [B:14:0x0022, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.koa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a(kjd kjdVar, long j, kji kjiVar, long j2) {
        kjiVar.getClass();
        kji kjiVar2 = kji.a;
        int i = kjiVar == kjiVar2 ? 1 : -1;
        int i2 = this.d - 1;
        int i3 = i * this.c;
        if (i2 == 0) {
            i3 = -i3;
            if (kjiVar != kjiVar2) {
            }
        } else if (i2 == 2) {
            i3 = -(((int) (j2 >> 32)) / 2);
        } else if (kjiVar == kjiVar2) {
            i3 -= (int) (j2 >> 32);
        }
        return (Math.max(kjdVar.c + this.a, this.b - r7) & 4294967295L) | ((kjdVar.b + i3) << 32);
    }
}
