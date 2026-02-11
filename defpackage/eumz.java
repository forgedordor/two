package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Property;
import android.util.Size;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eumz implements eund {
    public final eumy a;
    public final View b;
    public ekgb c;
    boolean d;
    public final View.OnLayoutChangeListener e;
    public final Comparator f;
    private final Rect g = new Rect();
    private final Rect h = new Rect();
    private ekgb i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eumz(View view) {
        int i = ekgb.d;
        ekgb ekgbVar = ekoe.a;
        this.c = ekgbVar;
        this.i = ekgbVar;
        this.d = true;
        this.e = new eumb(this);
        this.f = new eumc();
        Context context = view.getContext();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, (context.getResources().getConfiguration().uiMode & 48) == 16 ? R.style.Theme_TextClassifier_FloatingToolbar_Light : R.style.Theme_TextClassifier_FloatingToolbar);
        View rootView = view.getRootView();
        this.b = rootView;
        this.a = new eumy(contextThemeWrapper, rootView, new eumd(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static AnimatorSet a(View view, int i, Animator.AnimatorListener animatorListener) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(100L));
        animatorSet.setStartDelay(i);
        animatorSet.addListener(animatorListener);
        return animatorSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static View b(Context context, eunc euncVar, int i, boolean z) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.floating_popup_menu_button, (ViewGroup) null);
        if (euncVar != null) {
            h(viewInflate, euncVar, i, z);
        }
        return viewInflate;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void h(View view, eunc euncVar, int i, boolean z) {
        TextView textView = (TextView) view.findViewById(R.id.floating_toolbar_menu_item_text);
        textView.setEllipsize(null);
        if (TextUtils.isEmpty(euncVar.h())) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(euncVar.h());
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.floating_toolbar_menu_item_image);
        if (euncVar.e() == null || !z) {
            imageView.setVisibility(8);
            if (textView != null) {
                textView.setPaddingRelative(0, 0, 0, 0);
            }
        } else {
            imageView.setVisibility(0);
            imageView.setImageDrawable(euncVar.e());
            if (textView != null) {
                textView.setPaddingRelative(i, 0, 0, 0);
            }
        }
        CharSequence charSequenceG = euncVar.g();
        if (TextUtils.isEmpty(charSequenceG)) {
            view.setContentDescription(euncVar.h());
        } else {
            view.setContentDescription(charSequenceG);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eund
    public final void c() {
        f();
        this.a.d();
        this.d = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v17, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00e6 A[EDGE_INSN: B:101:0x00e6->B:29:0x00e6 BREAK  A[LOOP:1: B:21:0x00c3->B:105:0x00c3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() throws Resources.NotFoundException {
        ArrayList arrayList;
        Iterator<E> it;
        boolean zHasNext;
        int i;
        double d;
        ekgb ekgbVar = this.c;
        if (this.i == null || ekgbVar.size() != this.i.size()) {
            final eumy eumyVar = this.a;
            eumyVar.e();
            ekgb ekgbVar2 = this.c;
            eumyVar.c();
            eumyVar.H = null;
            eumyVar.I = null;
            eumyVar.N = false;
            ViewGroup viewGroup = eumyVar.g;
            viewGroup.removeAllViews();
            eumw eumwVar = eumyVar.h;
            ArrayAdapter arrayAdapter = (ArrayAdapter) eumwVar.getAdapter();
            arrayAdapter.clear();
            eumwVar.setAdapter((ListAdapter) arrayAdapter);
            eumyVar.f.removeAllViews();
            eumyVar.i();
            int iWidth = eumyVar.y.width();
            View view = eumyVar.b;
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.floating_toolbar_horizontal_margin);
            int iMin = Math.min(view.getResources().getDimensionPixelSize(R.dimen.floating_toolbar_preferred_width), iWidth - (dimensionPixelSize + dimensionPixelSize));
            ekgbVar2.getClass();
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            it = ekgbVar2.iterator();
            while (true) {
                zHasNext = it.hasNext();
                i = R.id.smartAction;
                if (zHasNext) {
                    break;
                }
                eunc euncVar = (eunc) it.next();
                if (euncVar.b() == R.id.smartAction || !euncVar.l()) {
                    arrayList.add(euncVar);
                } else {
                    arrayList2.add(euncVar);
                }
            }
            arrayList.addAll(arrayList2);
            viewGroup.removeAllViews();
            viewGroup.setPaddingRelative(0, 0, 0, 0);
            int i2 = 1;
            boolean z = true;
            int i3 = iMin;
            while (!arrayList.isEmpty()) {
                final eunc euncVar2 = (eunc) arrayList.get(0);
                if (!z && euncVar2.l()) {
                    break;
                }
                boolean z2 = (z && euncVar2.b() == i) ? i2 : 0;
                View viewB = b(eumyVar.a, euncVar2, eumyVar.C, z2);
                if (z2 == 0 && (viewB instanceof LinearLayout)) {
                    ((LinearLayout) viewB).setGravity(17);
                }
                if (z) {
                    d = 1.5d;
                    viewB.setPaddingRelative((int) (viewB.getPaddingStart() * 1.5d), viewB.getPaddingTop(), viewB.getPaddingEnd(), viewB.getPaddingBottom());
                } else {
                    d = 1.5d;
                }
                int i4 = arrayList.size() == i2 ? i2 : 0;
                if (i4 != 0) {
                    viewB.setPaddingRelative(viewB.getPaddingStart(), viewB.getPaddingTop(), (int) (viewB.getPaddingEnd() * d), viewB.getPaddingBottom());
                }
                viewB.measure(0, 0);
                int iMin2 = Math.min(viewB.getMeasuredWidth(), iMin);
                int width = i3 - eumyVar.G.getWidth();
                boolean z3 = i4 != 0 && iMin2 <= i3;
                if (iMin2 > width && !z3) {
                    break;
                }
                viewB.setTag(euncVar2);
                viewB.setOnClickListener(new View.OnClickListener() { // from class: eume
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        euncVar2.f().a();
                        eumy eumyVar2 = eumyVar;
                        if (eumyVar2.J) {
                            eumyVar2.K.run();
                        }
                    }
                });
                euncVar2.i();
                CharSequence charSequenceH = euncVar2.h();
                int[] iArr = ley.a;
                leq.c(viewB, charSequenceH);
                viewGroup.addView(viewB);
                ViewGroup.LayoutParams layoutParams = viewB.getLayoutParams();
                layoutParams.width = iMin2;
                viewB.setLayoutParams(layoutParams);
                i3 -= iMin2;
                arrayList.remove(0);
                z = false;
                i2 = 1;
                i = R.id.smartAction;
            }
            if (!arrayList.isEmpty()) {
                viewGroup.setPaddingRelative(0, 0, eumyVar.G.getWidth(), 0);
            }
            eumyVar.I = eumy.b(viewGroup);
            if (!arrayList.isEmpty()) {
                ArrayAdapter arrayAdapter2 = (ArrayAdapter) eumwVar.getAdapter();
                arrayAdapter2.clear();
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayAdapter2.add((eunc) arrayList.get(i5));
                }
                eumwVar.setAdapter((ListAdapter) arrayAdapter2);
                if (eumyVar.M) {
                    eumwVar.setY(0.0f);
                } else {
                    eumwVar.setY(eumyVar.G.getHeight());
                }
                int count = eumwVar.getAdapter().getCount();
                int iMax = 0;
                for (int i6 = 0; i6 < count; i6++) {
                    eunc euncVar3 = (eunc) eumwVar.getAdapter().getItem(i6);
                    eumx eumxVar = eumyVar.n;
                    View view2 = eumxVar.a;
                    h(view2, euncVar3, eumxVar.b, eumx.b(euncVar3));
                    view2.measure(0, 0);
                    iMax = Math.max(view2.getMeasuredWidth(), iMax);
                }
                eumyVar.H = new Size(Math.max(iMax, eumyVar.G.getWidth()), eumyVar.a(4));
                eumy.l(eumwVar, eumyVar.H);
            }
            eumyVar.o();
            this.i = this.c;
        } else {
            int size2 = ekgbVar.size();
            int i7 = 0;
            while (true) {
                if (i7 < size2) {
                    eunc euncVar4 = (eunc) ekgbVar.get(i7);
                    eunc euncVar5 = (eunc) this.i.get(i7);
                    if (euncVar4.b() != euncVar5.b() || !TextUtils.equals(euncVar4.h(), euncVar5.h()) || !Objects.equals(euncVar4.e(), euncVar5.e()) || euncVar4.a() != euncVar5.a()) {
                        break;
                    } else {
                        i7++;
                    }
                } else if (this.d) {
                    break;
                }
            }
            final eumy eumyVar2 = this.a;
            eumyVar2.e();
            ekgb ekgbVar22 = this.c;
            eumyVar2.c();
            eumyVar2.H = null;
            eumyVar2.I = null;
            eumyVar2.N = false;
            ViewGroup viewGroup2 = eumyVar2.g;
            viewGroup2.removeAllViews();
            eumw eumwVar2 = eumyVar2.h;
            ArrayAdapter arrayAdapter3 = (ArrayAdapter) eumwVar2.getAdapter();
            arrayAdapter3.clear();
            eumwVar2.setAdapter((ListAdapter) arrayAdapter3);
            eumyVar2.f.removeAllViews();
            eumyVar2.i();
            int iWidth2 = eumyVar2.y.width();
            View view3 = eumyVar2.b;
            int dimensionPixelSize2 = view3.getResources().getDimensionPixelSize(R.dimen.floating_toolbar_horizontal_margin);
            int iMin3 = Math.min(view3.getResources().getDimensionPixelSize(R.dimen.floating_toolbar_preferred_width), iWidth2 - (dimensionPixelSize2 + dimensionPixelSize2));
            ekgbVar22.getClass();
            arrayList = new ArrayList();
            ArrayList arrayList22 = new ArrayList();
            it = ekgbVar22.iterator();
            while (true) {
                zHasNext = it.hasNext();
                i = R.id.smartAction;
                if (zHasNext) {
                }
            }
            arrayList.addAll(arrayList22);
            viewGroup2.removeAllViews();
            viewGroup2.setPaddingRelative(0, 0, 0, 0);
            int i22 = 1;
            boolean z4 = true;
            int i32 = iMin3;
            while (!arrayList.isEmpty()) {
            }
            if (!arrayList.isEmpty()) {
            }
            eumyVar2.I = eumy.b(viewGroup2);
            if (!arrayList.isEmpty()) {
            }
            eumyVar2.o();
            this.i = this.c;
        }
        if (this.c.isEmpty()) {
            this.a.d();
        } else {
            eumy eumyVar3 = this.a;
            if (eumyVar3.s()) {
                Rect rect = this.h;
                Rect rect2 = this.g;
                if (!rect.equals(rect2) && eumyVar3.s()) {
                    eumyVar3.c();
                    eumyVar3.h(rect2);
                    eumyVar3.g();
                    PopupWindow popupWindow = eumyVar3.c;
                    Point point = eumyVar3.z;
                    popupWindow.update(point.x, point.y, popupWindow.getWidth(), popupWindow.getHeight());
                }
            } else {
                Rect rect3 = this.g;
                if (!eumyVar3.s()) {
                    eumyVar3.F = false;
                    eumyVar3.E = false;
                    eumyVar3.t.cancel();
                    eumyVar3.u.cancel();
                    eumyVar3.c();
                    eumyVar3.h(rect3);
                    eumyVar3.g();
                    PopupWindow popupWindow2 = eumyVar3.c;
                    View view4 = eumyVar3.b;
                    Point point2 = eumyVar3.z;
                    popupWindow2.showAtLocation(view4, 0, point2.x, point2.y);
                    eumyVar3.s.start();
                }
            }
        }
        this.d = false;
        this.h.set(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eund
    public final void e(Rect rect) {
        this.g.set(rect);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        this.b.removeOnLayoutChangeListener(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eund
    public final void g() throws Resources.NotFoundException {
        if (this.a.s()) {
            d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eund
    public final boolean i() {
        return this.a.s();
    }
}
