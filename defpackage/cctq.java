package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cctq {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/provision/CertificateValidator");
    private final coha b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final ahmf f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cctq(ahmf ahmfVar, coha cohaVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        ahmfVar.getClass();
        cohaVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.f = ahmfVar;
        this.b = cohaVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r13 == r1) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ccpl ccplVar, fcxy fcxyVar) throws Throwable {
        cctp cctpVar;
        Instant instantA;
        Object objC;
        Object obj;
        ahmf ahmfVar;
        Object objA;
        Instant instant;
        cccq cccqVar;
        if (fcxyVar instanceof cctp) {
            cctpVar = (cctp) fcxyVar;
            int i = cctpVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cctpVar.d = i - Integer.MIN_VALUE;
            } else {
                cctpVar = new cctp(this, fcxyVar);
            }
        }
        Object objB = cctpVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cctpVar.d;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objB);
            if (!((Boolean) this.e.b()).booleanValue()) {
                instantA = this.b.a();
                ahmf ahmfVar2 = this.f;
                cctpVar.a = instantA;
                cctpVar.e = ahmfVar2;
                cctpVar.d = 2;
                objC = ccplVar.c();
                if (objC != fcylVar) {
                    obj = objC;
                    ahmfVar = ahmfVar2;
                    ccil ccilVarA = ahmfVar.a((String) obj, 4);
                    cctpVar.a = instantA;
                    cctpVar.e = null;
                    cctpVar.d = 3;
                    objA = ccilVarA.a(cctpVar);
                    if (objA != fcylVar) {
                    }
                }
                return fcylVar;
            }
            coha cohaVar = this.b;
            cctpVar.a = ccplVar;
            cctpVar.d = 1;
            objB = cohaVar.b(cctpVar);
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    ahmfVar = cctpVar.e;
                    Instant instant2 = (Instant) cctpVar.a;
                    fctl.b(objB);
                    obj = objB;
                    instantA = instant2;
                    ccil ccilVarA2 = ahmfVar.a((String) obj, 4);
                    cctpVar.a = instantA;
                    cctpVar.e = null;
                    cctpVar.d = 3;
                    objA = ccilVarA2.a(cctpVar);
                    if (objA != fcylVar) {
                        Instant instant3 = instantA;
                        objB = objA;
                        instant = instant3;
                        cccqVar = (cccq) objB;
                        if (cccqVar != null) {
                        }
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/CertificateValidator", "certificateChainNeedsRefresh", 42, "CertificateValidator.kt")).q("No certificate chain found, needs to download");
                        return true;
                    }
                    return fcylVar;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                instant = (Instant) cctpVar.a;
                fctl.b(objB);
                cccqVar = (cccq) objB;
                if (cccqVar != null || (cccqVar.b & 1) == 0 || cccqVar.d.isEmpty()) {
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/CertificateValidator", "certificateChainNeedsRefresh", 42, "CertificateValidator.kt")).q("No certificate chain found, needs to download");
                    return true;
                }
                Long l = (Long) this.c.b();
                ccco cccoVar = cccqVar.c;
                if (cccoVar == null) {
                    cccoVar = ccco.a;
                }
                evvp evvpVar = cccoVar.d;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                evvpVar.getClass();
                Instant instantD = evxd.d(evvpVar);
                l.getClass();
                Instant instantPlus = instantD.plus(Duration.ofDays(l.longValue()));
                Long l2 = (Long) this.d.b();
                ccco cccoVar2 = cccqVar.c;
                if (cccoVar2 == null) {
                    cccoVar2 = ccco.a;
                }
                evvp evvpVar2 = cccoVar2.e;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                List listB = fcva.b(evvpVar2);
                evtg evtgVar = cccqVar.d;
                evtgVar.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
                Iterator<E> it = evtgVar.iterator();
                while (it.hasNext()) {
                    evvp evvpVar3 = ((ccco) it.next()).e;
                    if (evvpVar3 == null) {
                        evvpVar3 = evvp.a;
                    }
                    evvpVar3.getClass();
                    arrayList.add(evvpVar3);
                }
                List listAh = fcva.ah(listB, arrayList);
                evvp evvpVar4 = evxc.a;
                evxb evxbVar = evxb.a;
                evxbVar.getClass();
                evvp evvpVar5 = (evvp) fcva.V(listAh, evxbVar);
                evvpVar5.getClass();
                Instant instantD2 = evxd.d(evvpVar5);
                l2.getClass();
                Instant instantMinus = instantD2.minus(Duration.ofDays(l2.longValue()));
                boolean zIsAfter = instant.isAfter(instantPlus);
                boolean zIsAfter2 = instant.isAfter(instantMinus);
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/CertificateValidator", "certificateChainNeedsRefresh", 62, "CertificateValidator.kt")).H("Certificate chain needs refresh if stale: %b, or expires soon: %b", zIsAfter, zIsAfter2);
                if (!instant.isAfter(instantPlus) && !instant.isAfter(instantMinus)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            ccplVar = (ccpl) cctpVar.a;
            fctl.b(objB);
        }
        instantA = (Instant) objB;
        ahmf ahmfVar22 = this.f;
        cctpVar.a = instantA;
        cctpVar.e = ahmfVar22;
        cctpVar.d = 2;
        objC = ccplVar.c();
        if (objC != fcylVar) {
        }
        return fcylVar;
    }
}
