package defpackage;

import android.text.SpannableString;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class acjj extends acjp {
    private final ekgb a;
    private final SpannableString b;
    private final ConversationIdType c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acjj(ekgb ekgbVar, SpannableString spannableString, ConversationIdType conversationIdType) {
        this.a = ekgbVar;
        this.b = spannableString;
        this.c = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.acjp
    public final SpannableString a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.acjp
    public final ConversationIdType b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.acjp
    public final ekgb c() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof acjp) {
            acjp acjpVar = (acjp) obj;
            if (ekjz.h(this.a, acjpVar.c()) && this.b.equals(acjpVar.a()) && this.c.equals(acjpVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ConversationIdType conversationIdType = this.c;
        SpannableString spannableString = this.b;
        return "ProblematicConversation{problematicMessages=" + String.valueOf(this.a) + ", conversationName=" + spannableString.toString() + ", conversationId=" + conversationIdType.toString() + "}";
    }
}
