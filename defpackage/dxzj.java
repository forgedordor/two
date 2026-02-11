package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.google.android.libraries.onegoogle.account.disc.DrawableBadgeViewHolder;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxzj extends AnimatorListenerAdapter {
    final /* synthetic */ DrawableBadgeViewHolder.AlphaLayerDrawable a;
    final /* synthetic */ Drawable b;
    final /* synthetic */ DrawableBadgeViewHolder c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxzj(DrawableBadgeViewHolder drawableBadgeViewHolder, DrawableBadgeViewHolder.AlphaLayerDrawable alphaLayerDrawable, Drawable drawable) {
        this.a = alphaLayerDrawable;
        this.b = drawable;
        this.c = drawableBadgeViewHolder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.c.b.f(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.c.b.f(this.a);
    }
}
