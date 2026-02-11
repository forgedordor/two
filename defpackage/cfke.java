package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfke {
    public final ConversationId a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfke(int i, ConversationId conversationId) {
        this.b = i;
        this.a = conversationId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cfke)) {
            return false;
        }
        cfke cfkeVar = (cfke) obj;
        return this.b == cfkeVar.b && fdbq.f(this.a, cfkeVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        ConversationId conversationId = this.a;
        return (this.b * 31) + (conversationId == null ? 0 : conversationId.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ConversationIdOrFailureStatus(status=" + ((Object) Integer.toString(this.b - 2)) + ", id=" + this.a + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 int), (null com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId) A[MD:(int, com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId):void (m)] (LINE:2) call: cfke.<init>(int, com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ cfke(int i) {
        this(i, null);
    }
}
