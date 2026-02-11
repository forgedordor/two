package defpackage;

import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class ayqn implements ayms {
    public abstract Action a(MessageIdType messageIdType, ConversationIdType conversationIdType, int i, elny elnyVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Action b() {
        return a(bary.a, barn.a, -1, elny.UNKNOWN_BUGLE_MESSAGE_SOURCE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Action d(MessageIdType messageIdType, elny elnyVar) {
        return a(messageIdType, barn.a, 1, elnyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Action e(elny elnyVar) {
        return a(bary.a, barn.a, 4, elnyVar);
    }
}
