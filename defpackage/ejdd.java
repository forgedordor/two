package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejdd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0027 A[PHI: r5
      0x0027: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:9:0x0011, B:12:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ejde a(smo smoVar) {
        int i = smoVar.a;
        int i2 = 1;
        if (i == 2) {
            int i3 = smoVar.b;
            if (i3 != 4) {
                int i4 = 5;
                if (i3 == 5) {
                    i2 = 9;
                } else if (i3 == 7) {
                    i2 = i4;
                } else if (i3 != 9) {
                    i4 = 11;
                    if (i3 != 15) {
                        if (i3 == 11) {
                            i2 = 3;
                        } else if (i3 == 12) {
                        }
                    }
                } else {
                    i2 = 4;
                }
            } else {
                i2 = 2;
            }
            i = 2;
        }
        return new ejde(null, smoVar, i2, Integer.valueOf(i), Integer.valueOf(smoVar.b), 1);
    }
}
