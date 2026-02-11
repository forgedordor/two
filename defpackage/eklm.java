package defpackage;

import j$.util.concurrent.ConcurrentMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eklm extends AbstractMap implements ConcurrentMap, Serializable, j$.util.concurrent.ConcurrentMap {
    static final eklj a = new ekkb();
    public static final /* synthetic */ int k = 0;
    private static final long serialVersionUID = 5;
    final transient int b;
    final transient int c;
    final transient ekkn[] d;
    final int e;
    final ejvp f;
    final transient ekkk g;
    transient Set h;
    transient Collection i;
    transient Set j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eklm(ekka ekkaVar, ekkk ekkkVar) {
        this.e = Math.min(ekkaVar.a(), 65536);
        this.f = (ejvp) ejwg.c(ekkaVar.f, ekkaVar.c().a());
        this.g = ekkkVar;
        int iMin = Math.min(ekkaVar.b(), 1073741824);
        int i = 1;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.e) {
            i4++;
            i3 += i3;
        }
        this.c = 32 - i4;
        this.b = i3 - 1;
        this.d = new ekkn[i3];
        int i5 = iMin / i3;
        while (i < (i3 * i5 < iMin ? i5 + 1 : i5)) {
            i += i;
        }
        while (true) {
            ekkn[] ekknVarArr = this.d;
            if (i2 >= ekknVarArr.length) {
                return;
            }
            ekknVarArr[i2] = this.g.c(this, i);
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int a(Object obj) {
        int iA = this.f.a(obj);
        int i = iA + ((iA << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = i4 + (i4 << 2) + (i4 << 14);
        return i5 ^ (i5 >>> 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ejvp b() {
        return this.g.e().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ekkn c(int i) {
        return this.d[(i >>> this.c) & this.b];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        ekkn[] ekknVarArr = this.d;
        int length = ekknVarArr.length;
        for (int i = 0; i < length; i++) {
            ekkn ekknVar = ekknVarArr[i];
            if (ekknVar.b != 0) {
                ekknVar.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = ekknVar.e;
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    ekknVar.g();
                    ekknVar.f.set(0);
                    ekknVar.c++;
                    ekknVar.b = 0;
                } finally {
                    ekknVar.unlock();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$compute(this, obj, biFunction);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        return ConcurrentMap.CC.$default$computeIfAbsent(this, obj, function);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        ekkj ekkjVarB;
        boolean z = false;
        if (obj == null) {
            return false;
        }
        int iA = a(obj);
        ekkn ekknVarC = c(iA);
        try {
            if (ekknVarC.b != 0 && (ekkjVarB = ekknVarC.b(obj, iA)) != null) {
                if (ekkjVarB.d() != null) {
                    z = true;
                }
            }
            return z;
        } finally {
            ekknVarC.i();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.concurrent.atomic.AtomicReferenceArray] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Object objD;
        boolean z = false;
        if (obj == null) {
            return false;
        }
        ekkn[] ekknVarArr = this.d;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = ekknVarArr.length;
            long j2 = 0;
            for (?? r10 = z; r10 < length; r10++) {
                ekkn ekknVar = ekknVarArr[r10];
                int i2 = ekknVar.b;
                ?? r12 = ekknVar.e;
                for (?? r13 = z; r13 < r12.length(); r13++) {
                    ekkj ekkjVarB = (ekkj) r12.get(r13);
                    while (ekkjVarB != null) {
                        if (ekkjVarB.c() == null || (objD = ekkjVarB.d()) == null) {
                            ekknVar.l();
                            objD = null;
                        }
                        boolean z2 = z;
                        if (objD != null && b().c(obj, objD)) {
                            return true;
                        }
                        ekkjVarB = ekkjVarB.b();
                        z = z2;
                    }
                }
                j2 += ekknVar.c;
                z = z;
            }
            boolean z3 = z;
            if (j2 == j) {
                return z3;
            }
            i++;
            j = j2;
            z = z3;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.j;
        if (set != null) {
            return set;
        }
        ekkh ekkhVar = new ekkh(this);
        this.j = ekkhVar;
        return ekkhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        ConcurrentMap.CC.$default$forEach(this, biConsumer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object objD = null;
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        ekkn ekknVarC = c(iA);
        try {
            ekkj ekkjVarB = ekknVarC.b(obj, iA);
            if (ekkjVarB != null && (objD = ekkjVarB.d()) == null) {
                ekknVarC.l();
            }
            return objD;
        } finally {
            ekknVarC.i();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return ConcurrentMap.CC.$default$getOrDefault(this, obj, obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        int i = 0;
        long j = 0;
        while (true) {
            ekkn[] ekknVarArr = this.d;
            if (i >= ekknVarArr.length) {
                if (j == 0) {
                    return true;
                }
                for (int i2 = 0; i2 < ekknVarArr.length; i2++) {
                    if (ekknVarArr[i2].b != 0) {
                        return false;
                    }
                    j -= ekknVarArr[i2].c;
                }
                return j == 0;
            }
            if (ekknVarArr[i].b != 0) {
                return false;
            }
            j += ekknVarArr[i].c;
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.h;
        if (set != null) {
            return set;
        }
        ekkm ekkmVar = new ekkm(this);
        this.h = ekkmVar;
        return ekkmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        return ConcurrentMap.CC.$default$merge(this, obj, obj2, biFunction);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return c(iA).d(obj, iA, obj2, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return c(iA).d(obj, iA, obj2, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        r10 = r6.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r10 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (defpackage.ekkn.m(r6) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        r2.c++;
        r0 = r2.c(r5, r6);
        r1 = r2.b - 1;
        r3.set(r4, r0);
        r2.b = r1;
        r0 = r10;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        ekkn ekknVarC = c(iA);
        ekknVarC.lock();
        try {
            ekknVarC.j();
            int i = ekknVarC.b;
            AtomicReferenceArray atomicReferenceArray = ekknVarC.e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            ekkj ekkjVar = (ekkj) atomicReferenceArray.get(length);
            ekkj ekkjVarB = ekkjVar;
            while (true) {
                if (ekkjVarB == null) {
                    break;
                }
                Object objC = ekkjVarB.c();
                if (ekkjVarB.a() == iA && objC != null && ekknVarC.a.f.c(obj, objC)) {
                    break;
                }
                ekkjVarB = ekkjVarB.b();
            }
            return obj2;
        } finally {
            ekknVarC.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        Object obj3;
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        ekkn ekknVarC = c(iA);
        ekknVarC.lock();
        try {
            ekknVarC.j();
            AtomicReferenceArray atomicReferenceArray = ekknVarC.e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            ekkj ekkjVar = (ekkj) atomicReferenceArray.get(length);
            ekkj ekkjVarB = ekkjVar;
            while (true) {
                obj3 = null;
                if (ekkjVarB == null) {
                    break;
                }
                Object objC = ekkjVarB.c();
                if (ekkjVarB.a() == iA && objC != null && ekknVarC.a.f.c(obj, objC)) {
                    Object objD = ekkjVarB.d();
                    if (objD != null) {
                        ekknVarC.c++;
                        ekknVarC.k(ekkjVarB, obj2);
                        obj3 = objD;
                    } else if (ekkn.m(ekkjVarB)) {
                        int i = ekknVarC.b;
                        ekknVarC.c++;
                        ekkj ekkjVarC = ekknVarC.c(ekkjVar, ekkjVarB);
                        int i2 = ekknVarC.b - 1;
                        atomicReferenceArray.set(length, ekkjVarC);
                        ekknVarC.b = i2;
                    }
                } else {
                    ekkjVarB = ekkjVarB.b();
                }
            }
            return obj3;
        } finally {
            ekknVarC.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        ConcurrentMap.CC.$default$replaceAll(this, biFunction);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        int i = 0;
        long j = 0;
        while (true) {
            if (i >= this.d.length) {
                return eonc.f(j);
            }
            j += r3[i].b;
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.i;
        if (collection != null) {
            return collection;
        }
        ekkz ekkzVar = new ekkz(this);
        this.i = ekkzVar;
        return ekkzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object writeReplace() {
        ekkk ekkkVar = this.g;
        ekkp ekkpVarD = ekkkVar.d();
        ekkp ekkpVarE = ekkkVar.e();
        ekkkVar.e().a();
        return new ekko(ekkpVarD, ekkpVarE, this.f, this.e, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (r8.b().c(r12, r6.d()) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (defpackage.ekkn.m(r6) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        r2.c++;
        r11 = r2.c(r5, r6);
        r12 = r2.b - 1;
        r3.set(r4, r11);
        r2.b = r12;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean remove(Object obj, Object obj2) {
        boolean z = false;
        if (obj == null || obj2 == null) {
            return false;
        }
        int iA = a(obj);
        ekkn ekknVarC = c(iA);
        ekknVarC.lock();
        try {
            ekknVarC.j();
            int i = ekknVarC.b;
            AtomicReferenceArray atomicReferenceArray = ekknVarC.e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            ekkj ekkjVar = (ekkj) atomicReferenceArray.get(length);
            ekkj ekkjVarB = ekkjVar;
            while (true) {
                if (ekkjVarB == null) {
                    break;
                }
                Object objC = ekkjVarB.c();
                if (ekkjVarB.a() == iA && objC != null) {
                    eklm eklmVar = ekknVarC.a;
                    if (eklmVar.f.c(obj, objC)) {
                        break;
                    }
                }
                ekkjVarB = ekkjVarB.b();
            }
            return z;
        } finally {
            ekknVarC.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        boolean z = false;
        if (obj2 == null) {
            return false;
        }
        int iA = a(obj);
        ekkn ekknVarC = c(iA);
        ekknVarC.lock();
        try {
            ekknVarC.j();
            AtomicReferenceArray atomicReferenceArray = ekknVarC.e;
            int length = (atomicReferenceArray.length() - 1) & iA;
            ekkj ekkjVar = (ekkj) atomicReferenceArray.get(length);
            ekkj ekkjVarB = ekkjVar;
            while (true) {
                if (ekkjVarB == null) {
                    break;
                }
                Object objC = ekkjVarB.c();
                if (ekkjVarB.a() == iA && objC != null) {
                    eklm eklmVar = ekknVarC.a;
                    if (eklmVar.f.c(obj, objC)) {
                        Object objD = ekkjVarB.d();
                        if (objD == null) {
                            if (ekkn.m(ekkjVarB)) {
                                int i = ekknVarC.b;
                                ekknVarC.c++;
                                ekkj ekkjVarC = ekknVarC.c(ekkjVar, ekkjVarB);
                                int i2 = ekknVarC.b - 1;
                                atomicReferenceArray.set(length, ekkjVarC);
                                ekknVarC.b = i2;
                            }
                        } else if (eklmVar.b().c(obj2, objD)) {
                            ekknVarC.c++;
                            ekknVarC.k(ekkjVarB, obj3);
                            z = true;
                        }
                    }
                }
                ekkjVarB = ekkjVarB.b();
            }
            return z;
        } finally {
            ekknVarC.unlock();
        }
    }
}
