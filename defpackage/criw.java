package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class criw implements fdap {
    final /* synthetic */ criz a;
    final /* synthetic */ ConversationIdType b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public criw(criz crizVar, ConversationIdType conversationIdType) {
        this.a = crizVar;
        this.b = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        SuggestionData suggestionData = (SuggestionData) obj;
        suggestionData.getClass();
        ((bxlc) this.a.c.b()).l(this.b, suggestionData.w(), new String[0]);
        return fctx.a;
    }
}
