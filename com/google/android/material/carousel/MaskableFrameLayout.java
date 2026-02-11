package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import defpackage.eecd;
import defpackage.eegi;
import defpackage.eesi;
import defpackage.eesj;
import defpackage.eesu;
import defpackage.eesv;
import defpackage.eesx;
import defpackage.eesz;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class MaskableFrameLayout extends FrameLayout implements eegi, eesu {
    private float a;
    private final RectF b;
    private final Rect c;
    private eesj d;
    private final eesv e;
    private Boolean f;
    private View.OnHoverListener g;
    private boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MaskableFrameLayout(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eegi
    public final void a(RectF rectF) {
        RectF rectF2 = this.b;
        rectF2.set(rectF);
        eesv eesvVar = this.e;
        eesvVar.c = rectF2;
        eesvVar.c();
        eesvVar.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchDraw(Canvas canvas) {
        eesv eesvVar = this.e;
        if (eesvVar.d()) {
            Path path = eesvVar.d;
            if (!path.isEmpty()) {
                canvas.save();
                canvas.clipPath(path);
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesu
    public final void fx(eesj eesjVar) {
        eesj eesjVarE = eesjVar.e(new eesi() { // from class: eegj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eesi
            public final eeru a(eeru eeruVar) {
                return eeruVar instanceof eerr ? new eert(((eerr) eeruVar).a) : eeruVar;
            }
        });
        this.d = eesjVarE;
        eesv eesvVar = this.e;
        eesvVar.b = eesjVarE;
        eesvVar.c();
        eesvVar.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        RectF rectF = this.b;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f;
        if (bool != null) {
            this.e.b(this, bool.booleanValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        eesv eesvVar = this.e;
        this.f = Boolean.valueOf(eesvVar.a);
        eesvVar.b(this, true);
        super.onDetachedFromWindow();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.b;
        if (!rectF.isEmpty()) {
            if (action == 9 || action == 10) {
                if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                    if (this.h && this.g != null) {
                        motionEvent.setAction(10);
                        this.g.onHover(this, motionEvent);
                    }
                    this.h = false;
                    return false;
                }
            } else if (action == 7) {
                action = 7;
                if (!rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                }
            }
        }
        if (this.g != null) {
            if (!this.h && action == 7) {
                motionEvent.setAction(9);
                this.h = true;
                action = 7;
            }
            if (action == 7 || action == 9) {
                this.h = true;
            }
            this.g.onHover(this, motionEvent);
        }
        return super.onHoverEvent(motionEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Rect rect = this.c;
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (getX() > 0.0f) {
            rect.left = (int) (rect.left + this.b.left);
        }
        if (getY() > 0.0f) {
            rect.top = (int) (rect.top + this.b.top);
        }
        RectF rectF = this.b;
        rect.right = rect.left + Math.round(rectF.width());
        rect.bottom = rect.top + Math.round(rectF.height());
        accessibilityNodeInfo.setBoundsInScreen(rect);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        RectF rectF = this.b;
        if (rectF.isEmpty() || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.a;
        if (f == -1.0f || f == -1.0f) {
            return;
        }
        float fA = eecd.a(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.a);
        a(new RectF(fA, 0.0f, getWidth() - fA, getHeight()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF = this.b;
        if (rectF.isEmpty() || motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setOnHoverListener(View.OnHoverListener onHoverListener) {
        this.g = onHoverListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MaskableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet, int i) {
        eesv eesxVar;
        super(context, attributeSet, i);
        this.a = -1.0f;
        this.b = new RectF();
        this.c = new Rect();
        if (Build.VERSION.SDK_INT >= 33) {
            eesxVar = new eesz(this);
        } else {
            eesxVar = new eesx(this);
        }
        this.e = eesxVar;
        this.f = null;
        this.h = false;
        fx(new eesj(eesj.h(context, attributeSet, i, 0)));
    }
}
