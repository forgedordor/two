package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zjh extends fcyz implements fdat {
    int a;
    final /* synthetic */ zjk b;
    final /* synthetic */ zjj c;
    final /* synthetic */ MessageId d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjh(zjk zjkVar, zjj zjjVar, MessageId messageId, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zjkVar;
        this.c = zjjVar;
        this.d = messageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zjh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if (r11 != r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008c, code lost:
    
        if (r11 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0079  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            zjk zjkVar = this.b;
            if (zjkVar == zjk.f) {
                zjj zjjVar = this.c;
                zjjVar.d.c(vwd.a);
                String strName = zjkVar.name();
                MessageId messageId = this.d;
                this.a = 1;
                obj = zjjVar.g.a(strName, messageId, this);
            } else {
                zjj zjjVar2 = this.c;
                int i2 = zjkVar.i;
                Context context = zjjVar2.b;
                String string = context.getString(i2);
                string.getClass();
                String string2 = context.getString(R.string.emergency_questionnaire_card_message, string);
                string2.getClass();
                this.a = 2;
                if (zjjVar2.b(string2, this) != fcylVar) {
                }
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
                zjj zjjVar3 = this.c;
                zjk zjkVar2 = this.b;
                MessageId messageId2 = this.d;
                String strName2 = zjkVar2.name();
                this.a = 3;
                obj = zjjVar3.g.a(strName2, messageId2, this);
            }
            if (!((Boolean) obj).booleanValue()) {
                ((ekrd) zjj.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/cardstone/EmergencyQuestionnaireCardstoneUiAdapter$questionnaireOnClick$1", "invokeSuspend", 209, "EmergencyQuestionnaireCardstoneUiAdapter.kt")).q("Failed to select questionnaire option");
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            ((ekrd) zjj.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/cardstone/EmergencyQuestionnaireCardstoneUiAdapter$questionnaireOnClick$1", "invokeSuspend", 198, "EmergencyQuestionnaireCardstoneUiAdapter.kt")).q("Failed to select questionnaire option");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zjh(this.b, this.c, this.d, fcxyVar);
    }
}
