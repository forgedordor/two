package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.debug.DebugPrefsItemView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxbv implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static DebugPrefsItemView a(View view) {
        if (!(view instanceof DebugPrefsItemView)) {
            throw new IllegalStateException(a.L(view, cxbs.class, "Attempt to inject a View wrapper of type "));
        }
        DebugPrefsItemView debugPrefsItemView = (DebugPrefsItemView) view;
        debugPrefsItemView.getClass();
        return debugPrefsItemView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
