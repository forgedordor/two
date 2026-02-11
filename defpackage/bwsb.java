package defpackage;

import io.grpc.Status;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwsb {
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/rpc/IdentityBoundRealTachyonRegistrationRpc");
    public final aubq a;
    public final fcsu b;
    public final fdjx c;
    private final eygg e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwsb(aubq aubqVar, eygg eyggVar, fcsu fcsuVar, fdjx fdjxVar) {
        eyggVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.a = aubqVar;
        this.e = eyggVar;
        this.b = fcsuVar;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cffs cffsVar, fcxy fcxyVar) throws Throwable {
        bwrz bwrzVar;
        if (fcxyVar instanceof bwrz) {
            bwrzVar = (bwrz) fcxyVar;
            int i = bwrzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwrzVar.c = i - Integer.MIN_VALUE;
            } else {
                bwrzVar = new bwrz(this, fcxyVar);
            }
        }
        Object objC = bwrzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwrzVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarB = ((cema) this.e.b()).b(cffsVar, cepz.c("Bugle.Etouffee.LookupRegistered"));
                bwrzVar.d = cffsVar;
                bwrzVar.c = 1;
                objC = fdxs.c(eijuVarB, bwrzVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cffsVar = bwrzVar.d;
                fctl.b(objC);
            }
            ezjv ezjvVar = (ezjv) objC;
            String str = cffsVar.a;
            ezjvVar.getClass();
            evtg<ezqd> evtgVar = ezjvVar.c;
            evtgVar.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(evtgVar, 10)), 16));
            for (ezqd ezqdVar : evtgVar) {
                ezol ezolVar = ezqdVar.b;
                if (ezolVar == null) {
                    ezolVar = ezol.a;
                }
                String str2 = ezolVar.c;
                evtg evtgVar2 = ezqdVar.c;
                evtgVar2.getClass();
                fcti fctiVar = new fcti(str2, ekfv.a(evtgVar2));
                linkedHashMap.put(fctiVar.a, fctiVar.b);
            }
            return new bwry(1, str, ekfv.e(linkedHashMap), 0);
        } catch (fbtf e) {
            ekrw ekrwVarJ = d.j();
            ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/rpc/IdentityBoundRealTachyonRegistrationRpc", "executeRpc", 74, "IdentityBoundRealTachyonRegistrationRpc.kt")).q("Caught StatusRuntimeException, failed to retrieve registration Ids from tachyon");
            Status status = e.a;
            return new bwry(3, cffsVar.a, ekoj.a, status.getCode().value());
        }
    }
}
