package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axgh {
    public final fcsu a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axgh(fcsu fcsuVar, fcsu fcsuVar2) {
        new ConcurrentHashMap();
        this.b = fcsuVar;
        this.a = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bajf a(ConversationIdType conversationIdType) {
        eieu eieuVarK = eiiy.k("BugleDbOperationsCached::getExistingConversation");
        try {
            bajf bajfVarA = ((bapl) this.b.b()).a(conversationIdType);
            eieuVarK.close();
            return bajfVarA;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
