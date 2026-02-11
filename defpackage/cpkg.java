package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpkg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final cpkh a(Boolean bool, Boolean bool2, csdl csdlVar, ConversationId conversationId, String str, ResolvedRecipient resolvedRecipient, boolean z, elka elkaVar, int i, int i2, int i3, eofr eofrVar) {
        if (i3 == 0) {
            throw null;
        }
        return new cpkh(bool, bool2, csdlVar, conversationId, str, resolvedRecipient, z, elkaVar, i, i2, i3, eofrVar, false, null, 98304);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final cpkh c(cpkr cpkrVar, elka elkaVar, int i) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        int i2;
        ConversationIdType conversationIdType;
        String str;
        cpkrVar.getClass();
        int i3 = cpkrVar.b;
        int i4 = i3 & 1;
        if ((i3 & 2) != 0) {
            if (i4 == 0) {
                boolValueOf = null;
            }
            if ((cpkrVar.b & 2) == 0) {
                crvl crvlVar = cpkrVar.d;
                if (crvlVar == null) {
                    crvlVar = crvl.a;
                }
                boolValueOf2 = Boolean.valueOf(!crvlVar.d);
                if (elkaVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
            } else {
                boolValueOf2 = null;
            }
            i2 = cpkrVar.b;
            if ((i2 & 8) == 0) {
                conversationIdType = new ConversationIdType(cpkrVar.f);
                if (conversationIdType.b()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            } else {
                conversationIdType = null;
            }
            if ((i2 & 4) == 0) {
                String str2 = cpkrVar.e;
                if (str2.length() <= 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                str = str2;
            } else {
                str = null;
            }
            return new cpkh(boolValueOf, boolValueOf2, null, conversationIdType != null ? new BugleConversationId(conversationIdType) : null, str, null, false, elkaVar, 3, i, 0, null, true, cpkrVar, 25232);
        }
        if (i4 == 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        cpjr cpjrVar = cpkrVar.c;
        if (cpjrVar == null) {
            cpjrVar = cpjr.a;
        }
        boolValueOf = Boolean.valueOf(!cpjrVar.d);
        if ((cpkrVar.b & 2) == 0) {
        }
        i2 = cpkrVar.b;
        if ((i2 & 8) == 0) {
        }
        if ((i2 & 4) == 0) {
        }
        return new cpkh(boolValueOf, boolValueOf2, null, conversationIdType != null ? new BugleConversationId(conversationIdType) : null, str, null, false, elkaVar, 3, i, 0, null, true, cpkrVar, 25232);
    }
}
