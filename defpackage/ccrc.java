package defpackage;

import j$.time.Instant;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccrc implements ccqy {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/kds/KeyDeliveryServiceClientImpl");
    private final cezt b;
    private final ccqw c;
    private final ccrg d;
    private final ccqs e;
    private final cbun f;
    private final ccpm g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccrc(cezt ceztVar, ccqw ccqwVar, ccrg ccrgVar, ccqs ccqsVar, cbun cbunVar, ccpm ccpmVar) {
        ccqwVar.getClass();
        ccrgVar.getClass();
        ccqsVar.getClass();
        cbunVar.getClass();
        ccpmVar.getClass();
        this.b = ceztVar;
        this.c = ccqwVar;
        this.d = ccrgVar;
        this.e = ccqsVar;
        this.f = cbunVar;
        this.g = ccpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ccqy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cccv cccvVar, cfre cfreVar, List list, fcxy fcxyVar) throws Throwable {
        ccqz ccqzVar;
        if (fcxyVar instanceof ccqz) {
            ccqzVar = (ccqz) fcxyVar;
            int i = ccqzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccqzVar.c = i - Integer.MIN_VALUE;
            } else {
                ccqzVar = new ccqz(this, fcxyVar);
            }
        }
        Object objA = ccqzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccqzVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ccqt ccqtVarA = this.e.a(cccvVar, cfreVar, list);
            cezt ceztVar = this.b;
            ccqzVar.d = cfreVar;
            ccqzVar.c = 1;
            objA = cezq.a(ceztVar, ccqtVarA, ccqzVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cfreVar = ccqzVar.d;
            fctl.b(objA);
        }
        ccpr ccprVar = (ccpr) ccps.a.createBuilder();
        ccprVar.getClass();
        String str = cfreVar.b;
        str.getClass();
        ccpt.b(str, ccprVar);
        cbun.a(this.f, this.g.a(ccpt.a(ccprVar)), false, 6);
        evtg<fadc> evtgVar = ((facw) objA).c;
        evtgVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(evtgVar, 10)), 16));
        for (fadc fadcVar : evtgVar) {
            ezol ezolVar = fadcVar.b;
            if (ezolVar == null) {
                ezolVar = ezol.a;
            }
            ezolVar.getClass();
            evtg evtgVar2 = fadcVar.c;
            evtgVar2.getClass();
            ArrayList arrayList = new ArrayList(fcva.p(evtgVar2, 10));
            Iterator<E> it = evtgVar2.iterator();
            while (it.hasNext()) {
                evqs evqsVar = ((faeb) it.next()).b;
                evqsVar.getClass();
                arrayList.add(new ccfw(evqsVar));
            }
            linkedHashMap.put(ezolVar, arrayList);
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.ccqy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, cccv cccvVar, cfre cfreVar, evqs evqsVar, Instant instant, ccqv ccqvVar, fcxy fcxyVar) throws Throwable {
        ccra ccraVar;
        if (fcxyVar instanceof ccra) {
            ccraVar = (ccra) fcxyVar;
            int i = ccraVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccraVar.c = i - Integer.MIN_VALUE;
            } else {
                ccraVar = new ccra(this, fcxyVar);
            }
        }
        Object objA = ccraVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccraVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ccqx ccqxVarA = this.c.a(str, cccvVar, cfreVar, evqsVar, instant, ccqvVar);
            cezt ceztVar = this.b;
            ccraVar.c = 1;
            objA = cezq.a(ceztVar, ccqxVarA, ccraVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        fada fadaVar = (fada) objA;
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/kds/KeyDeliveryServiceClientImpl", "getCertificateChain", 53, "KeyDeliveryServiceClientImpl.kt")).q("certificate chain returned");
        byte[] bArrI = fadaVar.c.I();
        bArrI.getClass();
        cbue cbueVarA = cbwo.a(bArrI);
        cccp cccpVar = (cccp) cccq.a.createBuilder();
        cccpVar.getClass();
        ccco cccoVar = ccco.a;
        cccn cccnVar = (cccn) cccoVar.createBuilder();
        cccnVar.getClass();
        evqs evqsVar2 = fadaVar.c;
        evqsVar2.getClass();
        cccr.b(evqsVar2, cccnVar);
        cccr.d(cbueVarA.a, cccnVar);
        cccr.c(cbueVarA.b, cccnVar);
        ccco cccoVarA = cccr.a(cccnVar);
        cccpVar.copyOnWrite();
        cccq cccqVar = (cccq) cccpVar.instance;
        cccqVar.c = cccoVarA;
        cccqVar.b |= 1;
        DesugarCollections.unmodifiableList(cccqVar.d).getClass();
        evtg<evqs> evtgVar = fadaVar.d;
        evtgVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
        for (evqs evqsVar3 : evtgVar) {
            byte[] bArrI2 = evqsVar3.I();
            bArrI2.getClass();
            cbue cbueVarA2 = cbwo.a(bArrI2);
            cccn cccnVar2 = (cccn) cccoVar.createBuilder();
            cccnVar2.getClass();
            evqsVar3.getClass();
            cccr.b(evqsVar3, cccnVar2);
            cccr.d(cbueVarA2.a, cccnVar2);
            cccr.c(cbueVarA2.b, cccnVar2);
            arrayList.add(cccr.a(cccnVar2));
        }
        cccpVar.copyOnWrite();
        cccq cccqVar2 = (cccq) cccpVar.instance;
        evtg evtgVar2 = cccqVar2.d;
        if (!evtgVar2.c()) {
            cccqVar2.d = evsn.mutableCopy(evtgVar2);
        }
        evpz.addAll(arrayList, cccqVar2.d);
        evsn evsnVarBuild = cccpVar.build();
        evsnVarBuild.getClass();
        return (cccq) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.ccqy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, cccv cccvVar, cfre cfreVar, List list, ccfw ccfwVar, fcxy fcxyVar) throws Throwable {
        ccrb ccrbVar;
        if (fcxyVar instanceof ccrb) {
            ccrbVar = (ccrb) fcxyVar;
            int i = ccrbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccrbVar.c = i - Integer.MIN_VALUE;
            } else {
                ccrbVar = new ccrb(this, fcxyVar);
            }
        }
        Object objA = ccrbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccrbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ccrh ccrhVarA = this.d.a(str, cccvVar, cfreVar, list, ccfwVar);
            cezt ceztVar = this.b;
            ccrbVar.c = 1;
            objA = cezq.a(ceztVar, ccrhVarA, ccrbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fctx.a;
    }
}
