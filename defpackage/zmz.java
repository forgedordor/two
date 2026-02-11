package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zmz implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zmz(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zmy zmyVar;
        if (fcxyVar instanceof zmy) {
            zmyVar = (zmy) fcxyVar;
            int i = zmyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zmyVar.b = i - Integer.MIN_VALUE;
            } else {
                zmyVar = new zmy(this, fcxyVar);
            }
        }
        Object obj2 = zmyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zmyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            MessageId messageId = (MessageId) obj;
            ((ekrd) znp.a.h().h("com/google/android/apps/messaging/conversation2/messagelist/paging/MessageListPagingDataProviderImpl$getInitialMessageId$$inlined$map$1$2", "emit", 148, "MessageListPagingDataProviderImpl.kt")).t("getInitialMessageId - oldestUnreadMessageIdFlow emitted: %s", messageId != null ? messageId.a() : null);
            zmr zmrVar = messageId != null ? new zmr(messageId) : null;
            zmyVar.b = 1;
            if (fdpmVar.fO(zmrVar, zmyVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
