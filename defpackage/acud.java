package defpackage;

import android.view.View;
import com.google.android.apps.messaging.home.banner.HomeBannerView;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class acud implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static HomeBannerView a(View view) {
        if (!(view instanceof HomeBannerView)) {
            throw new IllegalStateException(a.L(view, acua.class, "Attempt to inject a View wrapper of type "));
        }
        HomeBannerView homeBannerView = (HomeBannerView) view;
        homeBannerView.getClass();
        return homeBannerView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
