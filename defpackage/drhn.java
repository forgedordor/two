package defpackage;

import android.animation.ValueAnimator;
import com.google.android.libraries.hats20.SurveyPromptActivity;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drhn implements ValueAnimator.AnimatorUpdateListener {
    final /* synthetic */ SurveyPromptActivity a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drhn(SurveyPromptActivity surveyPromptActivity) {
        this.a = surveyPromptActivity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SurveyPromptActivity surveyPromptActivity = this.a;
        surveyPromptActivity.n.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        surveyPromptActivity.n.requestLayout();
    }
}
