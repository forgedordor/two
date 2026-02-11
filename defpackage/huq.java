package defpackage;

/* compiled from: PG */
@fdac
/* loaded from: classes.dex */
public final class huq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(cuz cuzVar, Object obj, Object obj2) {
        int iA = cuzVar.a(obj);
        boolean z = iA < 0;
        Object obj3 = z ? null : cuzVar.c[iA];
        if (obj3 != null) {
            if (obj3 instanceof cva) {
                ((cva) obj3).g(obj2);
            } else if (obj3 != obj2) {
                cva cvaVar = new cva((byte[]) null);
                cvaVar.g(obj3);
                cvaVar.g(obj2);
                obj2 = cvaVar;
            }
            obj2 = obj3;
        }
        if (!z) {
            cuzVar.c[iA] = obj2;
            return;
        }
        int i = ~iA;
        cuzVar.b[i] = obj;
        cuzVar.c[i] = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(cuz cuzVar, Object obj) {
        int i;
        long[] jArr = cuzVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = i2 - length;
                int i4 = 0;
                while (true) {
                    i = 8 - ((~i3) >>> 31);
                    if (i4 >= i) {
                        break;
                    }
                    if ((255 & j) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj2 = cuzVar.b[i5];
                        Object obj3 = cuzVar.c[i5];
                        if (obj3 instanceof cva) {
                            obj3.getClass();
                            cva cvaVar = (cva) obj3;
                            cvaVar.i(obj);
                            if (cvaVar.k()) {
                                cuzVar.c(i5);
                            }
                        } else if (obj3 == obj) {
                        }
                    }
                    j >>= 8;
                    i4++;
                }
                if (i != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(cuz cuzVar, Object obj, Object obj2) {
        Object objF = cuzVar.f(obj);
        if (objF == null) {
            return false;
        }
        if (!(objF instanceof cva)) {
            if (!fdbq.f(objF, obj2)) {
                return false;
            }
            cuzVar.b(obj);
            return true;
        }
        cva cvaVar = (cva) objF;
        boolean zI = cvaVar.i(obj2);
        if (!zI || !cvaVar.k()) {
            return zI;
        }
        cuzVar.b(obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        throw null;
    }
}
