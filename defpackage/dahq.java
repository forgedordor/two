package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.search.resultsview.ZeroStateSearchResultsView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dahq implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ZeroStateSearchResultsView a(View view) {
        if (!(view instanceof ZeroStateSearchResultsView)) {
            throw new IllegalStateException(a.L(view, dahm.class, "Attempt to inject a View wrapper of type "));
        }
        ZeroStateSearchResultsView zeroStateSearchResultsView = (ZeroStateSearchResultsView) view;
        zeroStateSearchResultsView.getClass();
        return zeroStateSearchResultsView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
