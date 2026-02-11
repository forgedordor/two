package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejzm<K, V> extends ejzn<K, V> implements ejyq<K, V> {
    private static final long serialVersionUID = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejzm(ejyk ejykVar, ejyn ejynVar) {
        super(new ekak(ejykVar, ejynVar));
        ejynVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use LoadingSerializationProxy");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 0, expect 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[IGET, GOTO] complete}, expected: {[IGET] complete} */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0222, code lost:
    
        if (r8.d() != r7) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0224, code lost:
    
        r7.f();
        r2.set(r5, r4.e(r6, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x022e, code lost:
    
        r4.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0235, code lost:
    
        r4.unlock();
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045 A[Catch: all -> 0x0262, ExecutionException -> 0x0264, TRY_LEAVE, TryCatch #0 {ExecutionException -> 0x0264, blocks: (B:3:0x0016, B:5:0x001a, B:7:0x0020, B:9:0x002e, B:10:0x0035, B:12:0x003f, B:13:0x0045, B:43:0x00f3, B:91:0x01ce, B:131:0x0252, B:129:0x024f, B:130:0x0251, B:32:0x00c3, B:135:0x025b, B:136:0x0261), top: B:151:0x0016, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134 A[Catch: all -> 0x01da, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x01da, blocks: (B:61:0x0134, B:79:0x0190, B:80:0x0193, B:83:0x01a8, B:88:0x01c9, B:94:0x01d3, B:95:0x01d9, B:98:0x01dd, B:99:0x01ea, B:62:0x013a, B:64:0x014d, B:65:0x0154, B:67:0x0166, B:70:0x0172, B:72:0x017a, B:75:0x0186, B:78:0x018b, B:82:0x0197, B:86:0x01ad, B:87:0x01b4), top: B:159:0x0132, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01dd A[Catch: all -> 0x01da, TryCatch #5 {all -> 0x01da, blocks: (B:61:0x0134, B:79:0x0190, B:80:0x0193, B:83:0x01a8, B:88:0x01c9, B:94:0x01d3, B:95:0x01d9, B:98:0x01dd, B:99:0x01ea, B:62:0x013a, B:64:0x014d, B:65:0x0154, B:67:0x0166, B:70:0x0172, B:72:0x017a, B:75:0x0186, B:78:0x018b, B:82:0x0197, B:86:0x01ad, B:87:0x01b4), top: B:159:0x0132, inners: #2 }] */
    @Override // defpackage.ejyq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj) {
        ejzl ejzlVar;
        boolean z;
        ejzz ejzzVarD;
        ejzl ejzlVar2;
        Future futureI;
        Object obj2;
        Object objA;
        ekal ekalVarB;
        obj.getClass();
        ekak ekakVar = this.a;
        int iA = ekakVar.a(obj);
        ejzq ejzqVarB = ekakVar.b(iA);
        ejyn ejynVar = ekakVar.r;
        ejynVar.getClass();
        try {
            try {
                if (ejzqVarB.b == 0 || (ekalVarB = ejzqVarB.b(obj, iA)) == null) {
                    ejzqVarB.lock();
                    try {
                        ekak ekakVar2 = ejzqVarB.a;
                        long jA = ekakVar2.p.a();
                        ejzqVarB.s(jA);
                        int i = ejzqVarB.b - 1;
                        AtomicReferenceArray atomicReferenceArray = ejzqVarB.f;
                        int length = (atomicReferenceArray.length() - 1) & iA;
                        ekal ekalVar = (ekal) atomicReferenceArray.get(length);
                        ekal ekalVarD = ekalVar;
                        while (true) {
                            if (ekalVarD == null) {
                                ejzlVar = null;
                                z = true;
                                ejzzVarD = null;
                                break;
                            }
                            Object objJ = ekalVarD.j();
                            if (ekalVarD.a() == iA && objJ != null && ekakVar2.h.c(obj, objJ)) {
                                ejzzVarD = ekalVarD.d();
                                if (ejzzVarD.g()) {
                                    z = false;
                                    ejzlVar = null;
                                } else {
                                    Object obj3 = ejzzVarD.get();
                                    if (obj3 == null) {
                                        ejzqVarB.x(objJ, null, ejzzVarD.a(), 3);
                                        ejzlVar = null;
                                    } else {
                                        ejzlVar = null;
                                        if (ekakVar2.k(ekalVarD, jA)) {
                                            ejzqVarB.x(objJ, obj3, ejzzVarD.a(), 4);
                                        } else {
                                            ejzqVarB.p(ekalVarD, jA);
                                            ejyf ejyfVar = ejzqVarB.n;
                                            objA = obj3;
                                        }
                                    }
                                    ejzqVarB.l.remove(ekalVarD);
                                    ejzqVarB.m.remove(ekalVarD);
                                    ejzqVarB.b = i;
                                    z = true;
                                }
                            } else {
                                ekalVarD = ekalVarD.e();
                            }
                        }
                        if (z) {
                            ejzlVar2 = new ejzl();
                            if (ekalVarD == null) {
                                ekalVarD = ejzqVarB.d(obj, iA, ekalVar);
                                ekalVarD.p(ejzlVar2);
                                atomicReferenceArray.set(length, ekalVarD);
                            } else {
                                ekalVarD.p(ejzlVar2);
                            }
                        } else {
                            ejzlVar2 = ejzlVar;
                        }
                        if (z) {
                            try {
                                synchronized (ekalVarD) {
                                    try {
                                        ejzlVar2.c.f();
                                        ejzz ejzzVar = ejzlVar2.a;
                                        Object objA2 = ejynVar.a(obj);
                                        futureI = ejzlVar2.h(objA2) ? ejzlVar2.b : eork.i(objA2);
                                    } finally {
                                        objA = eote.a(futureI);
                                        try {
                                            if (objA != null) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj2 = objA;
                                            if (obj2 == null) {
                                                ejzlVar2.i();
                                                ejzqVarB.lock();
                                                try {
                                                    AtomicReferenceArray atomicReferenceArray2 = ejzqVarB.f;
                                                    int length2 = (atomicReferenceArray2.length() - 1) & iA;
                                                    ekal ekalVar2 = (ekal) atomicReferenceArray2.get(length2);
                                                    ekal ekalVarE = ekalVar2;
                                                    while (true) {
                                                        if (ekalVarE == null) {
                                                            ejzqVarB.unlock();
                                                            break;
                                                        }
                                                        Object objJ2 = ekalVarE.j();
                                                        if (ekalVarE.a() == iA && objJ2 != null && ejzqVarB.a.h.c(obj, objJ2)) {
                                                            break;
                                                        }
                                                        ekalVarE = ekalVarE.e();
                                                    }
                                                    ejzqVarB.t();
                                                } finally {
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                    try {
                                        objA = eote.a(futureI);
                                        if (objA != null) {
                                            throw new ejym(a.b(obj, "CacheLoader returned null for key ", "."));
                                        }
                                        ejzlVar2.i();
                                        ejzqVarB.lock();
                                        try {
                                            ekak ekakVar3 = ejzqVarB.a;
                                            long jA2 = ekakVar3.p.a();
                                            ejzqVarB.s(jA2);
                                            int i2 = ejzqVarB.b + 1;
                                            if (i2 > ejzqVarB.e) {
                                                ejzqVarB.m();
                                                i2 = ejzqVarB.b + 1;
                                            }
                                            AtomicReferenceArray atomicReferenceArray3 = ejzqVarB.f;
                                            int length3 = (atomicReferenceArray3.length() - 1) & iA;
                                            ekal ekalVar3 = (ekal) atomicReferenceArray3.get(length3);
                                            ekal ekalVarE2 = ekalVar3;
                                            while (true) {
                                                if (ekalVarE2 == null) {
                                                    ejzqVarB.d++;
                                                    ekal ekalVarD2 = ejzqVarB.d(obj, iA, ekalVar3);
                                                    ejzqVarB.z(ekalVarD2, objA, jA2);
                                                    atomicReferenceArray3.set(length3, ekalVarD2);
                                                    ejzqVarB.b = i2;
                                                    ejzqVarB.l(ekalVarD2);
                                                    ejzqVarB.unlock();
                                                    break;
                                                }
                                                Object objJ3 = ekalVarE2.j();
                                                if (ekalVarE2.a() == iA && objJ3 != null && ekakVar3.h.c(obj, objJ3)) {
                                                    ejzz ejzzVarD2 = ekalVarE2.d();
                                                    Object obj4 = ejzzVarD2.get();
                                                    if (ejzlVar2 == ejzzVarD2 || (obj4 == null && ejzzVarD2 != ekak.b)) {
                                                        ejzqVarB.d++;
                                                        ejzlVar2.f();
                                                        ejzqVarB.z(ekalVarE2, objA, jA2);
                                                        ejzqVarB.b = i2;
                                                        ejzqVarB.l(ekalVarE2);
                                                        ejzqVarB.unlock();
                                                    } else {
                                                        ejzqVarB.x(obj, objA, 0, 2);
                                                        ejzqVarB.unlock();
                                                    }
                                                } else {
                                                    ekalVarE2 = ekalVarE2.e();
                                                }
                                            }
                                            ejzqVarB.t();
                                        } finally {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj2 = ejzlVar;
                                    }
                                }
                                ejyf ejyfVar2 = ejzqVarB.n;
                            } catch (Throwable th3) {
                                ejyf ejyfVar3 = ejzqVarB.n;
                                throw th3;
                            }
                        } else {
                            objA = ejzqVarB.i(ekalVarD, obj, ejzzVarD);
                        }
                    } finally {
                    }
                } else {
                    long jA3 = ejzqVarB.a.p.a();
                    objA = ejzqVarB.g(ekalVarB, jA3);
                    if (objA != null) {
                        ejzqVarB.q(ekalVarB, jA3);
                        ejyf ejyfVar4 = ejzqVarB.n;
                    } else {
                        ejzz ejzzVarD3 = ekalVarB.d();
                        if (ejzzVarD3.g()) {
                            objA = ejzqVarB.i(ekalVarB, obj, ejzzVarD3);
                        }
                    }
                }
                return objA;
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause instanceof Error) {
                    throw new eoqi((Error) cause);
                }
                if (cause instanceof RuntimeException) {
                    throw new eotd(cause);
                }
                throw e;
            }
        } finally {
            ejzqVarB.o();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejvr
    public final V apply(K k) {
        return (V) e(k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(Object obj) {
        try {
            return a(obj);
        } catch (ExecutionException e) {
            throw new eotd(e.getCause());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejzn
    Object writeReplace() {
        return new ejzk(this.a);
    }
}
