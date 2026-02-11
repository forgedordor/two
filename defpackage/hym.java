package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hym implements hyk {
    private final fdap a;
    private final cuz b;
    private cuz c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hym(Map map, fdap fdapVar) {
        this.a = fdapVar;
        cuz cuzVar = null;
        if (map != null && !map.isEmpty()) {
            hpt hptVar = hyo.a;
            cuzVar = new cuz(map.size());
            for (Map.Entry entry : map.entrySet()) {
                cuzVar.e(entry.getKey(), entry.getValue());
            }
        }
        this.b = cuzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final Object a(String str) {
        cuz cuzVar = this.b;
        List list = cuzVar != null ? (List) cuzVar.b(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            List listSubList = list.subList(1, list.size());
            int iA = cuzVar.a(str);
            if (iA < 0) {
                iA = ~iA;
            }
            Object[] objArr = cuzVar.c;
            Object obj = objArr[iA];
            cuzVar.b[iA] = str;
            objArr[iA] = listSubList;
        }
        return list.get(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    @Override // defpackage.hyk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map b() {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        char c2;
        long j4;
        cuz cuzVar = this.b;
        if (cuzVar == null && this.c == null) {
            return fcvp.a;
        }
        int i3 = 0;
        int i4 = cuzVar != null ? cuzVar.e : 0;
        cuz cuzVar2 = this.c;
        HashMap map = new HashMap(i4 + (cuzVar2 != null ? cuzVar2.e : 0));
        char c3 = 7;
        long j5 = -9187201950435737472L;
        int i5 = 8;
        if (cuzVar != null) {
            Object[] objArr = cuzVar.b;
            Object[] objArr2 = cuzVar.c;
            long[] jArr3 = cuzVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                j2 = 128;
                while (true) {
                    long j6 = jArr3[i6];
                    j3 = 255;
                    if ((((~j6) << c3) & j6 & j5) != j5) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j6 & 255) < 128) {
                                int i9 = (i6 << 3) + i8;
                                c2 = c3;
                                j4 = j5;
                                map.put((String) objArr[i9], (List) objArr2[i9]);
                            } else {
                                c2 = c3;
                                j4 = j5;
                            }
                            j6 >>= 8;
                            i8++;
                            c3 = c2;
                            j5 = j4;
                        }
                        c = c3;
                        j = j5;
                        if (i7 != 8) {
                            break;
                        }
                    } else {
                        c = c3;
                        j = j5;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j5 = j;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        }
        cuz cuzVar3 = this.c;
        if (cuzVar3 != null) {
            Object[] objArr3 = cuzVar3.b;
            Object[] objArr4 = cuzVar3.c;
            long[] jArr4 = cuzVar3.a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i10 = 0;
                while (true) {
                    long j7 = jArr4[i10];
                    if ((((~j7) << c) & j7 & j) != j) {
                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                        int i12 = i3;
                        while (i12 < i11) {
                            if ((j7 & j3) < j2) {
                                int i13 = (i10 << 3) + i12;
                                Object obj = objArr3[i13];
                                List list = (List) objArr4[i13];
                                String str = (String) obj;
                                i2 = i5;
                                if (list.size() == 1) {
                                    Object objInvoke = ((fdae) list.get(i3)).invoke();
                                    if (objInvoke != null) {
                                        if (!d(objInvoke)) {
                                            throw new IllegalStateException(hxy.c(objInvoke));
                                        }
                                        Object[] objArr5 = new Object[1];
                                        objArr5[i3] = objInvoke;
                                        map.put(str, fcva.f(objArr5));
                                    }
                                    jArr2 = jArr4;
                                } else {
                                    int size = list.size();
                                    ArrayList arrayList = new ArrayList(size);
                                    while (i3 < size) {
                                        long[] jArr5 = jArr4;
                                        Object objInvoke2 = ((fdae) list.get(i3)).invoke();
                                        if (objInvoke2 != null && !d(objInvoke2)) {
                                            throw new IllegalStateException(hxy.c(objInvoke2));
                                        }
                                        arrayList.add(objInvoke2);
                                        i3++;
                                        jArr4 = jArr5;
                                    }
                                    jArr2 = jArr4;
                                    map.put(str, arrayList);
                                }
                            } else {
                                jArr2 = jArr4;
                                i2 = i5;
                            }
                            j7 >>= i2;
                            i12++;
                            i5 = i2;
                            jArr4 = jArr2;
                            i3 = 0;
                        }
                        jArr = jArr4;
                        i = i5;
                        if (i11 != i) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        i = i5;
                    }
                    if (i10 == length2) {
                        break;
                    }
                    i10++;
                    i5 = i;
                    jArr4 = jArr;
                    i3 = 0;
                }
            }
        }
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final boolean d(Object obj) {
        return ((Boolean) this.a.invoke(obj)).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final hyl e(String str, fdae fdaeVar) {
        hpt hptVar = hyo.a;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!fdfv.a(str.charAt(i))) {
                cuz cuzVar = this.c;
                if (cuzVar == null) {
                    long[] jArr = cvp.a;
                    cuzVar = new cuz((byte[]) null);
                    this.c = cuzVar;
                }
                Object objF = cuzVar.f(str);
                if (objF == null) {
                    objF = new ArrayList();
                    cuzVar.e(str, objF);
                }
                ((List) objF).add(fdaeVar);
                return new hyl(cuzVar, str, fdaeVar);
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
