package com.google.android.libraries.hats20.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import androidx.car.app.model.Alert;
import androidx.viewpager.widget.ViewPager;
import com.google.android.apps.messaging.R;
import defpackage.drim;
import defpackage.drjf;
import defpackage.drjg;
import defpackage.ea;
import defpackage.eg;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class SurveyViewPager extends ViewPager {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SurveyViewPager(Context context) throws Resources.NotFoundException {
        super(context);
        y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void y() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.hats_lib_survey_page_margin);
        int i = this.d;
        this.d = dimensionPixelSize;
        int width = getWidth();
        super.h(width, width, dimensionPixelSize, i);
        requestLayout();
        if (this.e != Integer.MAX_VALUE) {
            this.e = Alert.DURATION_SHOW_INDEFINITELY;
            f();
        }
        d(new drjf(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method androidx.viewpager.widget.ViewPager.v()I */
    public final drim v() {
        if (!(getContext() instanceof eg)) {
            Log.e("HatsLibSurveyViewPager", "Context is not a SurveyPromptActivity, something is very wrong.");
            return null;
        }
        int i = this.c;
        for (ea eaVar : ((eg) getContext()).a().o()) {
            if (drjg.m(eaVar) == i && (eaVar instanceof drim)) {
                return (drim) eaVar;
            }
        }
        Log.e("HatsLibSurveyViewPager", "No Fragment found for the current item, something is very wrong.");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w() {
        v().p();
        v().f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method androidx.viewpager.widget.ViewPager.x()Lppa; */
    public final boolean x() {
        return this.c == this.b.j() + (-1);
    }

    public SurveyViewPager(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        y();
    }
}
