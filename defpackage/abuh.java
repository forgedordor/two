package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abuh implements abud {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/emergency/conversationprovider/EmergencyConversationProviderImpl");
    public final fcsu a;
    private final fcsu c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abuh(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.a = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.abud
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, fcxy fcxyVar) throws Throwable {
        abug abugVar;
        alqm alqmVarM;
        if (fcxyVar instanceof abug) {
            abugVar = (abug) fcxyVar;
            int i = abugVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                abugVar.c = i - Integer.MIN_VALUE;
            } else {
                abugVar = new abug(this, fcxyVar);
            }
        }
        Object objB = abugVar.a;
        Object obj = fcyl.a;
        int i2 = abugVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            alqmVarM = z ? ((alrj) this.c.b()).m() : ((alrj) this.c.b()).l();
            Recipient recipientH = ((anty) this.d.b()).h(alqmVarM);
            abugVar.d = (alqk) alqmVarM;
            abugVar.c = 1;
            objB = b(recipientH, abugVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            alqmVarM = abugVar.d;
            fctl.b(objB);
        }
        Conversation conversation = (Conversation) objB;
        ekrw ekrwVarH = b.h();
        ekrwVarH.X(eksq.a, "BugleSatellite");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.t, conversation.d());
        ekrdVar.X(cqnc.G, alqmVarM);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/emergency/conversationprovider/EmergencyConversationProviderImpl", "getOrCreateEsosConversation", 52, "EmergencyConversationProviderImpl.kt")).q("Created or retrieved eSOS Conversation");
        return conversation.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Recipient recipient, fcxy fcxyVar) throws Throwable {
        abue abueVar;
        if (fcxyVar instanceof abue) {
            abueVar = (abue) fcxyVar;
            int i = abueVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                abueVar.c = i - Integer.MIN_VALUE;
            } else {
                abueVar = new abue(this, fcxyVar);
            }
        }
        Object objA = abueVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = abueVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            abuf abufVar = new abuf(this, recipient, null);
            abueVar.c = 1;
            objA = fdjy.a(abufVar, abueVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
