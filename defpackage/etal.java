package defpackage;

import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etal extends AbstractMap implements Serializable {
    public static final Comparator a = new etae();
    etak b;
    int c;
    int d;
    final etak e;
    private final Comparator f;
    private final boolean g;
    private etag h;
    private etai i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etal() {
        this(a, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f(etak etakVar, boolean z) {
        while (etakVar != null) {
            etak etakVar2 = etakVar.b;
            etak etakVar3 = etakVar.c;
            boolean z2 = false;
            int i = etakVar2 != null ? etakVar2.i : 0;
            int i2 = etakVar3 != null ? etakVar3.i : 0;
            int i3 = i - i2;
            boolean z3 = true;
            if (i3 == -2) {
                etak etakVar4 = etakVar3.b;
                etak etakVar5 = etakVar3.c;
                int i4 = (etakVar4 != null ? etakVar4.i : 0) - (etakVar5 != null ? etakVar5.i : 0);
                if (i4 != -1) {
                    if (i4 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    i(etakVar3);
                    h(etakVar);
                    if (z3) {
                    }
                } else {
                    z2 = z;
                }
                h(etakVar);
                z3 = z2;
                if (z3) {
                }
            } else if (i3 == 2) {
                etak etakVar6 = etakVar2.b;
                etak etakVar7 = etakVar2.c;
                int i5 = (etakVar6 != null ? etakVar6.i : 0) - (etakVar7 != null ? etakVar7.i : 0);
                if (i5 != 1) {
                    if (i5 == 0) {
                        if (!z) {
                        }
                        if (z3) {
                            return;
                        }
                    } else {
                        z3 = z;
                    }
                    h(etakVar2);
                    i(etakVar);
                    if (z3) {
                    }
                } else {
                    z2 = z;
                }
                i(etakVar);
                z3 = z2;
                if (z3) {
                }
            } else if (i3 == 0) {
                etakVar.i = i + 1;
                if (z) {
                    return;
                }
            } else {
                etakVar.i = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            etakVar = etakVar.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(etak etakVar, etak etakVar2) {
        etak etakVar3 = etakVar.a;
        etakVar.a = null;
        if (etakVar2 != null) {
            etakVar2.a = etakVar3;
        }
        if (etakVar3 == null) {
            this.b = etakVar2;
        } else if (etakVar3.b == etakVar) {
            etakVar3.b = etakVar2;
        } else {
            etakVar3.c = etakVar2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(etak etakVar) {
        etak etakVar2 = etakVar.b;
        etak etakVar3 = etakVar.c;
        etak etakVar4 = etakVar3.b;
        etak etakVar5 = etakVar3.c;
        etakVar.c = etakVar4;
        if (etakVar4 != null) {
            etakVar4.a = etakVar;
        }
        g(etakVar, etakVar3);
        etakVar3.b = etakVar;
        etakVar.a = etakVar3;
        int iMax = Math.max(etakVar2 != null ? etakVar2.i : 0, etakVar4 != null ? etakVar4.i : 0) + 1;
        etakVar.i = iMax;
        etakVar3.i = Math.max(iMax, etakVar5 != null ? etakVar5.i : 0) + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(etak etakVar) {
        etak etakVar2 = etakVar.b;
        etak etakVar3 = etakVar.c;
        etak etakVar4 = etakVar2.b;
        etak etakVar5 = etakVar2.c;
        etakVar.b = etakVar5;
        if (etakVar5 != null) {
            etakVar5.a = etakVar;
        }
        g(etakVar, etakVar2);
        etakVar2.c = etakVar;
        etakVar.a = etakVar2;
        int iMax = Math.max(etakVar3 != null ? etakVar3.i : 0, etakVar5 != null ? etakVar5.i : 0) + 1;
        etakVar.i = iMax;
        etakVar2.i = Math.max(iMax, etakVar4 != null ? etakVar4.i : 0) + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final etak a(Object obj, boolean z) {
        int iCompareTo;
        etak etakVar;
        Comparator comparator = this.f;
        etak etakVar2 = this.b;
        if (etakVar2 != null) {
            Comparable comparable = comparator == a ? (Comparable) obj : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(etakVar2.f) : comparator.compare(obj, etakVar2.f);
                if (iCompareTo == 0) {
                    return etakVar2;
                }
                etak etakVar3 = iCompareTo < 0 ? etakVar2.b : etakVar2.c;
                if (etakVar3 == null) {
                    break;
                }
                etakVar2 = etakVar3;
            }
        } else {
            iCompareTo = 0;
        }
        int i = iCompareTo;
        if (!z) {
            return null;
        }
        etak etakVar4 = this.e;
        if (etakVar2 != null) {
            etak etakVar5 = etakVar2;
            etakVar = new etak(this.g, etakVar5, obj, etakVar4, etakVar4.e);
            if (i < 0) {
                etakVar5.b = etakVar;
            } else {
                etakVar5.c = etakVar;
            }
            f(etakVar5, true);
        } else {
            if (comparator == a && !(obj instanceof Comparable)) {
                throw new ClassCastException(String.valueOf(obj.getClass().getName()).concat(" is not Comparable"));
            }
            etakVar = new etak(this.g, null, obj, etakVar4, etakVar4.e);
            this.b = etakVar;
        }
        this.c++;
        this.d++;
        return etakVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final etak b(Map.Entry entry) {
        etak etakVarC = c(entry.getKey());
        if (etakVarC == null || !Objects.equals(etakVarC.h, entry.getValue())) {
            return null;
        }
        return etakVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final etak c(Object obj) {
        if (obj != null) {
            try {
                return a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.b = null;
        this.c = 0;
        this.d++;
        etak etakVar = this.e;
        etakVar.e = etakVar;
        etakVar.d = etakVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return c(obj) != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final etak d(Object obj) {
        etak etakVarC = c(obj);
        if (etakVarC != null) {
            e(etakVarC, true);
        }
        return etakVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void e(etak etakVar, boolean z) {
        etak etakVar2;
        etak etakVar3;
        int i;
        if (z) {
            etak etakVar4 = etakVar.e;
            etakVar4.d = etakVar.d;
            etakVar.d.e = etakVar4;
        }
        etak etakVar5 = etakVar.b;
        etak etakVar6 = etakVar.c;
        etak etakVar7 = etakVar.a;
        int i2 = 0;
        if (etakVar5 == null || etakVar6 == null) {
            if (etakVar5 != null) {
                g(etakVar, etakVar5);
                etakVar.b = null;
            } else if (etakVar6 != null) {
                g(etakVar, etakVar6);
                etakVar.c = null;
            } else {
                g(etakVar, null);
            }
            f(etakVar7, false);
            this.c--;
            this.d++;
            return;
        }
        if (etakVar5.i > etakVar6.i) {
            do {
                etakVar3 = etakVar5;
                etakVar5 = etakVar5.c;
            } while (etakVar5 != null);
        } else {
            do {
                etakVar2 = etakVar6;
                etakVar6 = etakVar6.b;
            } while (etakVar6 != null);
            etakVar3 = etakVar2;
        }
        e(etakVar3, false);
        etak etakVar8 = etakVar.b;
        if (etakVar8 != null) {
            i = etakVar8.i;
            etakVar3.b = etakVar8;
            etakVar8.a = etakVar3;
            etakVar.b = null;
        } else {
            i = 0;
        }
        etak etakVar9 = etakVar.c;
        if (etakVar9 != null) {
            i2 = etakVar9.i;
            etakVar3.c = etakVar9;
            etakVar9.a = etakVar3;
            etakVar.c = null;
        }
        etakVar3.i = Math.max(i, i2) + 1;
        g(etakVar, etakVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        etag etagVar = this.h;
        if (etagVar != null) {
            return etagVar;
        }
        etag etagVar2 = new etag(this);
        this.h = etagVar2;
        return etagVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        etak etakVarC = c(obj);
        if (etakVarC != null) {
            return etakVarC.h;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        etai etaiVar = this.i;
        if (etaiVar != null) {
            return etaiVar;
        }
        etai etaiVar2 = new etai(this);
        this.i = etaiVar2;
        return etaiVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.g) {
            throw new NullPointerException("value == null");
        }
        etak etakVarA = a(obj, true);
        Object obj3 = etakVarA.h;
        etakVarA.h = obj2;
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        etak etakVarD = d(obj);
        if (etakVarD != null) {
            return etakVarD.h;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public etal(Comparator comparator, boolean z) {
        this.c = 0;
        this.d = 0;
        this.f = comparator;
        this.g = z;
        this.e = new etak(z);
    }
}
