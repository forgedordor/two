package com.google.android.setupdesign.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import defpackage.efsh;
import defpackage.efsj;
import defpackage.eftb;
import defpackage.efte;
import defpackage.eftq;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class IntrinsicSizeFrameLayout extends FrameLayout {
    private static final efte a = new efte(IntrinsicSizeFrameLayout.class);
    private int b;
    private int c;
    private Object d;
    private final Rect e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public IntrinsicSizeFrameLayout(Context context) {
        super(context);
        this.b = 0;
        this.c = 0;
        this.e = new Rect();
        b(context, null, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int a(int i, int i2) {
        if (i2 <= 0) {
            return i;
        }
        int mode = View.MeasureSpec.getMode(i);
        return mode == 0 ? View.MeasureSpec.makeMeasureSpec(this.b, 1073741824) : mode == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.b), 1073741824) : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b(Context context, AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, eftq.n, i, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        efte efteVar = a;
        efteVar.b("CardViewIntrinsicAttribute(" + this.c + ", " + this.b + ")");
        if (eftb.a()) {
            efsj efsjVarH = efsj.h(context);
            efsh efshVar = efsh.CONFIG_CARD_VIEW_INTRINSIC_HEIGHT;
            if (efsjVarH.t(efshVar)) {
                this.b = (int) efsj.h(context).a(context, efshVar);
            } else {
                efteVar.b("PartnerConfig.CONFIG_CARD_VIEW_INTRINSIC_HEIGHT not found");
            }
            efsj efsjVarH2 = efsj.h(context);
            efsh efshVar2 = efsh.CONFIG_CARD_VIEW_INTRINSIC_WIDTH;
            if (efsjVarH2.t(efshVar2)) {
                this.c = (int) efsj.h(context).a(context, efshVar2);
            } else {
                efteVar.b("PartnerConfig.CONFIG_CARD_VIEW_INTRINSIC_WIDTH not found");
            }
            efteVar.b("CardViewIntrinsicPartnerConfig(" + this.c + ", " + this.b + ")");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.d = windowInsets;
        return super.onApplyWindowInsets(windowInsets);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d == null) {
            requestApplyInsets();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i, int i2) {
        int iA;
        if (Build.VERSION.SDK_INT >= 31) {
            WindowMetrics currentWindowMetrics = ((WindowManager) getContext().getSystemService(WindowManager.class)).getCurrentWindowMetrics();
            Rect rect = this.e;
            rect.set(currentWindowMetrics.getBounds());
            Display display = getDisplay();
            if (display != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                display.getRealMetrics(displayMetrics);
                if (rect.width() <= 0 || rect.width() >= displayMetrics.widthPixels) {
                    iA = a(i, this.c);
                } else {
                    getWindowVisibleDisplayFrame(rect);
                    iA = View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824);
                }
            }
        }
        super.onMeasure(iA, a(i2, this.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (eftb.a() && this.b == 0 && this.c == 0) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            setElevation(0.0f);
        }
        super.setLayoutParams(layoutParams);
    }

    public IntrinsicSizeFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.c = 0;
        this.e = new Rect();
        b(context, attributeSet, 0);
    }

    public IntrinsicSizeFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 0;
        this.c = 0;
        this.e = new Rect();
        b(context, attributeSet, i);
    }
}
