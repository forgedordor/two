package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.message.BugleMessageId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccxe {
    private final fdjx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccxe(fdjx fdjxVar) {
        fdjxVar.getClass();
        this.a = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final MessageIdType b(MessageId messageId) {
        messageId.getClass();
        MessageIdType messageIdTypeC = ((BugleMessageId) messageId).c();
        messageIdTypeC.getClass();
        return messageIdTypeC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, MessageId messageId, fcxy fcxyVar) throws Throwable {
        ccxb ccxbVar;
        if (fcxyVar instanceof ccxb) {
            ccxbVar = (ccxb) fcxyVar;
            int i = ccxbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccxbVar.c = i - Integer.MIN_VALUE;
            } else {
                ccxbVar = new ccxb(this, fcxyVar);
            }
        }
        Object objC = ccxbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccxbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarC = auvw.c(this.a, fcyi.a, fdjz.a, new ccxd(this, messageId, str, null));
            ccxbVar.c = 1;
            objC = fdxs.c(eijuVarC, ccxbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
