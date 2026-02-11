package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.message.internal.CoreBuglePartialMessageId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxoz implements bxoy {
    public final bxoy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxoz(bxph bxphVar) {
        this.a = bxphVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(MessagePartCoreData messagePartCoreData, bxqj... bxqjVarArr) {
        messagePartCoreData.getClass();
        Uri uriV = messagePartCoreData.v();
        uriV.getClass();
        ConversationIdType conversationIdTypeA = messagePartCoreData.A();
        CoreBuglePartialMessageId coreBuglePartialMessageId = new CoreBuglePartialMessageId(messagePartCoreData.B(), Long.parseLong(messagePartCoreData.W()));
        messagePartCoreData.R();
        ((bxph) this.a).b(conversationIdTypeA, coreBuglePartialMessageId, uriV, messagePartCoreData.p(), bxqjVarArr);
    }
}
