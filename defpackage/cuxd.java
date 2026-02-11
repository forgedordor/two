package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.appsettings.RcsSimStatusView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuxd implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static RcsSimStatusView a(View view) {
        if (!(view instanceof RcsSimStatusView)) {
            throw new IllegalStateException(a.L(view, cuxa.class, "Attempt to inject a View wrapper of type "));
        }
        RcsSimStatusView rcsSimStatusView = (RcsSimStatusView) view;
        rcsSimStatusView.getClass();
        return rcsSimStatusView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
