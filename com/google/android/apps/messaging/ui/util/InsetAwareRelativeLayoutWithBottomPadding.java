package com.google.android.apps.messaging.ui.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.WindowInsets;
import android.widget.RelativeLayout;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class InsetAwareRelativeLayoutWithBottomPadding extends RelativeLayout {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InsetAwareRelativeLayoutWithBottomPadding(Context context) {
        super(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchApplyWindowInsets(windowInsets);
        }
        setPadding(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
        return windowInsets;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public InsetAwareRelativeLayoutWithBottomPadding(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public InsetAwareRelativeLayoutWithBottomPadding(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
