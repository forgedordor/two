package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.google.android.apps.messaging.ui.conversation.typingindicator.ConversationTypingIndicatorView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwuy extends pnz {
    final /* synthetic */ ConversationTypingIndicatorView b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwuy(ConversationTypingIndicatorView conversationTypingIndicatorView) {
        this.b = conversationTypingIndicatorView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pnz
    public final void b(Drawable drawable) {
        ((Animatable) this.b.a).start();
    }
}
