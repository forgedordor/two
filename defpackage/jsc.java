package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jsc implements Iterable, jto, fdcn {
    public final cuz a;
    public boolean b;
    public boolean c;
    private Map d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jsc() {
        long[] jArr = cvp.a;
        this.a = new cuz((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jsc a() {
        int i;
        jsc jscVar = new jsc();
        jscVar.b = this.b;
        jscVar.c = this.c;
        cuz cuzVar = jscVar.a;
        cuz cuzVar2 = this.a;
        Object[] objArr = cuzVar2.b;
        Object[] objArr2 = cuzVar2.c;
        long[] jArr = cuzVar2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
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
                            cuzVar.e(objArr[i5], objArr2[i5]);
                        }
                        j >>= 8;
                        i4++;
                    }
                    if (i != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return jscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(jtn jtnVar) {
        Object objF = this.a.f(jtnVar);
        if (objF != null) {
            return objF;
        }
        throw new IllegalStateException(a.h(jtnVar, "Key not present: ", " - consider getOrElse or getOrNull"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(jtn jtnVar, fdae fdaeVar) {
        Object objF = this.a.f(jtnVar);
        return objF == null ? fdaeVar.invoke() : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(jsc jscVar) {
        int i;
        cuz cuzVar = jscVar.a;
        Object[] objArr = cuzVar.b;
        Object[] objArr2 = cuzVar.c;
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
                        Object obj = objArr[i5];
                        Object obj2 = objArr2[i5];
                        jtn jtnVar = (jtn) obj;
                        cuz cuzVar2 = this.a;
                        Object objF = cuzVar2.f(jtnVar);
                        jtnVar.getClass();
                        Object objA = jtnVar.b.a(objF, obj2);
                        if (objA != null) {
                            cuzVar2.e(jtnVar, objA);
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
    @Override // defpackage.jto
    public final void e(jtn jtnVar, Object obj) {
        if (!(obj instanceof jrn) || !f(jtnVar)) {
            this.a.e(jtnVar, obj);
            return;
        }
        cuz cuzVar = this.a;
        Object objF = cuzVar.f(jtnVar);
        objF.getClass();
        jrn jrnVar = (jrn) objF;
        jrn jrnVar2 = (jrn) obj;
        String str = jrnVar2.a;
        if (str == null) {
            str = jrnVar.a;
        }
        cuzVar.e(jtnVar, new jrn(str, jrnVar2.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jsc)) {
            return false;
        }
        jsc jscVar = (jsc) obj;
        return fdbq.f(this.a, jscVar.a) && this.b == jscVar.b && this.c == jscVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f(jtn jtnVar) {
        return this.a.h(jtnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + jsb.a(this.b)) * 31) + jsb.a(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<jtn<?>, Object>> iterator() {
        Map map = this.d;
        if (map == null) {
            cud cudVar = new cud(this.a);
            this.d = cudVar;
            map = cudVar;
        }
        return map.entrySet().iterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0079 A[PHI: r2
      0x0079: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:21:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String str;
        int i;
        StringBuilder sb = new StringBuilder();
        if (this.b) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.c) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        cuz cuzVar = this.a;
        Object[] objArr = cuzVar.b;
        Object[] objArr2 = cuzVar.c;
        long[] jArr = cuzVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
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
                        if ((j & 255) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            sb.append(str);
                            sb.append(((jtn) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                        i4++;
                    }
                    if (i != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return jnm.a(this) + "{ " + ((Object) sb) + " }";
    }
}
