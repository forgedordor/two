package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.appsettings.RcsMultiSimStatusCheckboxView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuvk implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static RcsMultiSimStatusCheckboxView a(View view) {
        if (!(view instanceof RcsMultiSimStatusCheckboxView)) {
            throw new IllegalStateException(a.L(view, cuvg.class, "Attempt to inject a View wrapper of type "));
        }
        RcsMultiSimStatusCheckboxView rcsMultiSimStatusCheckboxView = (RcsMultiSimStatusCheckboxView) view;
        rcsMultiSimStatusCheckboxView.getClass();
        return rcsMultiSimStatusCheckboxView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
