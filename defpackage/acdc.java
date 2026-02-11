package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acdc implements accz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/gaia/signoutaccount/SignOutAccountDataServiceImpl");
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/gaia/signoutaccount/SignOutAccountDataServiceImpl");
    private final egbf c;
    private final Optional d;
    private final Optional e;
    private final aofc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acdc(egbf egbfVar, Optional optional, Optional optional2, aofc aofcVar) {
        egbfVar.getClass();
        optional.getClass();
        aofcVar.getClass();
        this.c = egbfVar;
        this.d = optional;
        this.e = optional2;
        this.f = aofcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.accz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        acda acdaVar;
        int i;
        if (fcxyVar instanceof acda) {
            acdaVar = (acda) fcxyVar;
            int i2 = acdaVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                acdaVar.d = i2 - Integer.MIN_VALUE;
            } else {
                acdaVar = new acda(this, fcxyVar);
            }
        }
        Object objC = acdaVar.b;
        Object obj = fcyl.a;
        int i3 = acdaVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleAccountSignOut");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/gaia/signoutaccount/SignOutAccountDataServiceImpl", "prepareAccountSignOut", 36, "SignOutAccountDataServiceImpl.kt")).q("Preparing to sign out...");
            ListenableFuture listenableFutureE = this.c.e();
            acdaVar.d = 1;
            objC = fdxs.c(listenableFutureE, acdaVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = acdaVar.a;
            fctl.b(objC);
            accq accqVar = (accq) objC;
            acco accoVar = (acco) accp.a.createBuilder();
            boolean z = i > 2;
            accoVar.copyOnWrite();
            ((accp) accoVar.instance).c = z;
            accoVar.copyOnWrite();
            ((accp) accoVar.instance).b = accqVar.a();
            evsn evsnVarBuild = accoVar.build();
            evsnVarBuild.getClass();
            return evsnVarBuild;
        }
        fctl.b(objC);
        int size = ((Set) objC).size();
        acdaVar.a = size;
        acdaVar.d = 2;
        Object objB = b(acdaVar);
        if (objB != obj) {
            i = size;
            objC = objB;
            accq accqVar2 = (accq) objC;
            acco accoVar2 = (acco) accp.a.createBuilder();
            if (i > 2) {
            }
            accoVar2.copyOnWrite();
            ((accp) accoVar2.instance).c = z;
            accoVar2.copyOnWrite();
            ((accp) accoVar2.instance).b = accqVar2.a();
            evsn evsnVarBuild2 = accoVar2.build();
            evsnVarBuild2.getClass();
            return evsnVarBuild2;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a7, code lost:
    
        if (r12 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0143, code lost:
    
        if (r2.c(r0) == r1) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        acdb acdbVar;
        ekgb ekgbVar;
        antv antvVar;
        chmd chmdVar;
        chmd chmdVar2;
        Iterator it;
        chmd chmdVar3;
        chmd chmdVar4;
        if (fcxyVar instanceof acdb) {
            acdbVar = (acdb) fcxyVar;
            int i = acdbVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                acdbVar.f = i - Integer.MIN_VALUE;
            } else {
                acdbVar = new acdb(this, fcxyVar);
            }
        }
        Object objC = acdbVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = acdbVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.f.a().b();
            eijuVarB.getClass();
            acdbVar.f = 1;
            objC = fdxs.c(eijuVarB, acdbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 == 2) {
                ekgbVar = (ekgb) acdbVar.a;
                fctl.b(objC);
                antvVar = (antv) objC;
                if (antvVar == null) {
                    ekrw ekrwVarJ = b.j();
                    ekrwVarJ.X(eksq.a, "BugleProfiles");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/gaia/signoutaccount/SignOutAccountDataServiceImpl", "prepareAccountSignOutInternal", 57, "SignOutAccountDataServiceImpl.kt")).q("Failed to invalidate tokens");
                }
                chmdVar = (chmd) fdct.b(this.d);
                if (chmdVar != null) {
                    ekgbVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    Iterator<E> it2 = ekgbVar.iterator();
                    while (it2.hasNext()) {
                        alqm alqmVar = (alqm) fdct.b(((aoer) it2.next()).o());
                        String strO = alqmVar != null ? alqmVar.o() : null;
                        if (strO != null) {
                            arrayList.add(strO);
                        }
                    }
                    chmdVar2 = chmdVar;
                    it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    return fcylVar;
                }
                return accq.PAS_READY_TO_SIGN_OUT;
            }
            if (i2 == 3) {
                Object obj = acdbVar.c;
                Object obj2 = acdbVar.b;
                chmdVar2 = (chmd) acdbVar.a;
                fctl.b(objC);
                chmdVar = obj2;
                it = obj;
                while (true) {
                    if (it.hasNext()) {
                        acdbVar.a = chmdVar2;
                        acdbVar.b = chmdVar;
                        acdbVar.c = null;
                        acdbVar.f = 4;
                        if (chmdVar.d(acdbVar) != fcylVar) {
                            chmdVar3 = chmdVar;
                            chmdVar4 = chmdVar2;
                        }
                    } else {
                        String str = (String) it.next();
                        acdbVar.a = chmdVar2;
                        acdbVar.b = chmdVar;
                        acdbVar.c = it;
                        acdbVar.f = 3;
                        if (chmdVar.e(str, acdbVar) == fcylVar) {
                            break;
                        }
                    }
                }
                return fcylVar;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return accq.PAS_READY_TO_SIGN_OUT;
            }
            Object obj3 = acdbVar.b;
            chmdVar4 = (chmd) acdbVar.a;
            fctl.b(objC);
            chmdVar3 = obj3;
            acdbVar.a = chmdVar4;
            acdbVar.b = null;
            acdbVar.f = 5;
        }
        ekgbVar = (ekgb) objC;
        if (!ekgbVar.isEmpty()) {
            ajmu ajmuVar = (ajmu) fdct.b(this.e);
            if (ajmuVar != null) {
                ekgbVar.getClass();
                Object objN = fcva.N(ekgbVar);
                objN.getClass();
                acdbVar.a = ekgbVar;
                acdbVar.f = 2;
                objC = ajmuVar.c((aoer) objN, true, acdbVar);
            } else {
                antvVar = null;
                if (antvVar == null) {
                }
                chmdVar = (chmd) fdct.b(this.d);
                if (chmdVar != null) {
                }
            }
        }
        return accq.PAS_READY_TO_SIGN_OUT;
    }
}
