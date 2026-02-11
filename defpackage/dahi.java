package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.search.resultsview.ZeroStateSearchMultipleResultsView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dahi implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ZeroStateSearchMultipleResultsView a(View view) {
        if (!(view instanceof ZeroStateSearchMultipleResultsView)) {
            throw new IllegalStateException(a.L(view, dahe.class, "Attempt to inject a View wrapper of type "));
        }
        ZeroStateSearchMultipleResultsView zeroStateSearchMultipleResultsView = (ZeroStateSearchMultipleResultsView) view;
        zeroStateSearchMultipleResultsView.getClass();
        return zeroStateSearchMultipleResultsView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
