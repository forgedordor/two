package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class davn {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public davn(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x001d A[PHI: r1
      0x001d: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:5:0x0008, B:11:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(ctcj ctcjVar) {
        int iOrdinal = ctcjVar.ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            int i2 = 3;
            if (iOrdinal != 1) {
                i = 2;
                if (iOrdinal != 2) {
                    i = 5;
                    if (iOrdinal != 3) {
                        i2 = 4;
                        if (iOrdinal == 4) {
                            i = i2;
                        } else {
                            if (iOrdinal != 5) {
                                throw new fctg();
                            }
                            i = 6;
                        }
                    }
                }
            }
        }
        return i - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ctcj ctcjVar) {
        ctcjVar.getClass();
        Object objB = this.a.b();
        objB.getClass();
        auvw.k((fdjx) objB, null, null, new davm(this, ctcjVar, null), 3);
    }
}
