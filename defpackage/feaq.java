package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class feaq implements fdiq, feal, fear, fdne {
    public final fcyh a;
    public Object c;
    public final fdhz b = new fdhz(feat.b, fdia.a);
    private List e = new ArrayList(2);
    private int f = -1;
    public Object d = feat.e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public feaq(fcyh fcyhVar) {
        this.a = fcyhVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:boolean:0x0004: INSTANCE_OF 
      (wrap:java.lang.Object:0x0002: IGET (wrap:fdhz:0x0000: IGET (r1v0 feaq) A[WRAPPED] (LINE:1) feaq.b fdhz) A[WRAPPED] (LINE:3) fdhz.a java.lang.Object)
     A[WRAPPED] (LINE:5) fean) != false) ? (wrap:java.lang.Object:0x0008: INVOKE (r1v0 feaq), (r2v0 fcxy) DIRECT call: feaq.l(fcxy):java.lang.Object A[MD:(fcxy):java.lang.Object (m), WRAPPED] (LINE:9)) : (wrap:java.lang.Object:0x000d: INVOKE (r1v0 feaq), (r2v0 fcxy) VIRTUAL call: feaq.e(fcxy):java.lang.Object A[MD:(fcxy):java.lang.Object throws java.lang.Throwable (m), WRAPPED] (LINE:14)) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object d(feaq feaqVar, fcxy fcxyVar) {
        return feaqVar.b.a instanceof fean ? feaqVar.l(fcxyVar) : feaqVar.e(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object l(fcxy fcxyVar) {
        boolean z = fdkb.a;
        fdhz fdhzVar = this.b;
        Object obj = fdhzVar.a;
        obj.getClass();
        fean feanVar = (fean) obj;
        Object obj2 = this.d;
        List<fean> list = this.e;
        if (list != null) {
            for (fean feanVar2 : list) {
                if (feanVar2 != feanVar) {
                    feanVar2.c();
                }
            }
            fdhzVar.c(feat.c);
            this.d = feat.e;
            this.e = null;
        }
        return !fdkb.b ? feanVar.a(feanVar.b(obj2), fcxyVar) : f(feanVar, obj2, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fean m(Object obj) {
        List list = this.e;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((fean) next).a == obj) {
                obj2 = next;
                break;
            }
        }
        fean feanVar = (fean) obj2;
        if (feanVar != null) {
            return feanVar;
        }
        throw new IllegalStateException(a.h(obj, "Clause with object ", " is not found"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdne
    public final void C(fdzf fdzfVar, int i) {
        this.c = fdzfVar;
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.feal
    public final void a(feam feamVar, fdat fdatVar) {
        h(new fean(feamVar.a, feamVar.b, feamVar.c, null, fdatVar), false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdiq
    public final void b(Throwable th) {
        fdhz fdhzVar;
        Object obj;
        do {
            fdhzVar = this.b;
            obj = fdhzVar.a;
            if (obj == feat.c) {
                return;
            }
        } while (!fdhzVar.d(obj, feat.d));
        List list = this.e;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((fean) it.next()).c();
            }
            this.d = feat.e;
            this.e = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(Object obj, Object obj2) {
        while (true) {
            fdhz fdhzVar = this.b;
            Object obj3 = fdhzVar.a;
            if (obj3 instanceof fdis) {
                fean feanVarM = m(obj);
                if (feanVarM != null && fdhzVar.d(obj3, feanVarM)) {
                    fdis fdisVar = (fdis) obj3;
                    this.d = obj2;
                    Object objL = fdisVar.l(fctx.a, null);
                    if (objL == null) {
                        this.d = feat.e;
                        return 2;
                    }
                    fdisVar.c(objL);
                    return 0;
                }
            } else {
                if (fdbq.f(obj3, feat.c) || (obj3 instanceof fean)) {
                    return 3;
                }
                if (fdbq.f(obj3, feat.d)) {
                    return 2;
                }
                if (fdbq.f(obj3, feat.b)) {
                    if (fdhzVar.d(obj3, fcva.b(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        Objects.toString(obj3);
                        throw new IllegalStateException("Unexpected state: ".concat(String.valueOf(obj3)));
                    }
                    if (fdhzVar.d(obj3, fcva.ai((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        feao feaoVar;
        if (fcxyVar instanceof feao) {
            feaoVar = (feao) fcxyVar;
            int i = feaoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                feaoVar.c = i - Integer.MIN_VALUE;
            } else {
                feaoVar = new feao(this, fcxyVar);
            }
        }
        Object obj = feaoVar.a;
        Object obj2 = fcyl.a;
        int i2 = feaoVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feaoVar.c = 1;
            fdiu fdiuVar = new fdiu(fcym.c(feaoVar), 1);
            fdiuVar.B();
            fdhz fdhzVar = this.b;
            while (true) {
                Object obj3 = fdhzVar.a;
                fdzi fdziVar = feat.b;
                if (obj3 == fdziVar) {
                    if (fdhzVar.d(obj3, fdiuVar)) {
                        fdiuVar.D(this);
                        break;
                    }
                } else if (obj3 instanceof List) {
                    if (fdhzVar.d(obj3, fdziVar)) {
                        Iterator it = ((Iterable) obj3).iterator();
                        while (it.hasNext()) {
                            fean feanVarM = m(it.next());
                            feanVarM.getClass();
                            feanVarM.d = null;
                            feanVarM.e = -1;
                            h(feanVarM, true);
                        }
                    }
                } else {
                    if (!(obj3 instanceof fean)) {
                        Objects.toString(obj3);
                        throw new IllegalStateException("unexpected state: ".concat(String.valueOf(obj3)));
                    }
                    fdiuVar.f(fctx.a, null);
                }
            }
            Object objM = fdiuVar.m();
            if (objM != obj2) {
                objM = fctx.a;
            }
            if (objM != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        fctl.b(obj);
        feaoVar.c = 2;
        Object objL = l(feaoVar);
        return objL == obj2 ? obj2 : objL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fean feanVar, Object obj, fcxy fcxyVar) throws Throwable {
        feap feapVar;
        if (fcxyVar instanceof feap) {
            feapVar = (feap) fcxyVar;
            int i = feapVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                feapVar.c = i - Integer.MIN_VALUE;
            } else {
                feapVar = new feap(this, fcxyVar);
            }
        }
        Object obj2 = feapVar.a;
        Object obj3 = fcyl.a;
        int i2 = feapVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return obj2;
            }
            fctl.b(obj2);
            Object objB = feanVar.b(obj);
            feapVar.c = 1;
            Object objA = feanVar.a(objB, feapVar);
            return objA == obj3 ? obj3 : objA;
        } catch (Throwable th) {
            if (fdkb.b) {
                throw fdzh.a(th, feapVar);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fear
    public final void g(fdks fdksVar) {
        this.c = fdksVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(fean feanVar, boolean z) {
        boolean z2 = fdkb.a;
        fdhz fdhzVar = this.b;
        if (fdhzVar.a instanceof fean) {
            return;
        }
        if (!z) {
            Object obj = feanVar.a;
            List list = this.e;
            list.getClass();
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((fean) it.next()).a == obj) {
                        Objects.toString(obj);
                        throw new IllegalStateException("Cannot use select clauses on the same object: ".concat(obj.toString()));
                    }
                }
            }
        }
        feanVar.b.a(feanVar.a, this, feanVar.c);
        if (this.d != feat.e) {
            fdhzVar.c(feanVar);
            return;
        }
        if (!z) {
            List list2 = this.e;
            list2.getClass();
            list2.add(feanVar);
        }
        feanVar.d = this.c;
        feanVar.e = this.f;
        this.c = null;
        this.f = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fear
    public final void i(Object obj) {
        this.d = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fear
    public final boolean j(Object obj, Object obj2) {
        return c(obj, obj2) == 0;
    }
}
