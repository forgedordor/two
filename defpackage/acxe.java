package defpackage;

import android.view.View;
import com.google.android.apps.messaging.home.list.ConversationListItemView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acxe implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ConversationListItemView a(View view) {
        if (!(view instanceof ConversationListItemView)) {
            throw new IllegalStateException(a.L(view, acxb.class, "Attempt to inject a View wrapper of type "));
        }
        ConversationListItemView conversationListItemView = (ConversationListItemView) view;
        conversationListItemView.getClass();
        return conversationListItemView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
