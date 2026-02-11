package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtle extends lji {
    public final dtli f;
    private final View g;
    private final Rect h;
    private final String i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtle(dtli dtliVar, View view) {
        super(dtliVar);
        this.h = new Rect();
        this.f = dtliVar;
        this.g = view;
        this.i = dtliVar.getResources().getString(R.string.libraries_material_featurehighlight_dismiss);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lji
    protected final void k(List list) {
        int i = dtli.J;
        dtkj dtkjVar = this.f.g;
        if (dtkjVar.A()) {
            list.add(1);
        }
        if (dtkjVar.y()) {
            list.add(2);
        }
        if (dtkjVar.z()) {
            list.add(3);
        }
        list.add(4);
        list.add(5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lji
    protected final void l(int i, AccessibilityEvent accessibilityEvent) {
        if (i == 1) {
            dtli dtliVar = this.f;
            int i2 = dtli.J;
            accessibilityEvent.setContentDescription(dtliVar.g.g());
            return;
        }
        if (i == 2) {
            dtli dtliVar2 = this.f;
            int i3 = dtli.J;
            accessibilityEvent.setContentDescription(dtliVar2.g.e());
        } else if (i == 3) {
            dtli dtliVar3 = this.f;
            int i4 = dtli.J;
            accessibilityEvent.setContentDescription(dtliVar3.g.f());
        } else if (i == 4) {
            View view = this.g;
            accessibilityEvent.setContentDescription(view.getContentDescription());
            accessibilityEvent.setClassName(view.getAccessibilityClassName());
        } else if (i == 5) {
            accessibilityEvent.setContentDescription(this.i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    @Override // defpackage.lji
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void n(int i, lhg lhgVar) {
        if (i == 1) {
            Rect rect = this.h;
            dtli dtliVar = this.f;
            int i2 = dtli.J;
            rect.set(dtliVar.b);
            lhgVar.S(dtliVar.g.g());
            lhgVar.s("android.widget.TextView");
        } else if (i == 2) {
            Rect rect2 = this.h;
            dtli dtliVar2 = this.f;
            int i3 = dtli.J;
            rect2.set(dtliVar2.c);
            lhgVar.S(dtliVar2.g.e());
            lhgVar.s("android.widget.TextView");
        } else if (i != 3) {
            if (i == 4) {
                Rect rect3 = this.h;
                dtli dtliVar3 = this.f;
                int i4 = dtli.J;
                rect3.set(dtliVar3.a);
                View view = this.g;
                if (view instanceof TextView) {
                    CharSequence text = ((TextView) view).getText();
                    lhgVar.S(text);
                    if (text == null || text.length() == 0) {
                        CharSequence contentDescription = view.getContentDescription();
                        lhgVar.w(contentDescription != null ? contentDescription : "");
                    }
                    lhgVar.s(view.getAccessibilityClassName());
                    lhgVar.t(view.isClickable());
                    lhgVar.h(16);
                }
            } else if (i != 5) {
                this.h.setEmpty();
                lhgVar.w("");
            } else {
                Rect rect4 = this.h;
                dtli dtliVar4 = this.f;
                rect4.set(0, 0, dtliVar4.getWidth(), dtliVar4.getHeight());
                lhgVar.w(this.i);
                lhgVar.h(16);
            }
        } else {
            Rect rect5 = this.h;
            dtli dtliVar5 = this.f;
            int i5 = dtli.J;
            rect5.set(dtliVar5.d);
            lhgVar.S(dtliVar5.g.f());
            lhgVar.s("android.widget.Button");
            lhgVar.h(16);
        }
        lhgVar.o(this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r4 == 3) goto L14;
     */
    @Override // defpackage.lji
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(int i, int i2) {
        int i3 = 0;
        if (i2 == 16) {
            if (i == 4) {
                dtli dtliVar = this.f;
                int i4 = dtli.J;
                dtliVar.e();
                return true;
            }
            if (i == 5) {
                if (i != 5) {
                }
                dtli dtliVar2 = this.f;
                int i5 = dtli.J;
                dtliVar2.d(i3);
                return true;
            }
            i3 = 3;
            dtli dtliVar22 = this.f;
            int i52 = dtli.J;
            dtliVar22.d(i3);
            return true;
        }
        return false;
    }
}
