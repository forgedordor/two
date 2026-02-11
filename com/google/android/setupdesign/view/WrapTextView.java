package com.google.android.setupdesign.view;

import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class WrapTextView extends AppCompatTextView {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WrapTextView(Context context) {
        super(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        Layout layout;
        int lineCount;
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE || (lineCount = (layout = getLayout()).getLineCount()) <= 1) {
            iMakeMeasureSpec = i;
        } else {
            float fMax = 0.0f;
            for (int i3 = 0; i3 < lineCount; i3++) {
                fMax = Math.max(fMax, layout.getLineWidth(i3));
            }
            int iCeil = ((int) Math.ceil(fMax)) + getTotalPaddingLeft() + getTotalPaddingRight();
            if (iCeil < getMeasuredWidth()) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iCeil, Integer.MIN_VALUE);
            }
        }
        if (iMakeMeasureSpec != i) {
            super.onMeasure(iMakeMeasureSpec, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public WrapTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public WrapTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
