package defpackage;

import android.view.View;
import com.google.android.apps.messaging.ui.conversation.ComposeMessageView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvmq implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ComposeMessageView a(View view) {
        if (!(view instanceof ComposeMessageView)) {
            throw new IllegalStateException(a.L(view, cvlk.class, "Attempt to inject a View wrapper of type "));
        }
        ComposeMessageView composeMessageView = (ComposeMessageView) view;
        composeMessageView.getClass();
        return composeMessageView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
