package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccxs extends fcyz implements fdat {
    int a;
    final /* synthetic */ ccxu b;
    final /* synthetic */ alqm c;
    final /* synthetic */ ConversationIdType d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccxs(ccxu ccxuVar, alqm alqmVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ccxuVar;
        this.c = alqmVar;
        this.d = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccxs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        if (r10 == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ccxu ccxuVar = this.b;
            alqm alqmVar = this.c;
            ConversationIdType conversationIdType = this.d;
            this.a = 1;
            obj = ccxuVar.a(alqmVar, conversationIdType, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        obj.getClass();
        aoer aoerVar = (aoer) fcva.N((List) obj);
        ConversationIdType conversationIdType2 = this.d;
        String[] strArr = MessagesTable.a;
        brec brecVar = new brec();
        brecVar.ae(268);
        brecVar.m(conversationIdType2);
        brdk brdkVar = new brdk();
        brdkVar.f("EmergencyRcsTombstoneInserter::removeQuestionnaireIfExists");
        brdkVar.b = new brdv(brecVar);
        brdkVar.d();
        ccxu ccxuVar2 = this.b;
        MessageCoreData messageCoreDataK = ccxuVar2.c.k(aoerVar.h().b(), aoerVar.h(), conversationIdType2, 268, ccxuVar2.e.f().toEpochMilli(), null);
        MessageIdType messageIdTypeA = ccxuVar2.d.a(messageCoreDataK);
        ekrd ekrdVar = (ekrd) ccxu.a.g();
        ekrdVar.X(cqnc.s, conversationIdType2);
        ekrdVar.X(cqnc.b, messageIdTypeA);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/emergency/tombstone/EmergencyRcsTombstoneInserterImpl$deleteAndInsertQuestionnaireTombstone$1", "invokeSuspend", 79, "EmergencyRcsTombstoneInserterImpl.kt")).q("New emergency questionnaire inserted");
        ((baqi) ccxuVar2.h.b()).e(conversationIdType2, messageIdTypeA, new Long(messageCoreDataK.o()), bvdk.UNARCHIVED, false);
        return fctx.a;
        if (((Boolean) obj).booleanValue()) {
            return fctx.a;
        }
        eiju eijuVarB = this.b.f.a().b();
        eijuVarB.getClass();
        this.a = 2;
        obj = fdxs.c(eijuVarB, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ccxs(this.b, this.c, this.d, fcxyVar);
    }
}
