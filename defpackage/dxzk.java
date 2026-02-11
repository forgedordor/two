package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.onegoogle.account.disc.DrawableBadgeViewHolder;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxzk extends AnimatorListenerAdapter {
    final /* synthetic */ Drawable a;
    final /* synthetic */ DrawableBadgeViewHolder b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxzk(DrawableBadgeViewHolder drawableBadgeViewHolder, Drawable drawable) {
        this.a = drawable;
        this.b = drawableBadgeViewHolder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        DrawableBadgeViewHolder drawableBadgeViewHolder = this.b;
        drawableBadgeViewHolder.b.f(this.a);
        drawableBadgeViewHolder.a.setVisibility(0);
    }
}
