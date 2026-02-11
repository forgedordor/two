package defpackage;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.google.android.apps.messaging.R;
import java.lang.ref.WeakReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsrv {
    public dsrt a;
    public dsru b;
    private final ViewTreeObserver.OnPreDrawListener c;
    private final View d;
    private WeakReference e;
    private dsrr f;
    private dsrr g;
    private boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsrv(View view) {
        view.getClass();
        this.d = view;
        this.f = new dsrr();
        this.g = new dsrr();
        this.c = new dsrs(this);
        this.h = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final View c() {
        WeakReference weakReference = this.e;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        Rect rect;
        View view;
        boolean z;
        View viewC = c();
        if (viewC == null) {
            return;
        }
        dsrr dsrrVar = this.f;
        this.f = this.g;
        KeyEvent.Callback callback = this.d;
        dsrrVar.getClass();
        dsrrVar.a();
        if (callback instanceof ViewParent) {
            ViewParent viewParent = (ViewParent) callback;
            View view2 = viewC;
            while (view2 != null) {
                if (view2 != viewParent) {
                    if (!(view2.getParent() instanceof View)) {
                        break;
                    }
                    Object parent = view2.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    } else {
                        view2 = (View) parent;
                    }
                } else {
                    rect = dsrrVar.a;
                    rect.set(0, 0, viewC.getWidth(), viewC.getHeight());
                    view = viewC;
                    z = false;
                    while (view != callback && view != null) {
                        View view3 = (View) view.getParent();
                        int left = (view.getLeft() + ((int) view.getTranslationX())) - view3.getScrollX();
                        int top = (view.getTop() + ((int) view.getTranslationY())) - view3.getScrollY();
                        rect.offset(left, top);
                        if (!z) {
                            int width = view3.getWidth();
                            int height = view3.getHeight();
                            Rect rect2 = dsrrVar.b;
                            rect2.left = Math.max(rect2.left + left, 0);
                            rect2.top = Math.max(rect2.top + top, 0);
                            rect2.right = Math.min(rect2.right + left, width);
                            rect2.bottom = Math.min(rect2.bottom + top, height);
                            Object tag = view3.getTag(R.id.growthkit_view_position_clip_supplier_tag);
                            if (tag instanceof dsrq) {
                                Rect rect3 = (Rect) ((dsrq) tag).get();
                                rect2.left = Math.max(rect2.left, rect3.left);
                                rect2.top = Math.max(rect2.top, rect3.top);
                                rect2.right = Math.min(rect2.right, rect3.right);
                                rect2.bottom = Math.min(rect2.bottom, rect3.bottom);
                            }
                        }
                        z = true;
                        view = view3;
                    }
                    break;
                }
            }
        } else if (viewC == callback) {
            rect = dsrrVar.a;
            rect.set(0, 0, viewC.getWidth(), viewC.getHeight());
            view = viewC;
            z = false;
            while (view != callback) {
                View view32 = (View) view.getParent();
                int left2 = (view.getLeft() + ((int) view.getTranslationX())) - view32.getScrollX();
                int top2 = (view.getTop() + ((int) view.getTranslationY())) - view32.getScrollY();
                rect.offset(left2, top2);
                if (!z) {
                }
                z = true;
                view = view32;
            }
        }
        this.g = dsrrVar;
        if (this.b != null) {
            dsrr dsrrVar2 = this.f;
            boolean zB = dsrrVar.b();
            boolean zB2 = dsrrVar2.b();
            if (((zB || zB2) && !dsrrVar.equals(dsrrVar2)) || !viewC.isShown()) {
                this.b.b(this.g);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(View view) {
        if (view == c()) {
            a();
            return;
        }
        this.e = new WeakReference(view);
        dsrt dsrtVar = this.a;
        if (dsrtVar != null && view == null) {
            ((dsrm) dsrtVar).a();
        }
        ViewTreeObserver viewTreeObserver = this.d.getViewTreeObserver();
        if (view != null && !this.h) {
            viewTreeObserver.addOnPreDrawListener(this.c);
            this.h = true;
        }
        if (view == null && this.h) {
            viewTreeObserver.removeOnPreDrawListener(this.c);
            this.h = false;
        }
        if (view != null) {
            a();
            return;
        }
        if (this.g.b()) {
            this.g.a();
            dsru dsruVar = this.b;
            if (dsruVar != null) {
                dsruVar.b(this.g);
            }
        }
    }
}
