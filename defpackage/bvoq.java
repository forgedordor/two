package defpackage;

import android.graphics.Bitmap;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvoq implements bvmu {
    public final efwo a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final cfdf e;
    public final bvmv f;
    public final fcsu g;
    public final fdjx h;
    public final ekrg i;
    public final AtomicBoolean j;
    private final fcsu k;
    private final fcsu l;
    private final fdjx m;
    private final AtomicBoolean n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvoq(efwo efwoVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, cfdf cfdfVar, bvmv bvmvVar, fcsu fcsuVar6, fdjx fdjxVar, fdjx fdjxVar2) {
        efwoVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar5.getClass();
        bvmvVar.getClass();
        fcsuVar6.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.a = efwoVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.k = fcsuVar4;
        this.l = fcsuVar5;
        this.e = cfdfVar;
        this.f = bvmvVar;
        this.g = fcsuVar6;
        this.h = fdjxVar;
        this.m = fdjxVar2;
        this.i = ekrg.c("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl");
        this.j = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmu
    public final ehaw a(efwo efwoVar) {
        efwoVar.getClass();
        return new bvom(this, efwoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmu
    public final eiju b(List list) {
        list.getClass();
        return auvw.c(this.m, fcyi.a, fdjz.a, new bvoh(list, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmu
    public final eiju c() {
        return auvw.c(this.m, fcyi.a, fdjz.a, new bvoi(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmu
    public final eiju d() {
        return auvw.c(this.m, fcyi.a, fdjz.a, new bvok(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmu
    public final eiju e() {
        return auvw.c(this.m, fcyi.a, fdjz.a, new bvoo(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvmu
    public final eiju f() {
        return auvw.c(this.m, fcyi.a, fdjz.a, new bvop(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0052 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:97:? */
    /* JADX DEBUG: Type inference failed for r5v39. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009c A[PHI: r0 r2 r13
      0x009c: PHI (r0v8 java.lang.String) = (r0v4 java.lang.String), (r0v27 java.lang.String) binds: [B:35:0x011a, B:24:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x009c: PHI (r2v15 java.lang.Object) = (r2v13 java.lang.Object), (r2v1 java.lang.Object) binds: [B:35:0x011a, B:24:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x009c: PHI (r13v1 bvmq) = (r13v0 bvmq), (r13v2 bvmq) binds: [B:35:0x011a, B:24:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a8 A[PHI: r0 r2 r5 r6
      0x01a8: PHI (r0v38 bvlj) = (r0v33 bvlj), (r0v40 bvlj) binds: [B:56:0x01a4, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01a8: PHI (r2v28 java.lang.Object) = (r2v25 java.lang.Object), (r2v1 java.lang.Object) binds: [B:56:0x01a4, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01a8: PHI (r5v22 java.lang.String) = (r5v16 java.lang.String), (r5v27 java.lang.String) binds: [B:56:0x01a4, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01a8: PHI (r6v16 bvmq) = (r6v10 bvmq), (r6v18 bvmq) binds: [B:56:0x01a4, B:18:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r24v0, types: [bvoq] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(egbe egbeVar, fcxy fcxyVar) throws Throwable {
        bvog bvogVar;
        String str;
        Object objH;
        bvmq bvmqVar;
        String str2;
        String str3;
        bvlj bvljVar;
        String str4;
        bvmq bvmqVar2;
        bvlj bvljVar2;
        bvlj bvljVar3;
        bvmq bvmqVar3;
        Object objC;
        bvpr bvprVar;
        bvlj bvljVar4;
        ekgb ekgbVar;
        bvmq bvmqVar4;
        ?? r4;
        bvpr bvprVar2;
        Object obj;
        Object objC2;
        Iterable iterable;
        List list;
        ekqh it;
        Object next;
        egbe egbeVar2 = egbeVar;
        if (fcxyVar instanceof bvog) {
            bvogVar = (bvog) fcxyVar;
            int i = bvogVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvogVar.h = i - Integer.MIN_VALUE;
            } else {
                bvogVar = new bvog(this, fcxyVar);
            }
        }
        Object objC3 = bvogVar.f;
        fcyl fcylVar = fcyl.a;
        switch (bvogVar.h) {
            case 0:
                fctl.b(objC3);
                if (fdbq.f(egbeVar2.b().k, "pseudonymous")) {
                    bvlj bvljVar5 = bvlj.a;
                    bvljVar5.getClass();
                    bvmq bvmqVar5 = new bvmq("", null);
                    int i2 = ekgb.d;
                    ekgb ekgbVar2 = ekoe.a;
                    ekgbVar2.getClass();
                    return new bvpq(bvljVar5, bvmqVar5, ekgbVar2, bvpr.a);
                }
                str = egbeVar2.b().d;
                str.getClass();
                bvogVar.a = egbeVar2;
                bvogVar.b = str;
                bvogVar.h = 1;
                objH = h(egbeVar2, bvogVar);
                if (objH != fcylVar) {
                    bvmqVar = new bvmq(str, (Bitmap) objH);
                    str2 = egbeVar2.b().g;
                    str2.getClass();
                    eiju eijuVarD = ((bvll) this.c.b()).d();
                    bvogVar.a = bvmqVar;
                    bvogVar.b = str2;
                    bvogVar.h = 2;
                    objC3 = fdxs.c(eijuVarD, bvogVar);
                    if (objC3 != fcylVar) {
                        str3 = str2;
                        bvljVar = (bvlj) objC3;
                        if (bvljVar.c || (bvljVar.b & 2) == 0 || !fdbq.f(bvljVar.d, str3)) {
                            bvlj bvljVar6 = bvlj.a;
                            bvljVar6.getClass();
                            int i3 = ekgb.d;
                            ekgb ekgbVar3 = ekoe.a;
                            ekgbVar3.getClass();
                            return new bvpq(bvljVar6, bvmqVar, ekgbVar3, bvpr.a);
                        }
                        try {
                        } catch (Throwable th) {
                            th = th;
                            str4 = str3;
                            bvmqVar2 = bvmqVar;
                            bvljVar2 = bvljVar;
                            ekrw ekrwVarJ = this.i.j();
                            ekrwVarJ.X(eksq.a, "BugleGDitto");
                            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "bindAndFetchSettings", 319, "GaiaDevicePairingManagerImpl.kt")).q("Unable to bind to Tachyon");
                            bvljVar3 = bvljVar2;
                            str3 = str4;
                            bvmqVar3 = bvmqVar2;
                            bvmv bvmvVar = this.f;
                            bvogVar.a = bvmqVar3;
                            bvogVar.b = str3;
                            bvogVar.c = bvljVar3;
                            bvogVar.h = 4;
                            objC3 = bvmvVar.e(bvogVar);
                            if (objC3 != fcylVar) {
                            }
                            return fcylVar;
                        }
                        if (this.n.getAndSet(true)) {
                            ekrw ekrwVarH = this.i.h();
                            ekrwVarH.X(eksq.a, "BugleGDitto");
                            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "bindAndFetchSettings", 314, "GaiaDevicePairingManagerImpl.kt")).q("Skipping binding to Tachyon as it has been executed before");
                            bvljVar3 = bvljVar;
                            bvmqVar3 = bvmqVar;
                            bvmv bvmvVar2 = this.f;
                            bvogVar.a = bvmqVar3;
                            bvogVar.b = str3;
                            bvogVar.c = bvljVar3;
                            bvogVar.h = 4;
                            objC3 = bvmvVar2.e(bvogVar);
                            if (objC3 != fcylVar) {
                                bvpr bvprVar3 = (bvpr) objC3;
                                eiju eijuVarI = ((bvkr) this.d.b()).i(str3);
                                eijuVarI.getClass();
                                bvogVar.a = bvmqVar3;
                                bvogVar.b = bvljVar3;
                                bvogVar.c = bvprVar3;
                                bvogVar.h = 5;
                                objC = fdxs.c(eijuVarI, bvogVar);
                                if (objC != fcylVar) {
                                    bvprVar = bvprVar3;
                                    objC3 = objC;
                                    bvljVar4 = bvljVar3;
                                    ekgbVar = (ekgb) objC3;
                                    if (!ekgbVar.isEmpty()) {
                                        bvljVar4.getClass();
                                        return new bvpq(bvljVar4, bvmqVar3, fcvo.a, bvprVar);
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    try {
                                        eiju eijuVarA = ((ceel) this.k.b()).a();
                                        bvogVar.a = bvmqVar3;
                                        bvogVar.b = bvljVar4;
                                        bvogVar.c = bvprVar;
                                        bvogVar.d = ekgbVar;
                                        bvogVar.e = arrayList;
                                        bvogVar.h = 6;
                                        objC2 = fdxs.c(eijuVarA, bvogVar);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bvmqVar4 = bvmqVar3;
                                        r4 = arrayList;
                                        bvprVar2 = bvprVar;
                                        obj = ekgbVar;
                                        ekrw ekrwVarJ2 = this.i.j();
                                        ekrwVarJ2.X(eksq.a, "BugleGDitto");
                                        ((ekrd) ((ekrd) ekrwVarJ2).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "bindAndFetchSettings", 334, "GaiaDevicePairingManagerImpl.kt")).q("Not able to retrieve device name and geo location info");
                                        iterable = fcvo.a;
                                        list = r4;
                                        it = ((ekgb) obj).iterator();
                                        it.getClass();
                                        while (it.hasNext()) {
                                        }
                                        bvljVar4.getClass();
                                        return new bvpq(bvljVar4, bvmqVar4, list, bvprVar2);
                                    }
                                    if (objC2 != fcylVar) {
                                        bvmqVar4 = bvmqVar3;
                                        r4 = arrayList;
                                        bvprVar2 = bvprVar;
                                        obj = ekgbVar;
                                        objC3 = objC2;
                                        iterable = (List) objC3;
                                        list = r4;
                                        it = ((ekgb) obj).iterator();
                                        it.getClass();
                                        while (it.hasNext()) {
                                            bowp bowpVar = (bowp) it.next();
                                            bowpVar.getClass();
                                            iterable.getClass();
                                            evqs evqsVarX = evqs.x(bowpVar.u());
                                            String strE = evqsVarX.E();
                                            fcsu fcsuVar = this.d;
                                            long jM = bowpVar.m();
                                            bvks bvksVarG = ((bvkr) fcsuVar.b()).g(bowpVar.q(), bowpVar.r(), Optional.of(evqsVarX));
                                            String strQ = bowpVar.q();
                                            strQ.getClass();
                                            String strS = bowpVar.s();
                                            strS.getClass();
                                            String strT = bowpVar.t();
                                            strT.getClass();
                                            bvdm bvdmVarO = bowpVar.o();
                                            bvdmVarO.getClass();
                                            int iK = bowpVar.k();
                                            bvdu bvduVarP = bowpVar.p();
                                            bvduVarP.getClass();
                                            Instant instantOfEpochMilli = Instant.ofEpochMilli(bowpVar.n());
                                            instantOfEpochMilli.getClass();
                                            bvmr bvmrVar = new bvmr(jM, bvksVarG, strE, strQ, strS, strT, bvdmVarO, iK, bvduVarP, instantOfEpochMilli);
                                            Iterator it2 = iterable.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    next = it2.next();
                                                    ezpl ezplVar = ((ezlt) next).b;
                                                    if (ezplVar == null) {
                                                        ezplVar = ezpl.a;
                                                    }
                                                    if (fdbq.f(ezplVar.b, strE)) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            ezlt ezltVar = (ezlt) next;
                                            if (ezltVar != null) {
                                                String str5 = ezltVar.c;
                                                str5.getClass();
                                                bvmrVar.g = str5;
                                                String str6 = ezltVar.d;
                                                str6.getClass();
                                                bvmrVar.h = str6;
                                                String str7 = ezltVar.e;
                                                str7.getClass();
                                                bvmrVar.i = str7;
                                                String str8 = ezltVar.f;
                                                str8.getClass();
                                                bvmrVar.j = str8;
                                                String str9 = ezltVar.g;
                                                str9.getClass();
                                                bvmrVar.k = str9;
                                            }
                                            list.add(bvmrVar);
                                        }
                                        bvljVar4.getClass();
                                        return new bvpq(bvljVar4, bvmqVar4, list, bvprVar2);
                                    }
                                }
                            }
                        } else {
                            eiju eijuVarA2 = this.f.a();
                            bvogVar.a = bvmqVar;
                            bvogVar.b = str3;
                            bvogVar.c = bvljVar;
                            bvogVar.h = 3;
                            Object objC4 = fdxs.c(eijuVarA2, bvogVar);
                            if (objC4 != fcylVar) {
                                str4 = str3;
                                bvmqVar2 = bvmqVar;
                                bvljVar2 = bvljVar;
                                objC3 = objC4;
                                bvljVar3 = bvljVar2;
                                str3 = str4;
                                bvmqVar3 = bvmqVar2;
                                bvmv bvmvVar22 = this.f;
                                bvogVar.a = bvmqVar3;
                                bvogVar.b = str3;
                                bvogVar.c = bvljVar3;
                                bvogVar.h = 4;
                                objC3 = bvmvVar22.e(bvogVar);
                                if (objC3 != fcylVar) {
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                String str10 = (String) bvogVar.b;
                egbe egbeVar3 = (egbe) bvogVar.a;
                fctl.b(objC3);
                str = str10;
                egbeVar2 = egbeVar3;
                objH = objC3;
                bvmqVar = new bvmq(str, (Bitmap) objH);
                str2 = egbeVar2.b().g;
                str2.getClass();
                eiju eijuVarD2 = ((bvll) this.c.b()).d();
                bvogVar.a = bvmqVar;
                bvogVar.b = str2;
                bvogVar.h = 2;
                objC3 = fdxs.c(eijuVarD2, bvogVar);
                if (objC3 != fcylVar) {
                }
                return fcylVar;
            case 2:
                str2 = (String) bvogVar.b;
                bvmq bvmqVar6 = (bvmq) bvogVar.a;
                fctl.b(objC3);
                bvmqVar = bvmqVar6;
                str3 = str2;
                bvljVar = (bvlj) objC3;
                if (bvljVar.c) {
                    break;
                }
                bvlj bvljVar62 = bvlj.a;
                bvljVar62.getClass();
                int i32 = ekgb.d;
                ekgb ekgbVar32 = ekoe.a;
                ekgbVar32.getClass();
                return new bvpq(bvljVar62, bvmqVar, ekgbVar32, bvpr.a);
            case 3:
                bvljVar2 = (bvlj) bvogVar.c;
                str4 = (String) bvogVar.b;
                bvmqVar2 = (bvmq) bvogVar.a;
                try {
                    fctl.b(objC3);
                } catch (Throwable th3) {
                    th = th3;
                    ekrw ekrwVarJ3 = this.i.j();
                    ekrwVarJ3.X(eksq.a, "BugleGDitto");
                    ((ekrd) ((ekrd) ekrwVarJ3).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "bindAndFetchSettings", 319, "GaiaDevicePairingManagerImpl.kt")).q("Unable to bind to Tachyon");
                    bvljVar3 = bvljVar2;
                    str3 = str4;
                    bvmqVar3 = bvmqVar2;
                    bvmv bvmvVar222 = this.f;
                    bvogVar.a = bvmqVar3;
                    bvogVar.b = str3;
                    bvogVar.c = bvljVar3;
                    bvogVar.h = 4;
                    objC3 = bvmvVar222.e(bvogVar);
                    if (objC3 != fcylVar) {
                    }
                    return fcylVar;
                }
                bvljVar3 = bvljVar2;
                str3 = str4;
                bvmqVar3 = bvmqVar2;
                bvmv bvmvVar2222 = this.f;
                bvogVar.a = bvmqVar3;
                bvogVar.b = str3;
                bvogVar.c = bvljVar3;
                bvogVar.h = 4;
                objC3 = bvmvVar2222.e(bvogVar);
                if (objC3 != fcylVar) {
                }
                return fcylVar;
            case 4:
                bvljVar3 = (bvlj) bvogVar.c;
                str3 = (String) bvogVar.b;
                bvmqVar3 = (bvmq) bvogVar.a;
                fctl.b(objC3);
                bvpr bvprVar32 = (bvpr) objC3;
                eiju eijuVarI2 = ((bvkr) this.d.b()).i(str3);
                eijuVarI2.getClass();
                bvogVar.a = bvmqVar3;
                bvogVar.b = bvljVar3;
                bvogVar.c = bvprVar32;
                bvogVar.h = 5;
                objC = fdxs.c(eijuVarI2, bvogVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 5:
                bvpr bvprVar4 = (bvpr) bvogVar.c;
                bvlj bvljVar7 = (bvlj) bvogVar.b;
                bvmqVar3 = (bvmq) bvogVar.a;
                fctl.b(objC3);
                bvljVar4 = bvljVar7;
                bvprVar = bvprVar4;
                ekgbVar = (ekgb) objC3;
                if (!ekgbVar.isEmpty()) {
                }
                break;
            case 6:
                r4 = bvogVar.e;
                obj = bvogVar.d;
                bvprVar2 = (bvpr) bvogVar.c;
                bvljVar4 = (bvlj) bvogVar.b;
                bvmqVar4 = (bvmq) bvogVar.a;
                try {
                    fctl.b(objC3);
                    r4 = r4;
                    iterable = (List) objC3;
                    list = r4;
                } catch (Throwable th4) {
                    th = th4;
                    ekrw ekrwVarJ22 = this.i.j();
                    ekrwVarJ22.X(eksq.a, "BugleGDitto");
                    ((ekrd) ((ekrd) ekrwVarJ22).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "bindAndFetchSettings", 334, "GaiaDevicePairingManagerImpl.kt")).q("Not able to retrieve device name and geo location info");
                    iterable = fcvo.a;
                    list = r4;
                    it = ((ekgb) obj).iterator();
                    it.getClass();
                    while (it.hasNext()) {
                    }
                    bvljVar4.getClass();
                    return new bvpq(bvljVar4, bvmqVar4, list, bvprVar2);
                }
                it = ((ekgb) obj).iterator();
                it.getClass();
                while (it.hasNext()) {
                }
                bvljVar4.getClass();
                return new bvpq(bvljVar4, bvmqVar4, list, bvprVar2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(egbe egbeVar, fcxy fcxyVar) throws Throwable {
        bvoj bvojVar;
        if (fcxyVar instanceof bvoj) {
            bvojVar = (bvoj) fcxyVar;
            int i = bvojVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvojVar.c = i - Integer.MIN_VALUE;
            } else {
                bvojVar = new bvoj(this, fcxyVar);
            }
        }
        Object objC = bvojVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvojVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ListenableFuture listenableFutureG = ((dyyv) this.l.b()).g(egbeVar.b().g, 32);
                listenableFutureG.getClass();
                bvojVar.c = 1;
                objC = fdxs.c(listenableFutureG, bvojVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            return (Bitmap) objC;
        } catch (Exception e) {
            ekrw ekrwVarJ = this.i.j();
            ekrwVarJ.X(eksq.a, "BugleGDitto");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "getAccountAvatar", 396, "GaiaDevicePairingManagerImpl.kt")).q("No able to get the avatar bitmap");
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (r9.i(r0) != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, fcxy fcxyVar) throws Throwable {
        bvon bvonVar;
        if (fcxyVar instanceof bvon) {
            bvonVar = (bvon) fcxyVar;
            int i = bvonVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvonVar.c = i - Integer.MIN_VALUE;
            } else {
                bvonVar = new bvon(this, fcxyVar);
            }
        }
        Object obj = bvonVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvonVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.f.b(str);
            bvonVar.d = str;
            bvonVar.c = 1;
            if (fdxs.c(eijuVarB, bvonVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            str = bvonVar.d;
            fctl.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
            bvmv bvmvVar = this.f;
            bvonVar.c = 3;
        }
        ekrw ekrwVarH = this.i.h();
        ekrwVarH.X(eksq.a, "BugleGDitto");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "optOutGaiaPairing", 276, "GaiaDevicePairingManagerImpl.kt")).q("Disabled Gaia device pairing");
        bvmv bvmvVar2 = this.f;
        bvonVar.d = null;
        bvonVar.c = 2;
        if (bvmvVar2.h(str, bvonVar) != fcylVar) {
            bvmv bvmvVar3 = this.f;
            bvonVar.c = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(String str, bvpp bvppVar) {
        ekrw ekrwVarJ = this.i.j();
        ekrwVarJ.X(eksq.a, "BugleGDitto");
        ((ekrd) ((ekrd) ekrwVarJ).g(bvppVar).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "logGaiaPairingDisableFailure", 405, "GaiaDevicePairingManagerImpl.kt")).q("Failed to disable Gaia device pairing due to GaiaPairingOptOutException");
        fcsu fcsuVar = this.g;
        ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 2);
        ains ainsVar = (ains) fcsuVar.b();
        int i = bvppVar.b;
        if (i == 0) {
            throw null;
        }
        ainsVar.e(str, i - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(String str, Throwable th) {
        ekrw ekrwVarJ = this.i.j();
        ekrwVarJ.X(eksq.a, "BugleGDitto");
        ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerImpl", "logGaiaPairingDisableFailure", 419, "GaiaDevicePairingManagerImpl.kt")).q("Failed to disable Gaia device pairing due to unknown error");
        fcsu fcsuVar = this.g;
        ((ains) fcsuVar.b()).e("Bugle.Gaia.Pairing.Disabled.Count", 2);
        ((ains) fcsuVar.b()).e(str, 0);
    }
}
