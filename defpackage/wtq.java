package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.conversation.draft.EditingData;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wtq implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wtq(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wtp wtpVar;
        if (fcxyVar instanceof wtp) {
            wtpVar = (wtp) fcxyVar;
            int i = wtpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wtpVar.b = i - Integer.MIN_VALUE;
            } else {
                wtpVar = new wtp(this, fcxyVar);
            }
        }
        Object obj2 = wtpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wtpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            EditingData editingData = ((vvw) obj).f;
            MessageId messageId = editingData != null ? editingData.c : null;
            wtpVar.b = 1;
            if (fdpmVar.fO(messageId, wtpVar) == fcylVar) {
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
