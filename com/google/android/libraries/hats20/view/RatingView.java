package com.google.android.libraries.hats20.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.libraries.hats20.ui.StarRatingBar;
import defpackage.csq;
import defpackage.drja;
import defpackage.drjb;
import defpackage.drjc;
import defpackage.ekgp;
import defpackage.erwy;
import defpackage.pop;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class RatingView extends LinearLayout {
    private static final ekgp b;
    public drjc a;
    private erwy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        csq csqVar = new csq();
        csqVar.put(0, Integer.valueOf(R.drawable.ic_sentiment_very_dissatisfied_grey600_36dp));
        csqVar.put(1, Integer.valueOf(R.drawable.ic_sentiment_dissatisfied_grey600_36dp));
        csqVar.put(2, Integer.valueOf(R.drawable.ic_sentiment_neutral_grey600_36dp));
        csqVar.put(3, Integer.valueOf(R.drawable.ic_sentiment_satisfied_grey600_36dp));
        csqVar.put(4, Integer.valueOf(R.drawable.ic_sentiment_very_satisfied_grey600_36dp));
        b = ekgp.j(csqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RatingView(Context context) {
        super(context);
        c(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(Context context) {
        setOrientation(1);
        LayoutInflater.from(context).inflate(R.layout.hats_survey_rating_smiley_star, (ViewGroup) this, true);
        context.getSystemService("accessibility");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void d(TextView textView, String str) {
        textView.setText(str);
        textView.setContentDescription(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view, int i, int i2) {
        String str = String.format("%d of %d", Integer.valueOf(i), Integer.valueOf(i2));
        if (i == 1) {
            str = str + " " + ((String) this.c.c.get(0));
        } else if (i == i2) {
            str = str + " " + ((String) this.c.c.get(1));
        }
        view.setContentDescription(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(erwy erwyVar, boolean z) {
        this.c = erwyVar;
        d((TextView) findViewById(R.id.hats_lib_survey_rating_low_value_text), (String) erwyVar.c.get(0));
        d((TextView) findViewById(R.id.hats_lib_survey_rating_high_value_text), (String) erwyVar.c.get(1));
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.hats_lib_survey_rating_images_container);
        StarRatingBar starRatingBar = (StarRatingBar) findViewById(R.id.hats_lib_star_rating_bar);
        if (!z) {
            starRatingBar.setVisibility(0);
            int i = erwyVar.b;
            if (i < 3) {
                throw new IllegalArgumentException("numStars must be at least 3");
            }
            starRatingBar.a = i;
            starRatingBar.requestLayout();
            starRatingBar.b = new drjb(this, starRatingBar, erwyVar);
            return;
        }
        viewGroup.setVisibility(0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i2 = 0;
        while (i2 < 5) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.hats_survey_question_rating_item, viewGroup, false);
            ((ImageView) viewInflate.findViewById(R.id.hats_lib_survey_rating_icon)).setImageDrawable(pop.b(getResources(), ((Integer) b.get(Integer.valueOf(i2))).intValue(), null));
            int i3 = i2 + 1;
            viewInflate.setTag(Integer.valueOf(i3));
            a(viewInflate, i3, 5);
            viewInflate.setOnClickListener(new drja(this, viewGroup, i3));
            if (i2 == 0) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) viewInflate.getLayoutParams();
                if (i2 != 0) {
                    layoutParams.setMargins(0, layoutParams.topMargin, layoutParams.rightMargin, layoutParams.bottomMargin);
                } else {
                    layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, 0, layoutParams.bottomMargin);
                }
                viewInflate.setLayoutParams(layoutParams);
            } else if (i2 == 4) {
                i2 = 4;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) viewInflate.getLayoutParams();
                if (i2 != 0) {
                }
                viewInflate.setLayoutParams(layoutParams2);
            }
            viewGroup.addView(viewInflate);
            i2 = i3;
        }
    }

    public RatingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    public RatingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        c(context);
    }

    public RatingView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        c(context);
    }
}
