package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.search.homeview.ZeroStateContentGridLayout;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daas implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ZeroStateContentGridLayout a(View view) {
        if (!(view instanceof ZeroStateContentGridLayout)) {
            throw new IllegalStateException(a.L(view, daap.class, "Attempt to inject a View wrapper of type "));
        }
        ZeroStateContentGridLayout zeroStateContentGridLayout = (ZeroStateContentGridLayout) view;
        zeroStateContentGridLayout.getClass();
        return zeroStateContentGridLayout;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
