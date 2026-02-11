package defpackage;

import android.view.View;
import com.google.android.apps.messaging.dittosatellite.gaia.gaiapairingsignin.GpWebTabletExpressSignInTopView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abim implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static GpWebTabletExpressSignInTopView a(View view) {
        if (!(view instanceof GpWebTabletExpressSignInTopView)) {
            throw new IllegalStateException(a.L(view, abij.class, "Attempt to inject a View wrapper of type "));
        }
        GpWebTabletExpressSignInTopView gpWebTabletExpressSignInTopView = (GpWebTabletExpressSignInTopView) view;
        gpWebTabletExpressSignInTopView.getClass();
        return gpWebTabletExpressSignInTopView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
