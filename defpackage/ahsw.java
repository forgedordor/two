package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.ui.conversation.message.ConversationMessageBubbleView;
import com.google.android.apps.messaging.ui.conversation.message.ConversationMessageView;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahsw extends aak {
    private final Context c;
    private final eidm d;
    private final Drawable e;
    private final float f;
    private boolean g;
    private boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahsw(Context context, eidm eidmVar) throws Resources.NotFoundException {
        super(0, 48);
        this.c = context;
        this.d = eidmVar;
        Drawable drawable = context.getResources().getDrawable(R.drawable.swipe_reply_button, context.getTheme());
        drawable.getClass();
        this.e = drawable;
        this.f = context.getResources().getDimension(R.dimen.reply_swipe_animation_threshold);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float r(float f) {
        if (f == 0.0f) {
            return 1.0f;
        }
        return Math.max(0.0f, 1.0f - (this.c.getResources().getFraction(R.fraction.reply_swipe_hide_separator_fraction, 1, 1) * Math.min(Math.abs(f / this.f), 1.0f)));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3  */
    @Override // defpackage.aag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(Canvas canvas, RecyclerView recyclerView, wv wvVar, float f, float f2, int i, boolean z) throws IOException {
        ConversationMessageView conversationMessageView;
        baea baeaVar;
        float right;
        float fMax;
        float f3;
        canvas.getClass();
        View view = wvVar.a;
        if ((view instanceof ConversationMessageView) && (baeaVar = (conversationMessageView = (ConversationMessageView) view).d) != null) {
            float f4 = 0.0f;
            if (f == 0.0f) {
                conversationMessageView.n(r(f));
                this.g = false;
                this.h = false;
            } else {
                conversationMessageView.n(r(f));
            }
            int top = conversationMessageView.getTop();
            ConversationMessageBubbleView conversationMessageBubbleView = conversationMessageView.f;
            int top2 = top + (conversationMessageBubbleView != null ? conversationMessageBubbleView.getTop() + conversationMessageView.k() + ((conversationMessageView.f.getMeasuredHeight() - conversationMessageView.k()) / 2) : 0);
            Drawable drawable = this.e;
            int intrinsicHeight = top2 - (drawable.getIntrinsicHeight() / 2);
            int intrinsicHeight2 = drawable.getIntrinsicHeight() + intrinsicHeight;
            if (f > 0.0f) {
                int left = conversationMessageView.getLeft() - drawable.getIntrinsicWidth();
                fMax = Math.min(f, this.f);
                right = left;
            } else {
                if (f < 0.0f) {
                    right = conversationMessageView.getRight();
                    fMax = Math.max(f, -this.f);
                }
                int i2 = (int) f4;
                drawable.setBounds(i2, intrinsicHeight, drawable.getIntrinsicWidth() + i2, intrinsicHeight2);
                float fAbs = Math.abs(f);
                f3 = this.f;
                drawable.setAlpha(Math.min((int) ((fAbs / f3) * 255.0f), 255));
                drawable.draw(canvas);
                if (Math.abs(f) > f3) {
                    if (!z && !this.g) {
                        eifp eifpVarA = this.d.a("ReplyTouchHelperCallback#onChildDraw passed threshold");
                        try {
                            MessageIdType messageIdTypeR = baeaVar.r();
                            messageIdTypeR.getClass();
                            einf.g(new ahsq(messageIdTypeR), conversationMessageView);
                            fczl.a(eifpVarA, null);
                            this.g = true;
                        } finally {
                        }
                    }
                    if (!this.h) {
                        conversationMessageView.performHapticFeedback(1);
                        this.h = true;
                    }
                    float fAbs2 = Math.abs(f);
                    float f5 = this.f;
                    if (fAbs2 > f5) {
                        f = Math.signum(f) * (f5 + ((Math.abs(f) - f5) * this.c.getResources().getFraction(R.fraction.slow_reply_swipe_fraction, 1, 1)));
                    }
                }
            }
            f4 = right + fMax;
            int i22 = (int) f4;
            drawable.setBounds(i22, intrinsicHeight, drawable.getIntrinsicWidth() + i22, intrinsicHeight2);
            float fAbs3 = Math.abs(f);
            f3 = this.f;
            drawable.setAlpha(Math.min((int) ((fAbs3 / f3) * 255.0f), 255));
            drawable.draw(canvas);
            if (Math.abs(f) > f3) {
            }
        }
        super.h(canvas, recyclerView, wvVar, f, f2, i, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aag
    public final boolean l() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aag
    public final boolean m(RecyclerView recyclerView, wv wvVar, wv wvVar2) {
        recyclerView.getClass();
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aak
    public final int q(RecyclerView recyclerView, wv wvVar) {
        recyclerView.getClass();
        View view = wvVar.a;
        if (!(view instanceof ConversationMessageView)) {
            return 0;
        }
        return 0;
    }

    @Override // defpackage.aag
    public final void i(wv wvVar, int i) {
    }
}
