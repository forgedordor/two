package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eeem implements eemm {
    final /* synthetic */ boolean a;
    final /* synthetic */ BottomSheetBehavior b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeem(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.a = z;
        this.b = bottomSheetBehavior;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    @Override // defpackage.eemm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, lgt lgtVar, eemn eemnVar) {
        boolean z;
        kzc kzcVarF = lgtVar.f(519);
        int i = kzcVarF.c;
        kzc kzcVarF2 = lgtVar.f(32);
        BottomSheetBehavior bottomSheetBehavior = this.b;
        bottomSheetBehavior.n = i;
        boolean zK = eemo.k(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.g) {
            int iA = lgtVar.a();
            bottomSheetBehavior.m = iA;
            paddingBottom = eemnVar.d + iA;
        }
        if (bottomSheetBehavior.h) {
            paddingLeft = kzcVarF.b + (zK ? eemnVar.c : eemnVar.a);
        }
        if (bottomSheetBehavior.i) {
            paddingRight = (zK ? eemnVar.a : eemnVar.c) + kzcVarF.d;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z2 = true;
        boolean z3 = false;
        if (bottomSheetBehavior.j) {
            int i2 = marginLayoutParams.leftMargin;
            int i3 = kzcVarF.b;
            if (i2 != i3) {
                marginLayoutParams.leftMargin = i3;
                z3 = true;
            }
        }
        if (bottomSheetBehavior.k) {
            int i4 = marginLayoutParams.rightMargin;
            int i5 = kzcVarF.d;
            if (i4 != i5) {
                marginLayoutParams.rightMargin = i5;
            } else {
                z2 = z3;
            }
        }
        if (!bottomSheetBehavior.l || marginLayoutParams.topMargin == i) {
            if (z2) {
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            z = this.a;
            if (z) {
                bottomSheetBehavior.f = kzcVarF2.e;
            }
            if (!bottomSheetBehavior.g || z) {
                bottomSheetBehavior.L();
            }
            return;
        }
        marginLayoutParams.topMargin = i;
        view.setLayoutParams(marginLayoutParams);
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        z = this.a;
        if (z) {
        }
        if (bottomSheetBehavior.g) {
        }
        bottomSheetBehavior.L();
    }
}
