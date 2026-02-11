package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public abstract class baqv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static baqv c(ConversationIdType conversationIdType) {
        bakc bakcVar = new bakc();
        bakcVar.b(conversationIdType);
        bakcVar.c(false);
        return bakcVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static baqv d(ConversationIdType conversationIdType) {
        bakc bakcVar = new bakc();
        bakcVar.b(conversationIdType);
        bakcVar.c(true);
        return bakcVar.a();
    }

    public abstract ConversationIdType a();

    public abstract boolean b();
}
