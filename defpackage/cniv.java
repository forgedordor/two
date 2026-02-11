package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cniv implements cniz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/tachygram/control/ClearAuthTokenMessageHandler");
    private final cejk b;
    private final cfzf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cniv(cejk cejkVar, cfzf cfzfVar) {
        cejkVar.getClass();
        cfzfVar.getClass();
        this.b = cejkVar;
        this.c = cfzfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cniz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ezmw ezmwVar, ezol ezolVar, fcxy fcxyVar) throws Throwable {
        cniu cniuVar;
        String str;
        cejg cejgVarA;
        Object objC;
        String str2;
        if (fcxyVar instanceof cniu) {
            cniuVar = (cniu) fcxyVar;
            int i = cniuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cniuVar.d = i - Integer.MIN_VALUE;
            } else {
                cniuVar = new cniu(this, fcxyVar);
            }
        }
        Object obj = cniuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cniuVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleTachygram");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/tachygram/control/ClearAuthTokenMessageHandler", "handleControlMessage", 28, "ClearAuthTokenMessageHandler.kt")).q("Handling ClearAuthToken control message from Tachyon.");
            str = ezolVar.c;
            str.getClass();
            cejgVarA = this.b.a(new cfre(str));
            eiju eijuVarH = cejgVarA.o().h();
            cniuVar.a = ezmwVar;
            cniuVar.e = str;
            cniuVar.f = cejgVarA;
            cniuVar.d = 1;
            objC = fdxs.c(eijuVarH, cniuVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) cniuVar.a;
            fctl.b(obj);
            this.c.h(str2);
            return true;
        }
        cejg cejgVar = cniuVar.f;
        str = cniuVar.e;
        ezmw ezmwVar2 = (ezmw) cniuVar.a;
        fctl.b(obj);
        cejgVarA = cejgVar;
        ezmwVar = ezmwVar2;
        objC = obj;
        byte[] bArr = (byte[]) objC;
        ezpb ezpbVar = (ezmwVar.b == 1 ? (ezic) ezmwVar.c : ezic.a).b;
        if (ezpbVar == null) {
            ezpbVar = ezpb.a;
        }
        evqs evqsVar = ezpbVar.c;
        evqsVar.getClass();
        if (!Arrays.equals(bArr, evqsVar.I())) {
            return false;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleTachygram");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/tachygram/control/ClearAuthTokenMessageHandler", "handleControlMessage", 35, "ClearAuthTokenMessageHandler.kt")).q("Clearing auth token and stopping bind channel.");
        eiju eijuVarV = cejgVarA.v();
        eijuVarV.getClass();
        cniuVar.a = str;
        cniuVar.e = null;
        cniuVar.f = null;
        cniuVar.d = 2;
        if (fdxs.c(eijuVarV, cniuVar) != fcylVar) {
            str2 = str;
            this.c.h(str2);
            return true;
        }
        return fcylVar;
    }
}
