package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.rcs.setup.RcsWelcomeMessageView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czsa implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static RcsWelcomeMessageView a(View view) {
        if (!(view instanceof RcsWelcomeMessageView)) {
            throw new IllegalStateException(a.L(view, czrx.class, "Attempt to inject a View wrapper of type "));
        }
        RcsWelcomeMessageView rcsWelcomeMessageView = (RcsWelcomeMessageView) view;
        rcsWelcomeMessageView.getClass();
        return rcsWelcomeMessageView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
