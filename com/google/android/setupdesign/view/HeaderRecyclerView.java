package com.google.android.setupdesign.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.eftq;
import defpackage.efuw;
import defpackage.vo;
import defpackage.wb;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class HeaderRecyclerView extends RecyclerView {
    public View ab;
    private int ac;
    private boolean ad;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HeaderRecyclerView(Context context) {
        super(context);
        this.ad = false;
        a((AttributeSet) null, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a(AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, eftq.i, i, 0);
        this.ac = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.support.v7.widget.RecyclerView
    public final void al(vo voVar) {
        if (this.ab != null && voVar != null) {
            efuw efuwVar = new efuw(voVar);
            efuwVar.a = this.ab;
            voVar = efuwVar;
        }
        super.al(voVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.support.v7.widget.RecyclerView
    public final void ao(wb wbVar) {
        super.ao(wbVar);
        if (wbVar == null || this.ab != null || this.ac == 0) {
            return;
        }
        this.ab = LayoutInflater.from(getContext()).inflate(this.ac, (ViewGroup) this, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        if (r1 != false) goto L30;
     */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View viewFindFocus;
        boolean z = false;
        if (!this.ad || keyEvent.getAction() != 1) {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19) {
                    if (keyCode == 20 && (viewFindFocus = findFocus()) != null) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        viewFindFocus.getLocationInWindow(iArr);
                        getLocationInWindow(iArr2);
                        int measuredHeight = (iArr[1] + viewFindFocus.getMeasuredHeight()) - (iArr2[1] + getMeasuredHeight());
                        if (measuredHeight > 0) {
                            ar(0, Math.min((int) (getMeasuredHeight() * 0.7f), measuredHeight));
                            z = true;
                        }
                    }
                    this.ad = z;
                } else {
                    View viewFindFocus2 = findFocus();
                    if (viewFindFocus2 != null) {
                        int[] iArr3 = new int[2];
                        int[] iArr4 = new int[2];
                        viewFindFocus2.getLocationInWindow(iArr3);
                        getLocationInWindow(iArr4);
                        int i = iArr3[1] - iArr4[1];
                        if (i < 0) {
                            ar(0, Math.max((int) (getMeasuredHeight() * (-0.7f)), i));
                            z = true;
                        }
                    }
                    this.ad = z;
                }
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        this.ad = false;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        int i = this.ab != null ? 1 : 0;
        accessibilityEvent.setItemCount(accessibilityEvent.getItemCount() - i);
        accessibilityEvent.setFromIndex(Math.max(accessibilityEvent.getFromIndex() - i, 0));
        accessibilityEvent.setToIndex(Math.max(accessibilityEvent.getToIndex() - i, 0));
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ad = false;
        a(attributeSet, 0);
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ad = false;
        a(attributeSet, i);
    }
}
