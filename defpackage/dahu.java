package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.search.resultsview.conversation.SearchConversationResultItemView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dahu implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static SearchConversationResultItemView a(View view) {
        if (!(view instanceof SearchConversationResultItemView)) {
            throw new IllegalStateException(a.L(view, dahr.class, "Attempt to inject a View wrapper of type "));
        }
        SearchConversationResultItemView searchConversationResultItemView = (SearchConversationResultItemView) view;
        searchConversationResultItemView.getClass();
        return searchConversationResultItemView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
