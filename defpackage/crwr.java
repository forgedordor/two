package defpackage;

import android.database.sqlite.SQLiteException;
import j$.time.Instant;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crwr {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/util/spam/a2p/data/A2pConversationSubscriptionsDatabaseOperations");
    public final dqsn a;
    public final fcsu b;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crwr(fcyh fcyhVar, dqsn dqsnVar, fcsu fcsuVar) {
        fcyhVar.getClass();
        dqsnVar.getClass();
        this.d = fcyhVar;
        this.a = dqsnVar;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final crwh a(long j) {
        Function function = new Function() { // from class: crwj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function2) {
                return Function$CC.$default$andThen(this, function2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bmgn bmgnVar = (bmgn) obj;
                bmgnVar.aA(0, "participant_id");
                long j2 = bmgnVar.a;
                bmgnVar.aA(1, "conversation_toolstone_state");
                crws crwsVar = bmgnVar.b;
                crwsVar.getClass();
                bmgnVar.aA(3, "conversation_subscription_state");
                crwi crwiVar = bmgnVar.d;
                crwiVar.getClass();
                bmgnVar.aA(4, "last_action_timestamp");
                Instant instant = bmgnVar.e;
                instant.getClass();
                return new crwh(j2, crwsVar, crwiVar, instant);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function2) {
                return Function$CC.$default$compose(this, function2);
            }
        };
        bmhr bmhrVarA = bmhw.a();
        bmhrVarA.A("a2p_conversation_subscriptions.queryOnParticipantId");
        bmhrVarA.q();
        bmhv bmhvVar = new bmhv();
        bmhvVar.b(j);
        bmhrVarA.k(new bmhu(bmhvVar));
        bmgn bmgnVar = (bmgn) dqru.c(bmhrVarA.b());
        return (crwh) (bmgnVar != null ? function.apply(bmgnVar) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(long j, fcxy fcxyVar) {
        return eicj.a(this.d, new crwm(this, j, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(long j, crws crwsVar, crwi crwiVar, fcxy fcxyVar) {
        return eicj.a(this.d, new crwq(this, j, crwsVar, crwiVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(anue anueVar, fcxy fcxyVar) {
        String str = anueVar.a;
        str.getClass();
        Object objA = eicj.a(this.d, new crwl(Long.parseLong(str), null), fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objA != fcylVar) {
            objA = fctx.a;
        }
        return objA == fcylVar ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(anue anueVar, fcxy fcxyVar) {
        String str = anueVar.a;
        str.getClass();
        return b(Long.parseLong(str), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(anue anueVar, crws crwsVar, crwi crwiVar, fcxy fcxyVar) throws Throwable {
        crwn crwnVar;
        if (fcxyVar instanceof crwn) {
            crwnVar = (crwn) fcxyVar;
            int i = crwnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crwnVar.c = i - Integer.MIN_VALUE;
            } else {
                crwnVar = new crwn(this, fcxyVar);
            }
        }
        crwn crwnVar2 = crwnVar;
        Object obj = crwnVar2.a;
        Object obj2 = fcyl.a;
        int i2 = crwnVar2.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                anue anueVar2 = crwnVar2.d;
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            String str = anueVar.a;
            str.getClass();
            long j = Long.parseLong(str);
            crwnVar2.d = anueVar;
            crwnVar2.c = 1;
            Object objC = c(j, crwsVar, crwiVar, crwnVar2);
            return objC == obj2 ? obj2 : objC;
        } catch (SQLiteException e) {
            ekrw ekrwVarJ = c.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/util/spam/a2p/data/A2pConversationSubscriptionsDatabaseOperations", "updateSubscription", 58, "A2pConversationSubscriptionsDatabaseOperations.kt")).t("Error updating subscription for recipientId: %s", anueVar.a);
            return false;
        }
    }
}
