package defpackage;

import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chkj implements chjr {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/profile/analytics/ProfileRecurringMetricsLoggerImpl");
    public final fcsu a;
    private final fcsu c;
    private final fdjx d;
    private final chpz e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcyh i;
    private final fdap j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chkj(fcsu fcsuVar, fdjx fdjxVar, chpz chpzVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcyh fcyhVar, fcsu fcsuVar5) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcyhVar.getClass();
        fcsuVar5.getClass();
        this.c = fcsuVar;
        this.d = fdjxVar;
        this.e = chpzVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcyhVar;
        this.a = fcsuVar5;
        this.j = new elge(new chkd(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chjr
    public final eiju a() {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.d, eicg.a(fcyiVar), fdjzVar, new chjz(null, this)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chjr
    public final eiju b() {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.d, eicg.a(fcyiVar), fdjzVar, new chkc(null, this)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chjr
    public final eiju c() {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.d, eicg.a(fcyiVar), fdjzVar, new chki(null, this)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0139, code lost:
    
        if (r10 != r1) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0083 -> B:26:0x0084). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        chju chjuVar;
        Iterator it;
        Object next;
        aoer aoerVar;
        eiju eijuVarA;
        Iterator it2;
        ArrayList arrayList;
        if (fcxyVar instanceof chju) {
            chjuVar = (chju) fcxyVar;
            int i = chjuVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                chjuVar.f = i - Integer.MIN_VALUE;
            } else {
                chjuVar = new chju(this, fcxyVar);
            }
        }
        Object objC = chjuVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = chjuVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((aofc) this.g.b()).d().b();
            eijuVarB.getClass();
            chjuVar.f = 3;
            objC = fdxs.c(eijuVarB, chjuVar);
            if (objC != fcylVar) {
                objC.getClass();
                it = ((Iterable) objC).iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                aoerVar = (aoer) next;
                if (aoerVar != null) {
                }
                return null;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
            objC.getClass();
            Iterable iterable = (Iterable) objC;
            ArrayList arrayList2 = new ArrayList(fcva.p(iterable, 10));
            it2 = iterable.iterator();
            arrayList = arrayList2;
            if (it2.hasNext()) {
            }
        } else if (i2 == 2) {
            ?? r2 = chjuVar.c;
            ?? r3 = chjuVar.b;
            ?? r4 = chjuVar.a;
            fctl.b(objC);
            ArrayList arrayList3 = r2;
            Iterator it3 = r3;
            arrayList3.add((Optional) objC);
            arrayList = r4;
            it2 = it3;
            if (it2.hasNext()) {
                eiju eijuVarA2 = ((aoer) it2.next()).A(1, Optional.empty());
                chjuVar.a = arrayList;
                chjuVar.b = it2;
                chjuVar.c = arrayList;
                chjuVar.f = 2;
                objC = fdxs.c(eijuVarA2, chjuVar);
                if (objC != fcylVar) {
                    r4 = arrayList;
                    arrayList3 = arrayList;
                    it3 = it2;
                    arrayList3.add((Optional) objC);
                    arrayList = r4;
                    it2 = it3;
                    if (it2.hasNext()) {
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj : arrayList) {
                            Optional optional = (Optional) obj;
                            if (optional.isPresent() && ((aofd) optional.get()).e()) {
                                arrayList4.add(obj);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList(fcva.p(arrayList4, 10));
                        Iterator it4 = arrayList4.iterator();
                        while (it4.hasNext()) {
                            arrayList5.add((aofd) ((Optional) it4.next()).get());
                        }
                        return (aofd) fcva.P(arrayList5);
                    }
                }
                return fcylVar;
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                Optional optional2 = (Optional) objC;
                if (optional2 == null) {
                    return null;
                }
                return (aofd) fdct.b(optional2);
            }
            fctl.b(objC);
            objC.getClass();
            it = ((Iterable) objC).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((aoer) next).x()) {
                    break;
                }
            }
            aoerVar = (aoer) next;
            if (aoerVar != null || (eijuVarA = aoerVar.A(1, Optional.empty())) == null) {
                return null;
            }
            chjuVar.f = 4;
            objC = fdxs.c(eijuVarA, chjuVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        chjw chjwVar;
        if (fcxyVar instanceof chjw) {
            chjwVar = (chjw) fcxyVar;
            int i = chjwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chjwVar.c = i - Integer.MIN_VALUE;
            } else {
                chjwVar = new chjw(this, fcxyVar);
            }
        }
        Object obj = chjwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chjwVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            fcyh fcyhVarA = eicg.a(this.i);
            chjv chjvVar = new chjv(null);
            chjwVar.c = 1;
            Object objA = fdin.a(fcyhVarA, chjvVar, chjwVar);
            return objA == fcylVar ? fcylVar : objA;
        } catch (Exception e) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "BugleProfiles");
            ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/shared/profile/analytics/ProfileRecurringMetricsLoggerImpl", "getPeopleProfileConsumerState", 142, "ProfileRecurringMetricsLoggerImpl.kt")).q("Unexpected error in ProfileRecurringMetricsLoggerImpl#getPeopleProfileConsumerState");
            elqv elqvVar = elqv.a;
            elqvVar.getClass();
            return elqvVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        chkb chkbVar;
        if (fcxyVar instanceof chkb) {
            chkbVar = (chkb) fcxyVar;
            int i = chkbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chkbVar.c = i - Integer.MIN_VALUE;
            } else {
                chkbVar = new chkb(this, fcxyVar);
            }
        }
        Object obj = chkbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chkbVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            fcyh fcyhVarA = eicg.a(this.i);
            chka chkaVar = new chka(null, this);
            chkbVar.c = 1;
            Object objA = fdin.a(fcyhVarA, chkaVar, chkbVar);
            return objA == fcylVar ? fcylVar : objA;
        } catch (Exception e) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "BugleProfiles");
            ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/shared/profile/analytics/ProfileRecurringMetricsLoggerImpl", "getPeopleProfileProducerState", 114, "ProfileRecurringMetricsLoggerImpl.kt")).q("Unexpected error in ProfileRecurringMetricsLoggerImpl#getPeopleProfileProducerState");
            elqz elqzVar = elqz.a;
            elqzVar.getClass();
            return elqzVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r9 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
    
        if (r9 != r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b6, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008b -> B:28:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        chke chkeVar;
        Iterator it;
        if (fcxyVar instanceof chke) {
            chkeVar = (chke) fcxyVar;
            int i = chkeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chkeVar.d = i - Integer.MIN_VALUE;
            } else {
                chkeVar = new chke(this, fcxyVar);
            }
        }
        Object objC = chkeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chkeVar.d;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((aofc) this.g.b()).a().b();
            eijuVarB.getClass();
            chkeVar.d = 1;
            objC = fdxs.c(eijuVarB, chkeVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = chkeVar.a;
                fctl.b(objC);
                Iterator it2 = obj;
                final fdap fdapVar = new fdap() { // from class: chjs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        aofd aofdVar = (aofd) obj2;
                        boolean z2 = false;
                        if (aofdVar.d() && aofdVar.e()) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    }
                };
                Object objOrElse = ((Optional) objC).map(new Function() { // from class: chjt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return fdapVar.invoke(obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElse(false);
                objOrElse.getClass();
                it = it2;
                if (((Boolean) objOrElse).booleanValue()) {
                    z = true;
                } else if (it.hasNext()) {
                    eiju eijuVarA = ((aoer) it.next()).A(1, Optional.empty());
                    chkeVar.a = it;
                    chkeVar.d = 2;
                    objC = fdxs.c(eijuVarA, chkeVar);
                    it2 = it;
                }
                return Boolean.valueOf(z);
            }
            fctl.b(objC);
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            it = iterable.iterator();
            if (it.hasNext()) {
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, fcxy fcxyVar) throws Throwable {
        chkf chkfVar;
        enuq enuqVarA;
        enwm enwmVarA;
        boolean z2;
        enuq enuqVar;
        enwm enwmVar;
        int i;
        enwm enwmVar2;
        aisp aispVar;
        if (fcxyVar instanceof chkf) {
            chkfVar = (chkf) fcxyVar;
            int i2 = chkfVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chkfVar.f = i2 - Integer.MIN_VALUE;
            } else {
                chkfVar = new chkf(this, fcxyVar);
            }
        }
        Object objA = chkfVar.d;
        fcyl fcylVar = fcyl.a;
        int i3 = chkfVar.f;
        if (i3 == 0) {
            fctl.b(objA);
            chpz chpzVar = this.e;
            chkfVar.a = z;
            chkfVar.f = 1;
            chqg chqgVar = (chqg) chpzVar;
            objA = fdin.a(eicg.a(chqgVar.a), new chqb(null, chqgVar), chkfVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = chkfVar.c;
            z2 = chkfVar.a;
            Object obj = chkfVar.b;
            enwmVar = chkfVar.k;
            enuqVarA = chkfVar.j;
            enwmVarA = chkfVar.i;
            enwmVar2 = chkfVar.h;
            enuqVar = chkfVar.g;
            fctl.b(objA);
            aispVar = obj;
            enwmVar.c(((Boolean) objA).booleanValue());
            enwmVarA.d(z2);
            enuqVarA.b(enwmVar2.a());
            aispVar.a(i, enuqVar.a());
            return fctx.a;
        }
        z = chkfVar.a;
        fctl.b(objA);
        int iIntValue = ((Number) objA).intValue();
        aisp aispVar2 = (aisp) this.c.b();
        enuqVarA = enup.a((enkn) enko.a.createBuilder());
        enwmVarA = enwl.a((enkp) enkq.a.createBuilder());
        enwmVarA.b(iIntValue);
        fdap fdapVar = this.j;
        chkfVar.g = enuqVarA;
        chkfVar.h = enwmVarA;
        chkfVar.i = enwmVarA;
        chkfVar.j = enuqVarA;
        chkfVar.k = enwmVarA;
        chkfVar.b = aispVar2;
        chkfVar.a = z;
        chkfVar.c = 200718;
        chkfVar.f = 2;
        objA = fdapVar.invoke(chkfVar);
        if (objA != fcylVar) {
            z2 = z;
            enuqVar = enuqVarA;
            enwmVar = enwmVarA;
            i = 200718;
            enwmVar2 = enwmVar;
            aispVar = aispVar2;
            enwmVar.c(((Boolean) objA).booleanValue());
            enwmVarA.d(z2);
            enuqVarA.b(enwmVar2.a());
            aispVar.a(i, enuqVar.a());
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(boolean z, fcxy fcxyVar) throws Throwable {
        chkg chkgVar;
        enuq enuqVarA;
        enwm enwmVarA;
        boolean z2;
        enuq enuqVar;
        enwm enwmVar;
        int i;
        enwm enwmVar2;
        aisp aispVar;
        if (fcxyVar instanceof chkg) {
            chkgVar = (chkg) fcxyVar;
            int i2 = chkgVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chkgVar.f = i2 - Integer.MIN_VALUE;
            } else {
                chkgVar = new chkg(this, fcxyVar);
            }
        }
        Object objA = chkgVar.d;
        fcyl fcylVar = fcyl.a;
        int i3 = chkgVar.f;
        if (i3 == 0) {
            fctl.b(objA);
            chpz chpzVar = this.e;
            chkgVar.a = z;
            chkgVar.f = 1;
            chqg chqgVar = (chqg) chpzVar;
            objA = fdin.a(eicg.a(chqgVar.a), new chqc(null, chqgVar), chkgVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = chkgVar.c;
            z2 = chkgVar.a;
            Object obj = chkgVar.b;
            enwmVar = chkgVar.k;
            enuqVarA = chkgVar.j;
            enwmVarA = chkgVar.i;
            enwmVar2 = chkgVar.h;
            enuqVar = chkgVar.g;
            fctl.b(objA);
            aispVar = obj;
            enwmVar.c(((Boolean) objA).booleanValue());
            enwmVarA.d(z2);
            enuqVarA.b(enwmVar2.a());
            aispVar.a(i, enuqVar.a());
            return fctx.a;
        }
        z = chkgVar.a;
        fctl.b(objA);
        int iIntValue = ((Number) objA).intValue();
        aisp aispVar2 = (aisp) this.c.b();
        enuqVarA = enup.a((enkn) enko.a.createBuilder());
        enwmVarA = enwl.a((enkp) enkq.a.createBuilder());
        enwmVarA.b(iIntValue);
        fdap fdapVar = this.j;
        chkgVar.g = enuqVarA;
        chkgVar.h = enwmVarA;
        chkgVar.i = enwmVarA;
        chkgVar.j = enuqVarA;
        chkgVar.k = enwmVarA;
        chkgVar.b = aispVar2;
        chkgVar.a = z;
        chkgVar.c = 200719;
        chkgVar.f = 2;
        objA = fdapVar.invoke(chkgVar);
        if (objA != fcylVar) {
            z2 = z;
            enuqVar = enuqVarA;
            enwmVar = enwmVarA;
            i = 200719;
            enwmVar2 = enwmVar;
            aispVar = aispVar2;
            enwmVar.c(((Boolean) objA).booleanValue());
            enwmVarA.d(z2);
            enuqVarA.b(enwmVar2.a());
            aispVar.a(i, enuqVar.a());
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (h(r7, r0) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        chkh chkhVar;
        Boolean bool;
        if (fcxyVar instanceof chkh) {
            chkhVar = (chkh) fcxyVar;
            int i = chkhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chkhVar.c = i - Integer.MIN_VALUE;
            } else {
                chkhVar = new chkh(this, fcxyVar);
            }
        }
        Object objC = chkhVar.a;
        Object obj = fcyl.a;
        int i2 = chkhVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = ((cdku) this.f.b()).a();
            chkhVar.c = 1;
            objC = fdxs.c(eijuVarA, chkhVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            bool = chkhVar.d;
            fctl.b(objC);
            bool.getClass();
            boolean zBooleanValue = bool.booleanValue();
            chkhVar.d = null;
            chkhVar.c = 3;
        }
        bool = (Boolean) objC;
        bool.getClass();
        boolean zBooleanValue2 = bool.booleanValue();
        chkhVar.d = bool;
        chkhVar.c = 2;
        if (i(zBooleanValue2, chkhVar) != obj) {
            bool.getClass();
            boolean zBooleanValue3 = bool.booleanValue();
            chkhVar.d = null;
            chkhVar.c = 3;
        }
        return obj;
    }
}
