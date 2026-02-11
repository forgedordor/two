package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.app.AlertController;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iv extends kb implements DialogInterface {
    public final AlertController a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected iv(Context context, int i) {
        super(context, a(context, i));
        this.a = new AlertController(getContext(), this, getWindow());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static int a(Context context, int i) {
        if ((i >>> 24) > 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Button b(int i) {
        AlertController alertController = this.a;
        if (i == -3) {
            return alertController.p;
        }
        if (i == -2) {
            return alertController.m;
        }
        if (i != -1) {
            return null;
        }
        return alertController.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListView d() {
        return this.a.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a2  */
    @Override // defpackage.kb, defpackage.abk, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onCreate(Bundle bundle) {
        int i;
        View viewFindViewById;
        ListAdapter listAdapter;
        int i2;
        View viewFindViewById2;
        super.onCreate(bundle);
        AlertController alertController = this.a;
        int i3 = alertController.C;
        alertController.b.setContentView(alertController.B);
        Window window = alertController.c;
        View viewFindViewById3 = window.findViewById(R.id.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(R.id.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(R.id.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(R.id.customPanel);
        View view = alertController.g;
        if (view == null) {
            int i4 = alertController.h;
            view = null;
        }
        boolean z = view != null;
        if (!z || !AlertController.c(view)) {
            window.setFlags(131072, 131072);
            if (z) {
                ((FrameLayout) window.findViewById(R.id.custom)).addView(view, new ViewGroup.LayoutParams(-1, -1));
                boolean z2 = alertController.i;
                if (alertController.f != null) {
                    ((ud) viewGroup.getLayoutParams()).weight = 0.0f;
                }
            } else {
                viewGroup.setVisibility(8);
            }
        }
        View viewFindViewById7 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupE = AlertController.e(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupE2 = AlertController.e(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupE3 = AlertController.e(viewFindViewById9, viewFindViewById6);
        alertController.s = (NestedScrollView) window.findViewById(R.id.scrollView);
        alertController.s.setFocusable(false);
        alertController.s.setNestedScrollingEnabled(false);
        alertController.x = (TextView) viewGroupE2.findViewById(android.R.id.message);
        TextView textView = alertController.x;
        if (textView != null) {
            CharSequence charSequence = alertController.e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.s.removeView(alertController.x);
                if (alertController.f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.s.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.s);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupE2.setVisibility(8);
                }
            }
        }
        alertController.j = (Button) viewGroupE3.findViewById(android.R.id.button1);
        Button button = alertController.j;
        View.OnClickListener onClickListener = alertController.J;
        button.setOnClickListener(onClickListener);
        if (TextUtils.isEmpty(alertController.k)) {
            alertController.j.setVisibility(8);
            i = 0;
        } else {
            alertController.j.setText(alertController.k);
            alertController.j.setVisibility(0);
            i = 1;
        }
        alertController.m = (Button) viewGroupE3.findViewById(android.R.id.button2);
        alertController.m.setOnClickListener(onClickListener);
        if (TextUtils.isEmpty(alertController.n)) {
            alertController.m.setVisibility(8);
        } else {
            alertController.m.setText(alertController.n);
            alertController.m.setVisibility(0);
            i |= 2;
        }
        alertController.p = (Button) viewGroupE3.findViewById(android.R.id.button3);
        alertController.p.setOnClickListener(onClickListener);
        if (TextUtils.isEmpty(alertController.q)) {
            alertController.p.setVisibility(8);
        } else {
            alertController.p.setText(alertController.q);
            alertController.p.setVisibility(0);
            i |= 4;
        }
        Context context = alertController.a;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data == 0) {
            if (i == 0) {
                viewGroupE3.setVisibility(8);
            }
        } else if (i == 1) {
            AlertController.d(alertController.j);
        } else if (i == 2) {
            AlertController.d(alertController.m);
        } else if (i == 4) {
            AlertController.d(alertController.p);
        }
        if (alertController.y != null) {
            viewGroupE.addView(alertController.y, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            alertController.v = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(alertController.d) || !alertController.H) {
                window.findViewById(R.id.title_template).setVisibility(8);
                alertController.v.setVisibility(8);
                viewGroupE.setVisibility(8);
            } else {
                alertController.w = (TextView) window.findViewById(R.id.alertTitle);
                alertController.w.setText(alertController.d);
                int i5 = alertController.t;
                if (i5 != 0) {
                    alertController.v.setImageResource(i5);
                } else {
                    Drawable drawable = alertController.u;
                    if (drawable != null) {
                        alertController.v.setImageDrawable(drawable);
                    } else {
                        alertController.w.setPadding(alertController.v.getPaddingLeft(), alertController.v.getPaddingTop(), alertController.v.getPaddingRight(), alertController.v.getPaddingBottom());
                        alertController.v.setVisibility(8);
                    }
                }
            }
        }
        boolean z3 = (viewGroup == null || viewGroup.getVisibility() == 8) ? false : true;
        int i6 = (viewGroupE == null || viewGroupE.getVisibility() == 8) ? 0 : 1;
        boolean z4 = (viewGroupE3 == null || viewGroupE3.getVisibility() == 8) ? false : true;
        if (!z4 && viewGroupE2 != null && (viewFindViewById2 = viewGroupE2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (i6 != 0) {
            NestedScrollView nestedScrollView = alertController.s;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (alertController.e == null && alertController.f == null) ? null : viewGroupE.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupE2 != null && (viewFindViewById = viewGroupE2.findViewById(R.id.textSpacerNoTitle)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = alertController.f;
        if (listView instanceof AlertController.RecycleListView) {
            if (!z4) {
                i2 = i6;
            } else if (i6 == 0) {
                i2 = 0;
            }
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) listView;
            recycleListView.setPadding(recycleListView.getPaddingLeft(), i2 != 0 ? recycleListView.getPaddingTop() : recycleListView.a, recycleListView.getPaddingRight(), z4 ? recycleListView.getPaddingBottom() : recycleListView.b);
        }
        if (!z3) {
            View view2 = alertController.f;
            if (view2 == null) {
                view2 = alertController.s;
            }
            if (view2 != null) {
                int i7 = true == z4 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                int[] iArr = ley.a;
                leo.b(view2, i6 | i7, 3);
                if (viewFindViewById11 != null) {
                    viewGroupE2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupE2.removeView(viewFindViewById12);
                }
            }
        }
        ListView listView2 = alertController.f;
        if (listView2 == null || (listAdapter = alertController.z) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i8 = alertController.A;
        if (i8 >= 0) {
            listView2.setItemChecked(i8, true);
            listView2.setSelection(i8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.a.s;
        if (nestedScrollView == null || !nestedScrollView.n(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.a.s;
        if (nestedScrollView == null || !nestedScrollView.n(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kb, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.a.a(charSequence);
    }
}
