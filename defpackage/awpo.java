package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.time.Instant;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awpo implements awvl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/group/GroupSyncTrigger");
    public final fdjx b;
    public final awnf c;
    public final ardl d;
    public final cogw e;
    public final fcsu f;
    public final awzf g;
    public final awyu h;
    public final eizx i;
    private final fcyh j;
    private final cnic k;
    private final awjh l;
    private final lkb m;
    private final fcsu n;
    private final ains o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awpo(fdjx fdjxVar, fcyh fcyhVar, cnic cnicVar, awnf awnfVar, awjh awjhVar, ardl ardlVar, lkb lkbVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, ains ainsVar, awzf awzfVar, awyu awyuVar, eizx eizxVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        awnfVar.getClass();
        awjhVar.getClass();
        ardlVar.getClass();
        lkbVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        ainsVar.getClass();
        awzfVar.getClass();
        awyuVar.getClass();
        eizxVar.getClass();
        this.b = fdjxVar;
        this.j = fcyhVar;
        this.k = cnicVar;
        this.c = awnfVar;
        this.l = awjhVar;
        this.d = ardlVar;
        this.m = lkbVar;
        this.e = cogwVar;
        this.n = fcsuVar;
        this.f = fcsuVar2;
        this.o = ainsVar;
        this.g = awzfVar;
        this.h = awyuVar;
        this.i = eizxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r7 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        awoy awoyVar;
        if (fcxyVar instanceof awoy) {
            awoyVar = (awoy) fcxyVar;
            int i = awoyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awoyVar.c = i - Integer.MIN_VALUE;
            } else {
                awoyVar = new awoy(this, fcxyVar);
            }
        }
        Object objE = awoyVar.a;
        Object obj = fcyl.a;
        int i2 = awoyVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            awoyVar.d = axcmVar;
            awoyVar.c = 1;
            objE = e(awoyVar);
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = awoyVar.d;
            fctl.b(objE);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) objE) {
                awmp awmpVar = (awmp) obj2;
                if (((awmt) awmpVar.d).k || awmpVar.c.b(axcmVar)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((awmp) it.next()).a);
            }
            return fcva.av(arrayList2);
        }
        axcmVar = awoyVar.d;
        fctl.b(objE);
        awnf awnfVar = this.c;
        List listAo = fcva.ao((Set) objE);
        awoyVar.d = axcmVar;
        awoyVar.c = 2;
        objE = awnfVar.n(listAo, false, awoyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x00a1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (r10 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (r10 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b3, code lost:
    
        if (r10 != r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0083 -> B:33:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0097 -> B:31:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a0 -> B:33:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0106 -> B:49:0x0107). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        awoz awozVar;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        ArrayList arrayList2;
        if (fcxyVar instanceof awoz) {
            awozVar = (awoz) fcxyVar;
            int i = awozVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                awozVar.f = i - Integer.MIN_VALUE;
            } else {
                awozVar = new awoz(this, fcxyVar);
            }
        }
        Object objA = awozVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = awozVar.f;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVar = this.j;
            awpe awpeVar = new awpe(this, null);
            awozVar.f = 1;
            objA = fdin.a(fcyhVar, awpeVar, awozVar);
        } else if (i2 == 1) {
            fctl.b(objA);
        } else {
            if (i2 == 2) {
                ?? r2 = awozVar.b;
                ?? r6 = awozVar.a;
                fctl.b(objA);
                Iterator it3 = r2;
                ArrayList arrayList3 = r6;
                awjl awjlVarB = awjg.a((awpx) objA);
                it = it3;
                arrayList = arrayList3;
                if (awjlVarB != null) {
                    arrayList.add(awjlVarB);
                }
                if (it.hasNext()) {
                    bojh bojhVar = (bojh) it.next();
                    awjlVarB = bojhVar.B();
                    it = it;
                    arrayList = arrayList;
                    if (awjlVarB == null) {
                        String strAe = bojhVar.ae();
                        if (strAe != null) {
                            awnf awnfVar = this.c;
                            awozVar.a = arrayList;
                            awozVar.b = it;
                            awozVar.f = 2;
                            objA = awnfVar.m(strAe, awozVar);
                            it3 = it;
                            arrayList3 = arrayList;
                        } else {
                            awjlVarB = null;
                            it = it;
                            arrayList = arrayList;
                        }
                    }
                    if (awjlVarB != null) {
                    }
                    if (it.hasNext()) {
                        awjh awjhVar = this.l;
                        awozVar.a = null;
                        awozVar.b = null;
                        awozVar.f = 3;
                        objA = awjhVar.f(arrayList, awozVar);
                    }
                }
                return fcylVar;
            }
            if (i2 == 3) {
                fctl.b(objA);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : (Iterable) objA) {
                    if (((awjb) obj).b == awja.c) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(fcva.p(arrayList4, 10));
                it2 = arrayList4.iterator();
                arrayList2 = arrayList5;
                if (it2.hasNext()) {
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r22 = awozVar.c;
                ?? r4 = awozVar.b;
                ?? r5 = awozVar.a;
                fctl.b(objA);
                ArrayList arrayList6 = r22;
                Iterator it4 = r4;
                arrayList6.add((awpx) objA);
                arrayList2 = r5;
                it2 = it4;
                if (it2.hasNext()) {
                    awjb awjbVar = (awjb) it2.next();
                    awnf awnfVar2 = this.c;
                    awjl awjlVar = awjbVar.a;
                    awozVar.a = arrayList2;
                    awozVar.b = it2;
                    awozVar.c = arrayList2;
                    awozVar.f = 4;
                    objA = awnfVar2.k(awjlVar, awozVar);
                    if (objA != fcylVar) {
                        r5 = arrayList2;
                        arrayList6 = arrayList2;
                        it4 = it2;
                        arrayList6.add((awpx) objA);
                        arrayList2 = r5;
                        it2 = it4;
                        if (it2.hasNext()) {
                            return fcva.av(arrayList2);
                        }
                    }
                    return fcylVar;
                }
            }
        }
        ekgb ekgbVar = (ekgb) objA;
        ekgbVar.getClass();
        arrayList = new ArrayList();
        it = ekgbVar.iterator();
        if (it.hasNext()) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(axcm axcmVar, String str, fcxy fcxyVar) throws Throwable {
        awpf awpfVar;
        Map mapUnmodifiableMap;
        awpr awprVar;
        if (fcxyVar instanceof awpf) {
            awpfVar = (awpf) fcxyVar;
            int i = awpfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awpfVar.c = i - Integer.MIN_VALUE;
            } else {
                awpfVar = new awpf(this, fcxyVar);
            }
        }
        Object objC = awpfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awpfVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            fdpl fdplVarB = this.m.b();
            awpfVar.d = axcmVar;
            awpfVar.e = str;
            awpfVar.c = 1;
            objC = fdtc.c(fdplVarB, awpfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = awpfVar.e;
            axcmVar = awpfVar.d;
            fctl.b(objC);
        }
        awpt awptVar = (awpt) objC;
        if (awptVar == null || (mapUnmodifiableMap = DesugarCollections.unmodifiableMap(awptVar.b)) == null || (awprVar = (awpr) mapUnmodifiableMap.get(axcmVar.b())) == null) {
            return true;
        }
        evvp evvpVar = awprVar.c;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        fcsu fcsuVar = this.n;
        Instant instantD = evxd.d(evvpVar);
        Object objB = fcsuVar.b();
        objB.getClass();
        int iCompareTo = instantD.plus(evxd.c((evrj) objB)).compareTo(this.e.f());
        boolean zF = fdbq.f(awprVar.d, str);
        boolean z2 = !zF;
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCME");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.z, axcmVar);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/core/group/GroupSyncTrigger", "isGroupSyncNeeded", 291, "GroupSyncTrigger.kt")).H("intervalPassed=%s, verifiedAddressChanged=%s", iCompareTo < 0, z2);
        if (iCompareTo >= 0 && zF) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(axcm axcmVar, Set set, fcxy fcxyVar) throws Throwable {
        awpj awpjVar;
        if (fcxyVar instanceof awpj) {
            awpjVar = (awpj) fcxyVar;
            int i = awpjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awpjVar.c = i - Integer.MIN_VALUE;
            } else {
                awpjVar = new awpj(this, fcxyVar);
            }
        }
        Object objC = awpjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awpjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Object obj = axcmVar.b;
            Objects.toString(obj);
            String strValueOf = String.valueOf(obj);
            cnic cnicVar = this.k;
            cnia cniaVar = (cnia) cnib.a.createBuilder();
            cniaVar.getClass();
            axfx axfxVarB = awzn.b(axcmVar);
            cniaVar.copyOnWrite();
            cnib cnibVar = (cnib) cniaVar.instance;
            cnibVar.c = axfxVarB;
            cnibVar.b |= 1;
            DesugarCollections.unmodifiableList(cnibVar.d).getClass();
            ArrayList arrayList = new ArrayList(fcva.p(set, 10));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(awou.b((awpx) it.next()));
            }
            cniaVar.copyOnWrite();
            cnib cnibVar2 = (cnib) cniaVar.instance;
            evtg evtgVar = cnibVar2.d;
            if (!evtgVar.c()) {
                cnibVar2.d = evsn.mutableCopy(evtgVar);
            }
            String strConcat = "GroupSyncTrigger_".concat(strValueOf);
            evpz.addAll(arrayList, cnibVar2.d);
            evsn evsnVarBuild = cniaVar.build();
            evsnVarBuild.getClass();
            caxr caxrVar = new caxr();
            caxrVar.b = strConcat;
            eiju eijuVarB = ((cazj) cnicVar.a.b()).b(cbcu.g("sync_rcs_groups", (cnib) evsnVarBuild, caxrVar.a()));
            awpjVar.c = 1;
            objC = fdxs.c(eijuVarB, awpjVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h(boolean z, fcxy fcxyVar) {
        return fdin.a(this.b.hE(), new awpl(this, z, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x015b */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x015b, code lost:
    
        if (r13 != r1) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7 A[PHI: r11 r12 r14
      0x00c7: PHI (r11v10 java.lang.String) = (r11v7 java.lang.String), (r11v13 java.lang.String) binds: [B:32:0x00c5, B:17:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r12v8 axcm) = (r12v5 axcm), (r12v10 axcm) binds: [B:32:0x00c5, B:17:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r14v9 java.lang.Object) = (r14v8 java.lang.Object), (r14v1 java.lang.Object) binds: [B:32:0x00c5, B:17:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0168 A[PHI: r11 r12
      0x0168: PHI (r11v19 cazi) = (r11v28 cazi), (r11v29 cazi) binds: [B:43:0x013f, B:48:0x015d] A[DONT_GENERATE, DONT_INLINE]
      0x0168: PHI (r12v18 java.lang.Object) = (r12v22 java.lang.Object), (r12v23 java.lang.Object) binds: [B:43:0x013f, B:48:0x015d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0181 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v0, types: [awpo] */
    /* JADX WARN: Type inference failed for: r11v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r12v21, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(axcm axcmVar, String str, boolean z, fcxy fcxyVar) throws Throwable {
        awpm awpmVar;
        awnf awnfVar;
        axcm axcmVar2;
        String str2;
        Set set;
        String str3;
        Object obj;
        axcm axcmVar3;
        Object objC;
        ?? r12;
        cazi caziVar;
        Boolean bool;
        Object obj2;
        cazi caziVar2;
        eiju eijuVarA;
        if (fcxyVar instanceof awpm) {
            awpmVar = (awpm) fcxyVar;
            int i = awpmVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                awpmVar.h = i - Integer.MIN_VALUE;
            } else {
                awpmVar = new awpm(this, fcxyVar);
            }
        }
        Object objF = awpmVar.f;
        fcyl fcylVar = fcyl.a;
        switch (awpmVar.h) {
            case 0:
                fctl.b(objF);
                awpmVar.a = axcmVar;
                awpmVar.b = str;
                awpmVar.e = z;
                awpmVar.h = 1;
                objF = f(axcmVar, str, awpmVar);
                if (objF != fcylVar) {
                    if (((Boolean) objF).booleanValue() && !z) {
                        return fcvq.a;
                    }
                    awnfVar = this.c;
                    awpmVar.a = axcmVar;
                    awpmVar.b = str;
                    awpmVar.h = 2;
                    if (awnfVar.r(axcmVar, awpmVar) != fcylVar) {
                        String str4 = str;
                        axcmVar2 = axcmVar;
                        str2 = str4;
                        awpmVar.a = axcmVar2;
                        awpmVar.b = str2;
                        awpmVar.h = 3;
                        objF = d(axcmVar2, awpmVar);
                        if (objF != fcylVar) {
                            set = (Set) objF;
                            if (!set.isEmpty()) {
                                return set;
                            }
                            awpmVar.a = axcmVar2;
                            awpmVar.b = str2;
                            awpmVar.c = set;
                            awpmVar.h = 4;
                            objF = g(axcmVar2, set, awpmVar);
                            if (objF != fcylVar) {
                                str3 = str2;
                                obj = set;
                                axcmVar3 = axcmVar2;
                                cazi caziVar3 = (cazi) objF;
                                eiju eijuVarB = caziVar3.b();
                                eijuVarB.getClass();
                                awpmVar.a = axcmVar3;
                                awpmVar.b = str3;
                                awpmVar.c = obj;
                                awpmVar.d = caziVar3;
                                awpmVar.h = 5;
                                objC = fdxs.c(eijuVarB, awpmVar);
                                if (objC != fcylVar) {
                                    r12 = obj;
                                    caziVar = caziVar3;
                                    objF = objC;
                                    bool = (Boolean) objF;
                                    ekrw ekrwVarH = a.h();
                                    ekrwVarH.X(eksq.a, "BugleCME");
                                    ekrd ekrdVar = (ekrd) ekrwVarH;
                                    ekrdVar.X(cqnc.z, axcmVar3);
                                    ekrdVar.X(cqnc.I, str3);
                                    ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/core/group/GroupSyncTrigger", "tryGroupSyncIfNeeded", BasePaymentResult.ERROR_REQUEST_FAILED, "GroupSyncTrigger.kt");
                                    int size = r12.size();
                                    bool.getClass();
                                    ekrdVar2.x("Sync %d groups, scheduled: %s.", size, bool.booleanValue());
                                    caziVar2 = caziVar;
                                    obj2 = r12;
                                    if (!bool.booleanValue()) {
                                        awpmVar.a = r12;
                                        awpmVar.b = caziVar;
                                        awpmVar.c = null;
                                        awpmVar.d = null;
                                        awpmVar.h = 6;
                                        Object objA = this.m.a(new awpn(axcmVar3, this, str3, null), awpmVar);
                                        if (objA != fcylVar) {
                                            objA = fctx.a;
                                            break;
                                        }
                                    } else {
                                        eijuVarA = caziVar2.a();
                                        eijuVarA.getClass();
                                        awpmVar.a = obj2;
                                        awpmVar.b = null;
                                        awpmVar.c = null;
                                        awpmVar.d = null;
                                        awpmVar.h = 7;
                                        if (fdxs.c(eijuVarA, awpmVar) != fcylVar) {
                                            return obj2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                z = awpmVar.e;
                str = (String) awpmVar.b;
                axcmVar = (axcm) awpmVar.a;
                fctl.b(objF);
                if (((Boolean) objF).booleanValue()) {
                }
                awnfVar = this.c;
                awpmVar.a = axcmVar;
                awpmVar.b = str;
                awpmVar.h = 2;
                if (awnfVar.r(axcmVar, awpmVar) != fcylVar) {
                }
                return fcylVar;
            case 2:
                str2 = (String) awpmVar.b;
                axcmVar2 = (axcm) awpmVar.a;
                fctl.b(objF);
                awpmVar.a = axcmVar2;
                awpmVar.b = str2;
                awpmVar.h = 3;
                objF = d(axcmVar2, awpmVar);
                if (objF != fcylVar) {
                }
                return fcylVar;
            case 3:
                str2 = (String) awpmVar.b;
                axcmVar2 = (axcm) awpmVar.a;
                fctl.b(objF);
                set = (Set) objF;
                if (!set.isEmpty()) {
                }
                break;
            case 4:
                obj = awpmVar.c;
                String str5 = (String) awpmVar.b;
                axcm axcmVar4 = (axcm) awpmVar.a;
                fctl.b(objF);
                axcmVar3 = axcmVar4;
                str3 = str5;
                cazi caziVar32 = (cazi) objF;
                eiju eijuVarB2 = caziVar32.b();
                eijuVarB2.getClass();
                awpmVar.a = axcmVar3;
                awpmVar.b = str3;
                awpmVar.c = obj;
                awpmVar.d = caziVar32;
                awpmVar.h = 5;
                objC = fdxs.c(eijuVarB2, awpmVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 5:
                ?? r11 = awpmVar.d;
                Object obj3 = awpmVar.c;
                str3 = (String) awpmVar.b;
                axcmVar3 = (axcm) awpmVar.a;
                fctl.b(objF);
                caziVar = r11;
                r12 = obj3;
                bool = (Boolean) objF;
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleCME");
                ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                ekrdVar3.X(cqnc.z, axcmVar3);
                ekrdVar3.X(cqnc.I, str3);
                ekrd ekrdVar22 = (ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/core/group/GroupSyncTrigger", "tryGroupSyncIfNeeded", BasePaymentResult.ERROR_REQUEST_FAILED, "GroupSyncTrigger.kt");
                int size2 = r12.size();
                bool.getClass();
                ekrdVar22.x("Sync %d groups, scheduled: %s.", size2, bool.booleanValue());
                caziVar2 = caziVar;
                obj2 = r12;
                if (!bool.booleanValue()) {
                }
                return fcylVar;
            case 6:
                caziVar = (cazi) awpmVar.b;
                r12 = (Set) awpmVar.a;
                fctl.b(objF);
                this.o.e("Bugle.Rcs.Groups.GroupPrimitive.GroupSync.Counts", r12.size());
                caziVar2 = caziVar;
                obj2 = r12;
                eijuVarA = caziVar2.a();
                eijuVarA.getClass();
                awpmVar.a = obj2;
                awpmVar.b = null;
                awpmVar.c = null;
                awpmVar.d = null;
                awpmVar.h = 7;
                if (fdxs.c(eijuVarA, awpmVar) != fcylVar) {
                    return fcylVar;
                }
                break;
            case 7:
                Set set2 = (Set) awpmVar.a;
                fctl.b(objF);
                return set2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awvl
    public final /* synthetic */ Object o(Iterable iterable, Iterable iterable2, fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awvl
    public final void p() {
        if (this.d.a()) {
            auvw.m(this.b, null, new awpi(this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awvl
    public final Object q(axcm axcmVar, String str) {
        if (!this.d.a()) {
            return fctx.a;
        }
        auvw.m(this.b, null, new awph(this, axcmVar, str, null), 3);
        return fctx.a;
    }
}
