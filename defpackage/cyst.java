package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.gaia.promo.GppExpressSignInTopView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyst implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static GppExpressSignInTopView a(View view) {
        if (!(view instanceof GppExpressSignInTopView)) {
            throw new IllegalStateException(a.L(view, cysq.class, "Attempt to inject a View wrapper of type "));
        }
        GppExpressSignInTopView gppExpressSignInTopView = (GppExpressSignInTopView) view;
        gppExpressSignInTopView.getClass();
        return gppExpressSignInTopView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
