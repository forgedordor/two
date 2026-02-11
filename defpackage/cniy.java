package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cniy implements cfoy {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/tachygram/control/ControlInboxMessageHandler");
    private final Map b;
    private final fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cniy(Map map, fdjx fdjxVar) {
        fdjxVar.getClass();
        this.b = map;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfoy
    public final eiju a(ezjj ezjjVar) {
        ezjjVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new cniw(this, ezjjVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezjj ezjjVar, fcxy fcxyVar) {
        cnix cnixVar;
        if (fcxyVar instanceof cnix) {
            cnixVar = (cnix) fcxyVar;
            int i = cnixVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnixVar.c = i - Integer.MIN_VALUE;
            } else {
                cnixVar = new cnix(this, fcxyVar);
            }
        }
        Object obj = cnixVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnixVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            int i3 = ezjjVar.d;
            ezji ezjiVarB = ezji.b(i3);
            if (ezjiVarB == null) {
                ezjiVarB = ezji.UNRECOGNIZED;
            }
            if (ezjiVarB != ezji.TACHYGRAM_CONTROL_MESSAGE) {
                ezji ezjiVarB2 = ezji.b(i3);
                if (ezjiVarB2 == null) {
                    ezjiVarB2 = ezji.UNRECOGNIZED;
                }
                throw new IllegalArgumentException("Expected messageType TACHYGRAM_CONTROL_MESSAGE, but received: ".concat(String.valueOf(ezjiVarB2.name())));
            }
            ezmw ezmwVar = (ezmw) evsn.parseFrom(ezmw.a, ezjjVar.e);
            ezmwVar.getClass();
            int i4 = ezmwVar.b;
            ezmv ezmvVar = i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? null : ezmv.TRIGGER_CONFIGURATION_REFRESH : ezmv.CALL_HOME_MESSAGE : ezmv.CLEAR_AUTH_TOKEN : ezmv.MESSAGE_NOT_SET;
            ezmvVar.getClass();
            cniz cnizVar = (cniz) this.b.get(ezmvVar);
            if (cnizVar == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleTachygram");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/tachygram/control/ControlInboxMessageHandler", "handleInboxMessageInternal", 38, "ControlInboxMessageHandler.kt")).t("No handler for TachygramControlMessage of type %s", ezmvVar.name());
                return true;
            }
            ezol ezolVar = ezjjVar.i;
            if (ezolVar == null) {
                ezolVar = ezol.a;
            }
            ezolVar.getClass();
            cnixVar.c = 1;
            Object objA = cnizVar.a(ezmwVar, ezolVar, cnixVar);
            return objA == fcylVar ? fcylVar : objA;
        } catch (evtj unused) {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleTachygram");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/tachygram/control/ControlInboxMessageHandler", "handleInboxMessageInternal", 43, "ControlInboxMessageHandler.kt")).q("Could not parse TachygramControlMessage. Dropping message.");
            return true;
        }
    }
}
