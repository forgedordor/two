package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccxu implements ccxr {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/emergency/tombstone/EmergencyRcsTombstoneInserterImpl");
    public final fdjx b;
    public final bveg c;
    public final bauh d;
    public final cogw e;
    public final aofc f;
    public final boolean g;
    public final fcsu h;
    private final ccwi i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccxu(fdjx fdjxVar, bveg bvegVar, bauh bauhVar, cogw cogwVar, aofc aofcVar, ccwi ccwiVar, boolean z, fcsu fcsuVar) {
        fdjxVar.getClass();
        bvegVar.getClass();
        bauhVar.getClass();
        cogwVar.getClass();
        aofcVar.getClass();
        ccwiVar.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.c = bvegVar;
        this.d = bauhVar;
        this.e = cogwVar;
        this.f = aofcVar;
        this.i = ccwiVar;
        this.g = z;
        this.h = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v27, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(alqm alqmVar, ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        ccxt ccxtVar;
        if (fcxyVar instanceof ccxt) {
            ccxtVar = (ccxt) fcxyVar;
            int i = ccxtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccxtVar.c = i - Integer.MIN_VALUE;
            } else {
                ccxtVar = new ccxt(this, fcxyVar);
            }
        }
        Object objD = ccxtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccxtVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            if (alqmVar.b().isEmpty()) {
                ekrd ekrdVar = (ekrd) a.g();
                ekrdVar.X(cqnc.s, conversationIdType);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/emergency/tombstone/EmergencyRcsTombstoneInserterImpl", "shouldSkipQuestionnaireDeletionAndInsertion", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "EmergencyRcsTombstoneInserterImpl.kt")).q("Not initializing emergency questionnaire. Recipient does not match emergency config.");
                return true;
            }
            String str = ((aubq) alqmVar.e().get()).d;
            str.getClass();
            ccwi ccwiVar = this.i;
            ccxtVar.d = conversationIdType;
            ccxtVar.c = 1;
            objD = ccwiVar.d(str, ccxtVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = ccxtVar.d;
            fctl.b(objD);
        }
        if (!((List) objD).isEmpty()) {
            ekrd ekrdVar2 = (ekrd) a.g();
            ekrdVar2.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/emergency/tombstone/EmergencyRcsTombstoneInserterImpl", "shouldSkipQuestionnaireDeletionAndInsertion", 112, "EmergencyRcsTombstoneInserterImpl.kt")).q("Not initializing emergency questionnaire. Active emergency session ongoing.");
            return true;
        }
        String[] strArr = MessagesTable.a;
        brec brecVar = new brec();
        brecVar.m(conversationIdType);
        brecVar.am(avbn.d);
        brecVar.S(this.e.f().toEpochMilli());
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("EmergencyRcsTombstoneInserter::isLastMessageQuestionnaire");
        brdrVarD.g(brecVar);
        bran branVar = MessagesTable.c;
        brdrVarD.d(new brdo(branVar.i, false));
        brdrVarD.y(1);
        brap brapVar = (brap) brdrVarD.b().q(branVar.k);
        try {
            ekgb ekgbVarB = brapVar.B();
            brapVar.close();
            ekgbVarB.getClass();
            if (ekgbVarB.isEmpty() || ((Integer) ekgbVarB.get(0)).intValue() != 268) {
                return false;
            }
            ekrd ekrdVar3 = (ekrd) a.g();
            ekrdVar3.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/emergency/tombstone/EmergencyRcsTombstoneInserterImpl", "shouldSkipQuestionnaireDeletionAndInsertion", 119, "EmergencyRcsTombstoneInserterImpl.kt")).q("Not initializing emergency questionnaire. Last message is questionnaire");
            return true;
        } catch (Throwable th) {
            try {
                brapVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
