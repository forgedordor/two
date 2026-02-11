package defpackage;

import android.view.View;
import com.google.android.libraries.surveys.internal.view.SurveyViewPager;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecwd extends pph {
    final /* synthetic */ SurveyViewPager a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecwd(SurveyViewPager surveyViewPager) {
        this.a = surveyViewPager;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pph, defpackage.ppd
    public final void b(int i) {
        SurveyViewPager surveyViewPager = this.a;
        surveyViewPager.invalidate();
        ecsm ecsmVarV = surveyViewPager.v();
        if (ecsmVarV != null) {
            ecsmVarV.p();
            ecsmVarV.f();
            View view = ecsmVarV.Q;
            if (view != null) {
                view.sendAccessibilityEvent(32);
            }
        }
        surveyViewPager.requestLayout();
    }
}
