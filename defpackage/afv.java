package defpackage;

import android.util.Log;
import androidx.appsearch.app.AppSearchDocumentClassMap;
import j$.util.DesugarCollections;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class afv {
    public static final /* synthetic */ int b = 0;
    public final ajp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new afu("", "", "").e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afv(ajp ajpVar) {
        ajpVar.getClass();
        this.a = ajpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static afv f(Object obj) {
        lcg.i(obj);
        afr afrVarB = afr.b();
        lcg.i(obj);
        return afrVarB.a(obj.getClass()).b(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void q(String str, String str2, int i) {
        if (i > 1) {
            Log.w("AppSearchGenericDocumen", "The value for \"" + str2 + "\" contains " + i + " elements. Only the first one will be returned from getProperty" + str + "(). Try getProperty" + str + "Array().");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Object w(agf agfVar, int i, Map map) {
        ajp[] ajpVarArr;
        while (i < agfVar.a()) {
            age ageVarB = agfVar.b(i);
            Object objCopyOfRange = map.get(ageVarB.a);
            if (objCopyOfRange == null) {
                return null;
            }
            int i2 = ageVarB.b;
            if (i2 != -1) {
                aka akaVar = (aka) objCopyOfRange;
                String[] strArr = akaVar.b;
                if (strArr != null) {
                    objCopyOfRange = i2 < strArr.length ? Arrays.copyOfRange(strArr, i2, i2 + 1) : null;
                } else {
                    long[] jArr = akaVar.c;
                    if (jArr == null) {
                        double[] dArr = akaVar.d;
                        if (dArr == null) {
                            boolean[] zArr = akaVar.e;
                            if (zArr == null) {
                                byte[][] bArr = akaVar.f;
                                if (bArr == null) {
                                    Object[] objArr = akaVar.g;
                                    if (objArr == null) {
                                        aft[] aftVarArr = akaVar.h;
                                        if (aftVarArr == null) {
                                            Objects.toString(objCopyOfRange);
                                            throw new IllegalStateException("Unsupported value type: ".concat(objCopyOfRange.toString()));
                                        }
                                        if (i2 < aftVarArr.length) {
                                            objCopyOfRange = Arrays.copyOfRange(aftVarArr, i2, i2 + 1);
                                        }
                                    } else if (i2 < objArr.length) {
                                        objCopyOfRange = objArr[i2];
                                    }
                                } else if (i2 < bArr.length) {
                                    objCopyOfRange = Arrays.copyOfRange(bArr, i2, i2 + 1);
                                }
                            } else if (i2 < zArr.length) {
                                objCopyOfRange = Arrays.copyOfRange(zArr, i2, i2 + 1);
                            }
                        } else if (i2 < dArr.length) {
                            objCopyOfRange = Arrays.copyOfRange(dArr, i2, i2 + 1);
                        }
                    } else if (i2 < jArr.length) {
                        objCopyOfRange = Arrays.copyOfRange(jArr, i2, i2 + 1);
                    }
                }
            }
            if (objCopyOfRange == null || i == agfVar.a() - 1) {
                if (objCopyOfRange == null || !(objCopyOfRange instanceof aka)) {
                    return objCopyOfRange;
                }
                aka akaVar2 = (aka) objCopyOfRange;
                String[] strArr2 = akaVar2.b;
                if (strArr2 != null) {
                    return strArr2;
                }
                long[] jArr2 = akaVar2.c;
                if (jArr2 != null) {
                    return jArr2;
                }
                double[] dArr2 = akaVar2.d;
                if (dArr2 != null) {
                    return dArr2;
                }
                boolean[] zArr2 = akaVar2.e;
                if (zArr2 != null) {
                    return zArr2;
                }
                byte[][] bArr2 = akaVar2.f;
                if (bArr2 != null) {
                    return bArr2;
                }
                ajp[] ajpVarArr2 = akaVar2.g;
                if (ajpVarArr2 != null) {
                    return ajpVarArr2;
                }
                aft[] aftVarArr2 = akaVar2.h;
                if (aftVarArr2 == null) {
                    return null;
                }
                return aftVarArr2;
            }
            if (objCopyOfRange instanceof ajp) {
                i++;
                map = ((ajp) objCopyOfRange).i;
            } else {
                if (!(objCopyOfRange instanceof aka) || (ajpVarArr = ((aka) objCopyOfRange).g) == null) {
                    Objects.toString(agfVar);
                    Log.e("AppSearchGenericDocumen", "Failed to apply path to document; no nested value found: ".concat(agfVar.toString()));
                    return null;
                }
                int length = ajpVarArr.length;
                if (length != 1) {
                    ArrayList arrayList = new ArrayList(length);
                    for (ajp ajpVar : ajpVarArr) {
                        Object objW = w(agfVar, i + 1, ajpVar.i);
                        if (objW != null) {
                            arrayList.add(objW);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    Object obj = arrayList.get(0);
                    if (obj instanceof String[]) {
                        int length2 = 0;
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            length2 += ((String[]) arrayList.get(i3)).length;
                        }
                        String[] strArr3 = new String[length2];
                        int i4 = 0;
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            String[] strArr4 = (String[]) arrayList.get(i5);
                            int length3 = strArr4.length;
                            System.arraycopy(strArr4, 0, strArr3, i4, length3);
                            i4 += length3;
                        }
                        return strArr3;
                    }
                    if (obj instanceof long[]) {
                        int length4 = 0;
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            length4 += ((long[]) arrayList.get(i6)).length;
                        }
                        long[] jArr3 = new long[length4];
                        int i7 = 0;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            long[] jArr4 = (long[]) arrayList.get(i8);
                            int length5 = jArr4.length;
                            System.arraycopy(jArr4, 0, jArr3, i7, length5);
                            i7 += length5;
                        }
                        return jArr3;
                    }
                    if (obj instanceof double[]) {
                        int length6 = 0;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            length6 += ((double[]) arrayList.get(i9)).length;
                        }
                        double[] dArr3 = new double[length6];
                        int i10 = 0;
                        for (int i11 = 0; i11 < arrayList.size(); i11++) {
                            double[] dArr4 = (double[]) arrayList.get(i11);
                            int length7 = dArr4.length;
                            System.arraycopy(dArr4, 0, dArr3, i10, length7);
                            i10 += length7;
                        }
                        return dArr3;
                    }
                    if (obj instanceof boolean[]) {
                        int length8 = 0;
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            length8 += ((boolean[]) arrayList.get(i12)).length;
                        }
                        boolean[] zArr3 = new boolean[length8];
                        int i13 = 0;
                        for (int i14 = 0; i14 < arrayList.size(); i14++) {
                            boolean[] zArr4 = (boolean[]) arrayList.get(i14);
                            int length9 = zArr4.length;
                            System.arraycopy(zArr4, 0, zArr3, i13, length9);
                            i13 += length9;
                        }
                        return zArr3;
                    }
                    if (obj instanceof byte[][]) {
                        int length10 = 0;
                        for (int i15 = 0; i15 < arrayList.size(); i15++) {
                            length10 += ((byte[][]) arrayList.get(i15)).length;
                        }
                        byte[][] bArr3 = new byte[length10][];
                        int i16 = 0;
                        for (int i17 = 0; i17 < arrayList.size(); i17++) {
                            byte[][] bArr4 = (byte[][]) arrayList.get(i17);
                            int length11 = bArr4.length;
                            System.arraycopy(bArr4, 0, bArr3, i16, length11);
                            i16 += length11;
                        }
                        return bArr3;
                    }
                    if (!(obj instanceof ajp[])) {
                        Objects.toString(obj);
                        throw new IllegalStateException("Unexpected property type: ".concat(String.valueOf(obj)));
                    }
                    int length12 = 0;
                    for (int i18 = 0; i18 < arrayList.size(); i18++) {
                        length12 += ((ajp[]) arrayList.get(i18)).length;
                    }
                    ajp[] ajpVarArr3 = new ajp[length12];
                    int i19 = 0;
                    for (int i20 = 0; i20 < arrayList.size(); i20++) {
                        ajp[] ajpVarArr4 = (ajp[]) arrayList.get(i20);
                        int length13 = ajpVarArr4.length;
                        System.arraycopy(ajpVarArr4, 0, ajpVarArr3, i19, length13);
                        i19 += length13;
                    }
                    return ajpVarArr3;
                }
                i++;
                map = ajpVarArr[0].i;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Object x(String str, Object obj, Class cls) {
        if (obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e) {
            Log.w("AppSearchGenericDocumen", a.a(str, "Error casting to requested type for path \"", "\""), e);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double a(String str) {
        int length;
        double[] dArr = (double[]) x(str, h(str), double[].class);
        if (dArr == null || (length = dArr.length) == 0) {
            return 0.0d;
        }
        q("Double", str, length);
        return dArr[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.a.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long c() {
        return this.a.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long d(String str) {
        int length;
        long[] jArrS = s(str);
        if (jArrS == null || (length = jArrS.length) == 0) {
            return 0L;
        }
        q("Long", str, length);
        return jArrS[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long e() {
        return this.a.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof afv) {
            return this.a.equals(((afv) obj).a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final afv g(String str) {
        int length;
        lcg.i(str);
        afv[] afvVarArrT = t(str);
        if (afvVarArrT == null || (length = afvVarArrT.length) == 0) {
            return null;
        }
        q("Document", str, length);
        return afvVarArrT[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h(String str) {
        str.getClass();
        Object objW = w(new agf(str), 0, this.a.i);
        if (objW instanceof ajp) {
            return new afv[]{new afv((ajp) objW)};
        }
        if (!(objW instanceof ajp[])) {
            return objW;
        }
        ajp[] ajpVarArr = (ajp[]) objW;
        afv[] afvVarArr = new afv[ajpVarArr.length];
        for (int i = 0; i < ajpVarArr.length; i++) {
            ajp ajpVar = ajpVarArr[i];
            if (ajpVar == null) {
                Log.e("AppSearchGenericDocumen", "The inner parcel is null at " + i + ", for path: " + str);
            } else {
                afvVarArr[i] = new afv(ajpVar);
            }
        }
        return afvVarArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i(Class cls) {
        return j(cls, afs.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object j(Class cls, afs afsVar) {
        lcg.i(afsVar);
        Map map = afsVar.b;
        afr afrVarB = afr.b();
        if (!map.isEmpty()) {
            Class clsA = AppSearchDocumentClassMap.a(map, m(), cls);
            if (clsA != null) {
                cls = clsA;
            } else {
                Map map2 = afsVar.c;
                List listN = map2.containsKey(m()) ? (List) map2.get(m()) : n();
                if (listN != null) {
                    for (int i = 0; i < listN.size(); i++) {
                        Class clsA2 = AppSearchDocumentClassMap.a(map, (String) listN.get(i), cls);
                        if (clsA2 != null) {
                            cls = clsA2;
                            break;
                        }
                    }
                    Log.w("AppSearchGenericDocumen", "Cannot find any compatible target class to deserialize. Perhaps the annotation processor was not run or the generated document class map was proguarded out?\nTry to deserialize to " + cls.getCanonicalName() + " directly.");
                } else {
                    Log.w("AppSearchGenericDocumen", "Cannot find any compatible target class to deserialize. Perhaps the annotation processor was not run or the generated document class map was proguarded out?\nTry to deserialize to " + cls.getCanonicalName() + " directly.");
                }
            }
        }
        return afrVarB.a(cls).c(this, afsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String k() {
        return this.a.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String l() {
        return this.a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String m() {
        return this.a.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final List n() {
        List list = this.a.h;
        if (list == null) {
            return null;
        }
        return DesugarCollections.unmodifiableList(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Set o() {
        return DesugarCollections.unmodifiableSet(this.a.i.keySet());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void p(akf akfVar) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        akfVar.a("{\n");
        akfVar.d();
        akfVar.a("namespace: \"");
        akfVar.a(l());
        akfVar.a("\",\n");
        akfVar.a("id: \"");
        akfVar.a(k());
        akfVar.a("\",\n");
        akfVar.a("score: ");
        akfVar.b(Integer.valueOf(b()));
        akfVar.a(",\n");
        akfVar.a("schemaType: \"");
        akfVar.a(m());
        akfVar.a("\",\n");
        List listN = n();
        if (listN != null) {
            akfVar.a("parentTypes: ");
            akfVar.b(listN);
            akfVar.a("\n");
        }
        akfVar.a("creationTimestampMillis: ");
        akfVar.b(Long.valueOf(c()));
        akfVar.a(",\n");
        akfVar.a("timeToLiveMillis: ");
        akfVar.b(Long.valueOf(e()));
        akfVar.a(",\n");
        akfVar.a("properties: {\n");
        String[] strArr = (String[]) o().toArray(new String[0]);
        Arrays.sort(strArr);
        for (int i = 0; i < strArr.length; i++) {
            Object objH = h(strArr[i]);
            lcg.i(objH);
            akfVar.d();
            String str = strArr[i];
            lcg.i(str);
            akfVar.a("\"");
            akfVar.a(str);
            akfVar.a("\": [");
            if (objH instanceof afv[]) {
                afv[] afvVarArr = (afv[]) objH;
                int i2 = 0;
                while (true) {
                    int length = afvVarArr.length;
                    if (i2 >= length) {
                        break;
                    }
                    akfVar.a("\n");
                    akfVar.d();
                    afvVarArr[i2].p(akfVar);
                    if (i2 != length - 1) {
                        akfVar.a(",");
                    }
                    akfVar.a("\n");
                    akfVar.c();
                    i2++;
                }
            } else {
                int length2 = Array.getLength(objH);
                for (int i3 = 0; i3 < length2; i3++) {
                    Object obj = Array.get(objH, i3);
                    if (obj instanceof String) {
                        akfVar.a("\"");
                        akfVar.a((String) obj);
                        akfVar.a("\"");
                    } else if (obj instanceof byte[]) {
                        akfVar.a(Arrays.toString((byte[]) obj));
                    } else if (obj != null) {
                        akfVar.a(obj.toString());
                    }
                    if (i3 != length2 - 1) {
                        akfVar.a(", ");
                    }
                }
            }
            akfVar.a("]");
            if (i != strArr.length - 1) {
                akfVar.a(",\n");
            }
            akfVar.c();
        }
        akfVar.a("\n");
        akfVar.a("}");
        akfVar.c();
        akfVar.a("\n");
        akfVar.a("}");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean r(String str) {
        int length;
        boolean[] zArr = (boolean[]) x(str, h(str), boolean[].class);
        if (zArr == null || (length = zArr.length) == 0) {
            return false;
        }
        q("Boolean", str, length);
        return zArr[0];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long[] s(String str) {
        return (long[]) x(str, h(str), long[].class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final afv[] t(String str) {
        lcg.i(str);
        return (afv[]) x(str, h(str), afv[].class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        akf akfVar = new akf();
        p(akfVar);
        return akfVar.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String[] u(String str) {
        return (String[]) x(str, h(str), String[].class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[][] v(String str) {
        return (byte[][]) x(str, h(str), byte[][].class);
    }
}
