package defpackage;

import io.grpc.Status;
import io.grpc.StatusException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cftp {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/proxy/notification/server/PhoneAuthTokenRefresher");
    private final fcsu b;
    private final fcsu c;
    private final eygg d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cftp(fcsu fcsuVar, fcsu fcsuVar2, eygg eyggVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        eyggVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = eyggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ba, code lost:
    
        if (r12 != r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ezol ezolVar, fcxy fcxyVar) throws Throwable {
        cfto cftoVar;
        String str;
        if (fcxyVar instanceof cfto) {
            cftoVar = (cfto) fcxyVar;
            int i = cftoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftoVar.c = i - Integer.MIN_VALUE;
            } else {
                cftoVar = new cfto(this, fcxyVar);
            }
        }
        Object objC = cftoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cftoVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            felm felmVarB = felm.b(ezolVar.b);
            if (felmVarB == null) {
                felmVarB = felm.UNRECOGNIZED;
            }
            if (!felmVarB.equals(felm.PHONE_NUMBER)) {
                Status status = Status.e;
                int i3 = cfsj.a;
                throw new StatusException(status, cfsj.a(3));
            }
            if (!cezu.a()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleBindChannelProxy");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/proxy/notification/server/PhoneAuthTokenRefresher", "getValidAuthToken", 41, "PhoneAuthTokenRefresher.kt")).q("Ignore phone tickle when phone registration is not enabled.");
                Status status2 = Status.l;
                int i4 = cfsj.a;
                throw new StatusException(status2, cfsj.a(2));
            }
            str = ezolVar.c;
            str.getClass();
            eiju eijuVarF = ((dggw) this.b.b()).f(str);
            eijuVarF.getClass();
            cftoVar.d = str;
            cftoVar.c = 1;
            objC = fdxs.c(eijuVarF, cftoVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            str = cftoVar.d;
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                objC.getClass();
                return objC;
            }
            fctl.b(objC);
            eiju eijuVarL = ((cejg) objC).l();
            eijuVarL.getClass();
            cftoVar.c = 3;
            objC = fdxs.c(eijuVarL, cftoVar);
        }
        if (!((Boolean) objC).booleanValue()) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleBindChannelProxy");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/net/proxy/notification/server/PhoneAuthTokenRefresher", "getValidAuthToken", 47, "PhoneAuthTokenRefresher.kt")).q("Ignore phone tickle when MSISDN is not provisioned.");
            Status status3 = Status.l;
            int i5 = cfsj.a;
            throw new StatusException(status3, cfsj.a(4));
        }
        eiju eijuVarB = ((cejj) this.d.b()).b(str);
        eijuVarB.getClass();
        cftoVar.d = null;
        cftoVar.c = 2;
        objC = fdxs.c(eijuVarB, cftoVar);
        if (objC != fcylVar) {
            eiju eijuVarL2 = ((cejg) objC).l();
            eijuVarL2.getClass();
            cftoVar.c = 3;
            objC = fdxs.c(eijuVarL2, cftoVar);
        }
        return fcylVar;
    }
}
