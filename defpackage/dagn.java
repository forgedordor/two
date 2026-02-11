package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.search.resultsview.StarredMessagesResultItemView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dagn implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static StarredMessagesResultItemView a(View view) {
        if (!(view instanceof StarredMessagesResultItemView)) {
            throw new IllegalStateException(a.L(view, dagk.class, "Attempt to inject a View wrapper of type "));
        }
        StarredMessagesResultItemView starredMessagesResultItemView = (StarredMessagesResultItemView) view;
        starredMessagesResultItemView.getClass();
        return starredMessagesResultItemView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
