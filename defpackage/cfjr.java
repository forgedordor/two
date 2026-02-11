package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfjr implements cfmz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/ditto/ConversationGroupNameSearchDelegate");
    private final fdjx b;
    private final cexq c;
    private final ajoy d;
    private final ajln e;
    private final anty f;
    private final fcsu g;
    private final fcsu h;
    private final alrj i;
    private final cfol j;
    private final aqoz k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfjr(fdjx fdjxVar, cexq cexqVar, ajoy ajoyVar, ajln ajlnVar, anty antyVar, fcsu fcsuVar, fcsu fcsuVar2, alrj alrjVar, cfol cfolVar, aqoz aqozVar) {
        fdjxVar.getClass();
        cexqVar.getClass();
        ajoyVar.getClass();
        ajlnVar.getClass();
        antyVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        alrjVar.getClass();
        cfolVar.getClass();
        aqozVar.getClass();
        this.b = fdjxVar;
        this.c = cexqVar;
        this.d = ajoyVar;
        this.e = ajlnVar;
        this.f = antyVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
        this.i = alrjVar;
        this.j = cfolVar;
        this.k = aqozVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju a(cfmy cfmyVar) {
        return cfmx.a(this, cfmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ eiju b(cfmy cfmyVar, evuh evuhVar) {
        eozg eozgVar = (eozg) evuhVar;
        eozgVar.getClass();
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleDitto");
        ekrd ekrdVar = (ekrd) ekrwVarE;
        ekrdVar.X(cqnc.S, "ConversationGroupNameSearchDelegate");
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/ConversationGroupNameSearchDelegate", "handleRequestInternal", 71, "ConversationGroupNameSearchDelegate.kt")).q("Handle Group Conversation Search Request.");
        return auvw.c(this.b, fcyi.a, fdjz.a, new cfjq(this, eozgVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ evuh c(evqs evqsVar) {
        eozg eozgVar = (eozg) evsn.parseFrom(eozg.a, evqsVar);
        eozgVar.getClass();
        return eozgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r10v5. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [cfjr] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0115 -> B:36:0x0116). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bcuw bcuwVar, fcxy fcxyVar) throws Throwable {
        cfjl cfjlVar;
        ?? arrayList;
        ekgb ekgbVar;
        eozh eozhVar;
        badt badtVar;
        Iterator it;
        eozh eozhVar2;
        eozh eozhVar3;
        if (fcxyVar instanceof cfjl) {
            cfjlVar = (cfjl) fcxyVar;
            int i = cfjlVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjlVar.g = i - Integer.MIN_VALUE;
            } else {
                cfjlVar = new cfjl(this, fcxyVar);
            }
        }
        Object objC = cfjlVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = cfjlVar.g;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarD = this.c.d();
            cfjlVar.a = bcuwVar;
            cfjlVar.g = 1;
            objC = fdxs.c(eijuVarD, cfjlVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            bcuwVar = (bcuw) cfjlVar.a;
            fctl.b(objC);
        } else {
            if (i2 == 2) {
                eozhVar2 = (eozh) cfjlVar.a;
                fctl.b(objC);
                eozhVar2.a((List) objC);
                evsn evsnVarBuild = eozhVar2.build();
                evsnVarBuild.getClass();
                return evsnVarBuild;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r10 = cfjlVar.d;
            eozh eozhVar4 = cfjlVar.j;
            ?? r4 = cfjlVar.c;
            arrayList = cfjlVar.b;
            badtVar = cfjlVar.i;
            eozhVar = cfjlVar.h;
            ekgbVar = (ekgb) cfjlVar.a;
            fctl.b(objC);
            eozh eozhVar5 = eozhVar4;
            Iterator it2 = r4;
            Collection collection = r10;
            collection.add((eowm) objC);
            eozhVar3 = eozhVar5;
            it = it2;
            Collection collection2 = arrayList;
            if (it.hasNext()) {
                badtVar.L((bbtk) it.next());
                badtVar.getClass();
                ekgbVar.getClass();
                cfjlVar.a = ekgbVar;
                cfjlVar.h = eozhVar;
                cfjlVar.i = badtVar;
                cfjlVar.b = collection2;
                cfjlVar.c = it;
                cfjlVar.j = eozhVar3;
                cfjlVar.d = collection2;
                cfjlVar.g = 3;
                objC = h(badtVar, ekgbVar, cfjlVar);
                if (objC != fcylVar) {
                    arrayList = collection2;
                    eozhVar5 = eozhVar3;
                    it2 = it;
                    collection = collection2;
                    collection.add((eowm) objC);
                    eozhVar3 = eozhVar5;
                    it = it2;
                    Collection collection22 = arrayList;
                    if (it.hasNext()) {
                        eozhVar3.a(collection22);
                        eozhVar2 = eozhVar;
                        evsn evsnVarBuild2 = eozhVar2.build();
                        evsnVarBuild2.getClass();
                        return evsnVarBuild2;
                    }
                }
                return fcylVar;
            }
        }
        ekgb ekgbVar2 = (ekgb) objC;
        eozh eozhVar6 = (eozh) eozi.a.createBuilder();
        eozhVar6.getClass();
        if (this.k.a()) {
            ekgb<bbtk> ekgbVarZ = bcuwVar.z();
            ekgbVarZ.getClass();
            ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVarZ, 10));
            for (bbtk bbtkVar : ekgbVarZ) {
                badt badtVar2 = (badt) this.g.b();
                badtVar2.L(bbtkVar);
                badtVar2.getClass();
                arrayList2.add(badtVar2);
            }
            cfol cfolVar = this.j;
            ekgbVar2.getClass();
            cfjlVar.a = eozhVar6;
            cfjlVar.g = 2;
            objC = cfolVar.a(arrayList2, ekgbVar2, cfjlVar);
            if (objC != fcylVar) {
                eozhVar2 = eozhVar6;
                eozhVar2.a((List) objC);
                evsn evsnVarBuild22 = eozhVar2.build();
                evsnVarBuild22.getClass();
                return evsnVarBuild22;
            }
            return fcylVar;
        }
        badt badtVar3 = (badt) this.g.b();
        ekgb ekgbVarZ2 = bcuwVar.z();
        ekgbVarZ2.getClass();
        arrayList = new ArrayList(fcva.p(ekgbVarZ2, 10));
        ekgbVar = ekgbVar2;
        eozhVar = eozhVar6;
        badtVar = badtVar3;
        it = ekgbVarZ2.iterator();
        eozhVar3 = eozhVar6;
        Collection collection222 = arrayList;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(eozg eozgVar, fcxy fcxyVar) {
        cfjm cfjmVar;
        if (fcxyVar instanceof cfjm) {
            cfjmVar = (cfjm) fcxyVar;
            int i = cfjmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjmVar.c = i - Integer.MIN_VALUE;
            } else {
                cfjmVar = new cfjm(this, fcxyVar);
            }
        }
        Object objG = cfjmVar.a;
        Object obj = fcyl.a;
        int i2 = cfjmVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            cfjmVar.c = 1;
            objG = g(eozgVar, cfjmVar);
            if (objG != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return objG;
        }
        fctl.b(objG);
        ekgb ekgbVar = (ekgb) objG;
        if (ekgbVar.isEmpty()) {
            eozh eozhVar = (eozh) eozi.a.createBuilder();
            eozhVar.getClass();
            evsn evsnVarBuild = eozhVar.build();
            evsnVarBuild.getClass();
            return (eozi) evsnVarBuild;
        }
        bcvf bcvfVarN = bcvg.n();
        bcvfVarN.b(ekgbVar);
        ((bbmq) bcvfVarN).b = true;
        bcuw bcuwVarL = bcvfVarN.a().l();
        cfjmVar.c = 2;
        Object objD = d(bcuwVarL, cfjmVar);
        return objD == obj ? obj : objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, fcxy fcxyVar) throws Throwable {
        cfjn cfjnVar;
        if (fcxyVar instanceof cfjn) {
            cfjnVar = (cfjn) fcxyVar;
            int i = cfjnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjnVar.c = i - Integer.MIN_VALUE;
            } else {
                cfjnVar = new cfjn(this, fcxyVar);
            }
        }
        Object objC = cfjnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfjnVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (str.length() == 0) {
                int i3 = ekgb.d;
                ekgb ekgbVar = ekoe.a;
                ekgbVar.getClass();
                return ekgbVar;
            }
            eiju eijuVarB = this.d.b().b(str);
            eijuVarB.getClass();
            cfjnVar.c = 1;
            objC = fdxs.c(eijuVarB, cfjnVar);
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
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ajpq) it.next()).b());
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(this.f.h((alqm) it2.next()));
        }
        return ekfv.a(arrayList2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x011a, code lost:
    
        if (r2 != r4) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(eozg eozgVar, fcxy fcxyVar) throws Throwable {
        cfjo cfjoVar;
        String str;
        Object objF;
        int iIntValue;
        eozg eozgVar2 = eozgVar;
        if (fcxyVar instanceof cfjo) {
            cfjoVar = (cfjo) fcxyVar;
            int i = cfjoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjoVar.c = i - Integer.MIN_VALUE;
            } else {
                cfjoVar = new cfjo(this, fcxyVar);
            }
        }
        Object objC = cfjoVar.a;
        Object obj = fcyl.a;
        int i2 = cfjoVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            String str2 = eozgVar2.c;
            str2.getClass();
            if (str2.length() <= 0) {
                evtg evtgVar = eozgVar2.d;
                evtgVar.getClass();
                if (evtgVar.isEmpty()) {
                    int i3 = ekgb.d;
                    ekgb ekgbVar = ekoe.a;
                    ekgbVar.getClass();
                    return ekgbVar;
                }
            }
            str = eozgVar2.c;
            str.getClass();
            cfjoVar.d = eozgVar2;
            cfjoVar.e = str;
            cfjoVar.c = 1;
            objF = f(str, cfjoVar);
            if (objF != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            Iterable iterable = (Iterable) objC;
            ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(barn.b(((ConversationId) it.next()).b()));
            }
            return ekfv.a(arrayList);
        }
        String str3 = cfjoVar.e;
        eozg eozgVar3 = cfjoVar.d;
        fctl.b(objC);
        str = str3;
        eozgVar2 = eozgVar3;
        objF = objC;
        ekgb ekgbVar2 = (ekgb) objF;
        evtg evtgVar2 = eozgVar2.d;
        evtgVar2.getClass();
        ArrayList arrayList2 = new ArrayList(fcva.p(evtgVar2, 10));
        Iterator<E> it2 = evtgVar2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(this.i.n(((eowf) it2.next()).c));
        }
        ArrayList arrayList3 = new ArrayList(fcva.p(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(this.f.h((alqm) it3.next()));
        }
        ekgb ekgbVarA = ekfv.a(arrayList3);
        int i4 = eozgVar2.b;
        cczi ccziVar = bvfd.g;
        if (i4 <= ((Number) ccziVar.e()).intValue()) {
            iIntValue = eozgVar2.b;
        } else {
            Object objE = ccziVar.e();
            objE.getClass();
            iIntValue = ((Number) objE).intValue();
        }
        eiju eijuVarH = this.e.h(new akzk(ekgbVarA, ekgbVar2, Optional.of(str), 2, true, new Integer(iIntValue), false, false, 192));
        eijuVarH.getClass();
        cfjoVar.d = null;
        cfjoVar.e = null;
        cfjoVar.c = 2;
        objC = fdxs.c(eijuVarH, cfjoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(bajf bajfVar, ekgb ekgbVar, fcxy fcxyVar) throws Throwable {
        cfjp cfjpVar;
        if (fcxyVar instanceof cfjp) {
            cfjpVar = (cfjp) fcxyVar;
            int i = cfjpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjpVar.c = i - Integer.MIN_VALUE;
            } else {
                cfjpVar = new cfjp(this, fcxyVar);
            }
        }
        Object objC = cfjpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfjpVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarF = ((cehg) this.h.b()).f(bajfVar, ekgbVar);
            eijuVarF.getClass();
            cfjpVar.c = 1;
            objC = fdxs.c(eijuVarF, cfjpVar);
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
}
