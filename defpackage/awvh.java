package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awvh implements awzf, awzo, awvl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/myidentity/CachedMyIdentityManager");
    public final awye b;
    public final fcsu c;
    public final fcsu d;
    private final fdjx e;
    private final fdjx f;
    private final ardl g;
    private final eizx h = new eizx();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awvh(awye awyeVar, fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar, fdjx fdjxVar2, ardl ardlVar) {
        this.b = awyeVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fdjxVar;
        this.f = fdjxVar2;
        this.g = ardlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object m(fcxy fcxyVar) {
        return ejaa.a(this.f, this.h, new awux(this, null)).c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object n(fcxy fcxyVar) {
        ekgb ekgbVarA = this.b.a();
        if (!ekgbVarA.isEmpty()) {
            return ekgbVarA;
        }
        Object objM = m(fcxyVar);
        return objM == fcyl.a ? objM : (Iterable) objM;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final axcm a(String str) {
        return ((awzf) this.c.b()).a(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final eiju b() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new awuv(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final eiju c(axcm axcmVar) {
        return auvw.c(this.e, fcyi.a, fdjz.a, new awvb(this, axcmVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzo
    @fcsv
    public final eiju d() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new awvg(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        awut awutVar;
        Object obj;
        if (fcxyVar instanceof awut) {
            awutVar = (awut) fcxyVar;
            int i = awutVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                awutVar.d = i - Integer.MIN_VALUE;
            } else {
                awutVar = new awut(this, fcxyVar);
            }
        }
        Object obj2 = awutVar.b;
        Object obj3 = fcyl.a;
        int i2 = awutVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            if (this.g.a()) {
                fdkf fdkfVarA = ejaa.a(this.f, this.h, new awuu(this, null));
                awutVar.d = 1;
                Object objC = fdkfVarA.c(awutVar);
                if (objC != obj3) {
                    return objC;
                }
            } else {
                ekhx ekhxVar = this.b.a;
                ekhxVar.getClass();
                if (ekhxVar.isEmpty()) {
                    awutVar.d = 3;
                    Object objC2 = ejaa.a(this.f, this.h, new awus(this, null)).c(awutVar);
                    if (objC2 != obj3) {
                        return objC2;
                    }
                } else {
                    awutVar.a = ekhxVar;
                    awutVar.d = 2;
                    Object objN = n(awutVar);
                    if (objN != obj3) {
                        obj = ekhxVar;
                        obj2 = objN;
                    }
                }
            }
            return obj3;
        }
        if (i2 == 1) {
            fctl.b(obj2);
            return obj2;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return obj2;
        }
        obj = awutVar.a;
        fctl.b(obj2);
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : (Iterable) obj2) {
            if (((ekhx) obj).contains(((awxn) obj4).b())) {
                arrayList.add(obj4);
            }
        }
        if (arrayList.size() == ((ekhx) obj).size()) {
            return arrayList;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final Object f(fcxy fcxyVar) {
        return n(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        awuy awuyVar;
        if (fcxyVar instanceof awuy) {
            awuyVar = (awuy) fcxyVar;
            int i = awuyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awuyVar.c = i - Integer.MIN_VALUE;
            } else {
                awuyVar = new awuy(this, fcxyVar);
            }
        }
        Object objM = awuyVar.a;
        Object obj = fcyl.a;
        int i2 = awuyVar.c;
        if (i2 == 0) {
            fctl.b(objM);
            Optional optionalB = this.b.b(axcmVar);
            if (optionalB.isPresent()) {
                return optionalB.get();
            }
            awuyVar.d = axcmVar;
            awuyVar.c = 1;
            objM = m(awuyVar);
            if (objM == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = awuyVar.d;
            fctl.b(objM);
        }
        Optional optionalB2 = this.b.b(axcmVar);
        if (optionalB2.isPresent()) {
            return optionalB2.get();
        }
        Objects.toString(axcmVar);
        throw new IllegalArgumentException("No MyIdentity found for token ".concat(String.valueOf(axcmVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c3, code lost:
    
        if (r10 == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(int i, fcxy fcxyVar) throws Throwable {
        awuz awuzVar;
        Object next;
        if (fcxyVar instanceof awuz) {
            awuzVar = (awuz) fcxyVar;
            int i2 = awuzVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awuzVar.d = i2 - Integer.MIN_VALUE;
            } else {
                awuzVar = new awuz(this, fcxyVar);
            }
        }
        Object objC = awuzVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = awuzVar.d;
        Object obj = null;
        if (i3 == 0) {
            fctl.b(objC);
            if (i < 0) {
                throw new IllegalArgumentException("Passing invalid subId to MyIdentityManager");
            }
            fdkf fdkfVarA = ejaa.a(this.e, this.h, new awva(this, null));
            awuzVar.a = i;
            awuzVar.d = 1;
            objC = fdkfVarA.c(awuzVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = awuzVar.a;
            fctl.b(objC);
            Iterator it = ((Iterable) objC).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (((awxn) next2).j().contains(new Integer(i))) {
                    obj = next2;
                    break;
                }
            }
            awxn awxnVar = (awxn) obj;
            if (awxnVar != null) {
                return awxnVar;
            }
            throw new IllegalArgumentException(a.g(i, "No MyIdentity found for subId "));
        }
        i = awuzVar.a;
        fctl.b(objC);
        Iterator it2 = ((Iterable) objC).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (((awxn) next).j().contains(new Integer(i))) {
                break;
            }
        }
        awxn awxnVar2 = (awxn) next;
        if (awxnVar2 != null) {
            return awxnVar2;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleCME");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.w, new Integer(i));
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/core/myidentity/CachedMyIdentityManager", "getMyIdentityBySubId", 63, "CachedMyIdentityManager.kt")).q("getMyIdentityBySubId: can't find its identity from cache");
        awuzVar.a = i;
        awuzVar.d = 2;
        objC = ejaa.a(this.f, this.h, new awvf(this, null)).c(awuzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        awvc awvcVar;
        if (fcxyVar instanceof awvc) {
            awvcVar = (awvc) fcxyVar;
            int i = awvcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awvcVar.c = i - Integer.MIN_VALUE;
            } else {
                awvcVar = new awvc(this, fcxyVar);
            }
        }
        Object objE = awvcVar.a;
        Object obj = fcyl.a;
        int i2 = awvcVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objE);
            awvcVar.d = axcmVar;
            awvcVar.c = 1;
            objE = e(awvcVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = awvcVar.d;
            fctl.b(objE);
        }
        Iterable iterable = (Iterable) objE;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (fdbq.f(((awxn) it.next()).b(), axcmVar)) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzo
    public final Object j(fcxy fcxyVar) {
        Object objC = ejaa.a(this.f, this.h, new awve(this, null)).c(fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073 A[LOOP:0: B:22:0x006d->B:24:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) {
        awur awurVar;
        Iterable iterable;
        Iterator it;
        if (fcxyVar instanceof awur) {
            awurVar = (awur) fcxyVar;
            int i = awurVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                awurVar.d = i - Integer.MIN_VALUE;
            } else {
                awurVar = new awur(this, fcxyVar);
            }
        }
        Object objE = awurVar.b;
        Object obj = fcyl.a;
        int i2 = awurVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            awzf awzfVar = (awzf) this.c.b();
            awurVar.d = 1;
            objE = awzfVar.e(awurVar);
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = awurVar.a;
            fctl.b(objE);
            iterable = obj2;
            awye awyeVar = this.b;
            ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
            it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((awxn) it.next()).b());
            }
            awyeVar.c(arrayList);
            return iterable;
        }
        fctl.b(objE);
        Iterable iterable2 = (Iterable) objE;
        awurVar.a = iterable2;
        awurVar.d = 2;
        Object objL = l(awurVar);
        if (objL != obj) {
            iterable = iterable2;
            objE = objL;
            awye awyeVar2 = this.b;
            ArrayList arrayList2 = new ArrayList(fcva.p(iterable, 10));
            it = iterable.iterator();
            while (it.hasNext()) {
            }
            awyeVar2.c(arrayList2);
            return iterable;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        awuw awuwVar;
        if (fcxyVar instanceof awuw) {
            awuwVar = (awuw) fcxyVar;
            int i = awuwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awuwVar.c = i - Integer.MIN_VALUE;
            } else {
                awuwVar = new awuw(this, fcxyVar);
            }
        }
        Object objF = awuwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awuwVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            awzf awzfVar = (awzf) this.c.b();
            awuwVar.c = 1;
            objF = awzfVar.f(awuwVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
        }
        awye awyeVar = this.b;
        awyeVar.d((Iterable) objF);
        ekgb ekgbVarA = awyeVar.a();
        ekgbVarA.getClass();
        return ekgbVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awvl
    public final Object o(Iterable iterable, Iterable iterable2, fcxy fcxyVar) {
        Object objC = ejaa.a(this.e, this.h, new awvd(this, iterable, iterable2, null)).c(fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awvl
    public final /* synthetic */ Object q(axcm axcmVar, String str) {
        return fctx.a;
    }

    @Override // defpackage.awvl
    public final /* synthetic */ void p() {
    }
}
