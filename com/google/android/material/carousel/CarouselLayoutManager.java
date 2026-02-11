package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.R;
import com.google.android.material.carousel.CarouselLayoutManager;
import defpackage.a;
import defpackage.eecd;
import defpackage.eefr;
import defpackage.eefs;
import defpackage.eefv;
import defpackage.eefw;
import defpackage.eefx;
import defpackage.eefy;
import defpackage.eefz;
import defpackage.eega;
import defpackage.eegb;
import defpackage.eegc;
import defpackage.eegd;
import defpackage.eege;
import defpackage.eegf;
import defpackage.eegg;
import defpackage.eegh;
import defpackage.eegi;
import defpackage.eegk;
import defpackage.eegl;
import defpackage.kzz;
import defpackage.ma;
import defpackage.wb;
import defpackage.wc;
import defpackage.wj;
import defpackage.wq;
import defpackage.ws;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class CarouselLayoutManager extends wb implements eefs, wq {
    int a;
    int b;
    int c;
    public eegh d;
    private final eefx e;
    private eegc f;
    private eegg g;
    private int h;
    private Map i;
    private eegb j;
    private final View.OnLayoutChangeListener k;
    private int l;
    private int m;
    private int n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CarouselLayoutManager() {
        eegk eegkVar = new eegk();
        this.e = new eefx();
        this.h = 0;
        this.k = new View.OnLayoutChangeListener() { // from class: eefu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                final CarouselLayoutManager carouselLayoutManager = this.a;
                view.post(new Runnable() { // from class: eeft
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        carouselLayoutManager.I();
                    }
                });
            }
        };
        this.m = -1;
        this.n = 0;
        J(eegkVar);
        K(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float M(float f, float f2) {
        return L() ? f - f2 : f + f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float N(float f, float f2) {
        return L() ? f + f2 : f - f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float O(float f, eefy eefyVar) {
        eegf eegfVar = eefyVar.b;
        eegf eegfVar2 = eefyVar.a;
        float f2 = eegfVar2.b;
        float f3 = eegfVar.b;
        float f4 = eegfVar2.a;
        float f5 = eegfVar.a;
        float fA = eecd.a(f2, f3, f4, f5, f);
        return (eegfVar == this.g.b() || eegfVar2 == this.g.d()) ? fA + ((f - f5) * (1.0f - eegfVar.c)) : fA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float R(int i) {
        return M(ab() - this.a, this.g.a * i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float S(View view) {
        RecyclerView.P(view, new Rect());
        return g() ? r0.centerX() : r0.centerY();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int V(int i, int i2, int i3, int i4) {
        int i5 = i2 + i;
        return i5 < i3 ? i3 - i2 : i5 > i4 ? i4 - i2 : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int W() {
        return g() ? this.H : this.I;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ab() {
        return this.j.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ac(int i, eegg eeggVar) {
        float f = i;
        if (!L()) {
            float f2 = eeggVar.a;
            return (int) (((f * f2) - eeggVar.a().a) + (f2 / 2.0f));
        }
        float fW = W() - eeggVar.c().a;
        float f3 = eeggVar.a;
        return (int) ((fW - (f * f3)) - (f3 / 2.0f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ad(int i, eegg eeggVar) {
        int i2 = Alert.DURATION_SHOW_INDEFINITELY;
        for (eegf eegfVar : eeggVar.c.subList(eeggVar.d, eeggVar.e + 1)) {
            float f = eeggVar.a;
            float f2 = (i * f) + (f / 2.0f);
            int iW = (L() ? (int) ((W() - eegfVar.a) - f2) : (int) (f2 - eegfVar.a)) - this.a;
            if (Math.abs(i2) > Math.abs(iW)) {
                i2 = iW;
            }
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ah(int i, wj wjVar, ws wsVar) {
        if (as() != 0 && i != 0) {
            if (this.d == null) {
                bH(wjVar);
            }
            if (au() > an(this.d).b) {
                int i2 = this.a;
                int iV = V(i, i2, this.b, this.c);
                this.a = i2 + iV;
                bJ(this.d);
                float f = this.g.a / 2.0f;
                float fR = R(bu(aE(0)));
                Rect rect = new Rect();
                float f2 = L() ? this.g.c().b : this.g.a().b;
                float f3 = Float.MAX_VALUE;
                for (int i3 = 0; i3 < as(); i3++) {
                    View viewAE = aE(i3);
                    float fM = M(fR, f);
                    eefy eefyVarAj = aj(this.g.c, fM, false);
                    float fO = O(fM, eefyVarAj);
                    RecyclerView.P(viewAE, rect);
                    bI(viewAE, fM, eefyVarAj);
                    this.j.j(viewAE, rect, f, fO);
                    float fAbs = Math.abs(f2 - fO);
                    if (viewAE != null && fAbs < f3) {
                        this.m = bu(viewAE);
                        f3 = fAbs;
                    }
                    fR = M(fR, this.g.a);
                }
                bG(wjVar, wsVar);
                return iV;
            }
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static eefy aj(List list, float f, boolean z) {
        float f2 = -3.4028235E38f;
        float f3 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            eegf eegfVar = (eegf) list.get(i5);
            float f6 = z ? eegfVar.b : eegfVar.a;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f3) {
                i = i5;
                f3 = fAbs;
            }
            if (f6 > f && fAbs <= f4) {
                i2 = i5;
                f4 = fAbs;
            }
            if (f6 <= f5) {
                f5 = f6;
            }
            if (f6 <= f5) {
                i3 = i5;
            }
            if (f6 > f2) {
                f2 = f6;
            }
            if (f6 > f2) {
                i4 = i5;
            }
        }
        if (i == -1) {
            i = i3;
        }
        if (i2 == -1) {
            i2 = i4;
        }
        return new eefy((eegf) list.get(i), (eegf) list.get(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eegg an(eegh eeghVar) {
        return L() ? eeghVar.a() : eeghVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eegg ao(int i) {
        eegg eeggVar;
        Map map = this.i;
        return (map == null || (eeggVar = (eegg) map.get(Integer.valueOf(kzz.b(i, 0, Math.max(0, au() + (-1)))))) == null) ? this.d.a : eeggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ap(View view, int i, eefw eefwVar) {
        float f = this.g.a / 2.0f;
        aJ(view, i);
        by(view);
        eegb eegbVar = this.j;
        float f2 = eefwVar.c;
        eegbVar.h(view, (int) (f2 - f), (int) (f2 + f));
        bI(view, eefwVar.b, eefwVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bD(wj wjVar, int i, int i2) {
        if (i < 0 || i >= au()) {
            return;
        }
        float fR = R(i);
        View viewC = wjVar.c(i);
        by(viewC);
        float fM = M(fR, this.g.a / 2.0f);
        eefy eefyVarAj = aj(this.g.c, fM, false);
        eefw eefwVar = new eefw(viewC, fM, O(fM, eefyVarAj), eefyVarAj);
        ap(eefwVar.a, i2, eefwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bE(wj wjVar, ws wsVar, int i) {
        float fR = R(i);
        while (i < wsVar.a()) {
            float fM = M(fR, this.g.a / 2.0f);
            eefy eefyVarAj = aj(this.g.c, fM, false);
            float fO = O(fM, eefyVarAj);
            if (bL(fO, eefyVarAj)) {
                return;
            }
            fR = M(fR, this.g.a);
            if (!bM(fO, eefyVarAj)) {
                View viewC = wjVar.c(i);
                ap(viewC, -1, new eefw(viewC, fM, fO, eefyVarAj));
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bF(wj wjVar, int i) {
        float fR = R(i);
        while (i >= 0) {
            float fM = M(fR, this.g.a / 2.0f);
            eefy eefyVarAj = aj(this.g.c, fM, false);
            float fO = O(fM, eefyVarAj);
            if (bM(fO, eefyVarAj)) {
                return;
            }
            fR = N(fR, this.g.a);
            if (!bL(fO, eefyVarAj)) {
                View viewC = wjVar.c(i);
                ap(viewC, 0, new eefw(viewC, fM, fO, eefyVarAj));
            }
            i--;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bG(wj wjVar, ws wsVar) {
        while (as() > 0) {
            View viewAE = aE(0);
            float fS = S(viewAE);
            if (!bM(fS, aj(this.g.c, fS, true))) {
                break;
            } else {
                aY(viewAE, wjVar);
            }
        }
        while (as() - 1 >= 0) {
            View viewAE2 = aE(as() - 1);
            float fS2 = S(viewAE2);
            if (!bL(fS2, aj(this.g.c, fS2, true))) {
                break;
            } else {
                aY(viewAE2, wjVar);
            }
        }
        if (as() == 0) {
            bF(wjVar, this.h - 1);
            bE(wjVar, wsVar, this.h);
        } else {
            int iBu = bu(aE(0));
            int iBu2 = bu(aE(as() - 1));
            bF(wjVar, iBu - 1);
            bE(wjVar, wsVar, iBu2 + 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0111 A[PHI: r2
      0x0111: PHI (r2v46 int A[IMMUTABLE_TYPE]) = (r2v7 int), (r2v50 int) binds: [B:41:0x010f, B:39:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void bH(wj wjVar) {
        eegg eeggVarB;
        int i;
        int i2;
        int iAB;
        List list;
        int i3;
        int i4;
        int i5;
        int i6;
        eegf eegfVar;
        eegf eegfVar2;
        int i7;
        int i8;
        float f;
        boolean z;
        float f2;
        float f3;
        View viewC = wjVar.c(0);
        by(viewC);
        eegc eegcVar = this.f;
        int iB = b();
        if (g()) {
            iB = c();
        }
        wc wcVar = (wc) viewC.getLayoutParams();
        int i9 = wcVar.topMargin + wcVar.bottomMargin;
        float measuredHeight = viewC.getMeasuredHeight();
        if (g()) {
            i9 = wcVar.leftMargin + wcVar.rightMargin;
            measuredHeight = viewC.getMeasuredWidth();
        }
        float f4 = i9;
        float f5 = eegcVar.a + f4;
        float f6 = iB;
        float fMax = Math.max(eegcVar.b + f4, f5);
        float fMin = Math.min(measuredHeight + f4, f6);
        float fA = kzz.a((measuredHeight / 3.0f) + f4, f5 + f4, fMax + f4);
        float f7 = fMin + fA;
        float f8 = f5 + f5;
        int[] iArrB = eegk.c;
        if (f6 <= f8) {
            iArrB = new int[]{0};
        }
        int[] iArrB2 = eegk.d;
        if (a() == 1) {
            iArrB = eegk.b(iArrB);
            iArrB2 = eegk.b(iArrB2);
        }
        float f9 = f7 / 2.0f;
        int iMax = (int) Math.max(1.0d, Math.floor(((f6 - (eegd.e(iArrB2) * f9)) - (eegd.e(iArrB) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f6 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = iCeil - i11;
        }
        eefr eefrVarB = eefr.b(f6, fA, f5, fMax, iArrB, f9, iArrB2, fMin, iArr);
        ((eegk) eegcVar).e = eefrVarB.a();
        int iA = eefrVarB.a() - au();
        boolean z2 = iA > 0 && (eefrVarB.c > 0 || eefrVarB.d > 1);
        while (iA > 0) {
            int i12 = eefrVarB.c;
            if (i12 > 0) {
                eefrVarB.c = i12 - 1;
            } else {
                int i13 = eefrVarB.d;
                if (i13 > 1) {
                    eefrVarB.d = i13 - 1;
                }
            }
            iA--;
        }
        int i14 = eefrVarB.d;
        if (i14 != 0) {
            if (z2) {
                eefrVarB = eefr.b(f6, fA, f5, fMax, new int[]{eefrVarB.c}, f9, new int[]{i14}, fMin, new int[]{eefrVarB.g});
            }
        } else if (eefrVarB.c != 0 || f6 <= f8) {
            i14 = 0;
            if (z2) {
            }
        } else {
            eefrVarB.c = 1;
            i14 = 0;
            eefrVarB = eefr.b(f6, fA, f5, fMax, new int[]{eefrVarB.c}, f9, new int[]{i14}, fMin, new int[]{eefrVarB.g});
        }
        Context context = viewC.getContext();
        if (a() == 1) {
            float fMin2 = Math.min(eegd.c(context) + f4, eefrVarB.f);
            float f10 = fMin2 / 2.0f;
            float f11 = eefrVarB.b;
            float fB = eegd.b(0.0f, f11, eefrVarB.c);
            float fD = eegd.d(0.0f, eegd.a(fB, f11, (int) Math.floor(r10 / 2.0f)), eefrVarB.b, eefrVarB.c);
            float f12 = eefrVarB.e;
            float fB2 = eegd.b(fD, f12, eefrVarB.d);
            float fD2 = eegd.d(fD, eegd.a(fB2, f12, (int) Math.floor(r12 / 2.0f)), eefrVarB.e, eefrVarB.d);
            float f13 = eefrVarB.f;
            int i15 = eefrVarB.g;
            float fB3 = eegd.b(fD2, f13, i15);
            float fD3 = eegd.d(fD2, eegd.a(fB3, f13, i15), eefrVarB.f, i15);
            float f14 = eefrVarB.e;
            float fB4 = eegd.b(fD3, f14, eefrVarB.d);
            float fA2 = eegd.a(fB4, f14, (int) Math.ceil(r15 / 2.0f));
            float f15 = eefrVarB.e;
            float fD4 = eegd.d(fD3, fA2, f15, eefrVarB.d);
            float f16 = eefrVarB.b;
            float fB5 = eegd.b(fD4, f16, eefrVarB.c);
            float f17 = eefrVarB.f;
            float fA3 = eegc.a(fMin2, f17, f4);
            float fA4 = eegc.a(f16, f17, f4);
            float fA5 = eegc.a(f15, f17, f4);
            eege eegeVarA = new eege(f17, iB).a(-f10, fA3, fMin2);
            if (eefrVarB.c > 0) {
                f2 = fMin2;
                f3 = f10;
                eegeVarA.e(fB, fA4, eefrVarB.b, (int) Math.floor(r8 / 2.0f));
            } else {
                f2 = fMin2;
                f3 = f10;
            }
            if (eefrVarB.d > 0) {
                eegeVarA.e(fB2, fA5, eefrVarB.e, (int) Math.floor(r2 / 2.0f));
            }
            eegeVarA.f(fB3, 0.0f, eefrVarB.f, i15, true);
            if (eefrVarB.d > 0) {
                eegeVarA.e(fB4, fA5, eefrVarB.e, (int) Math.ceil(r3 / 2.0f));
            }
            if (eefrVarB.c > 0) {
                eegeVarA.e(fB5, fA4, eefrVarB.b, (int) Math.ceil(r3 / 2.0f));
            }
            eegeVarA.a(f6 + f3, fA3, f2);
            eeggVarB = eegeVarA.b();
        } else {
            float fMin3 = Math.min(eegd.c(context) + f4, eefrVarB.f);
            float f18 = fMin3 / 2.0f;
            float f19 = eefrVarB.f;
            int i16 = eefrVarB.g;
            float fB6 = eegd.b(0.0f, f19, i16);
            float fA6 = eegd.a(fB6, f19, i16);
            float f20 = eefrVarB.f;
            float fD5 = eegd.d(0.0f, fA6, f20, i16);
            float f21 = eefrVarB.e;
            int i17 = eefrVarB.d;
            float fB7 = eegd.b(fD5, f21, i17);
            float fD6 = eegd.d(fD5, fB7, f21, i17);
            float f22 = eefrVarB.b;
            float fB8 = eegd.b(fD6, f22, eefrVarB.c);
            float fA7 = eegc.a(fMin3, f20, f4);
            float fA8 = eegc.a(f22, f20, f4);
            float fA9 = eegc.a(f21, f20, f4);
            eege eegeVarA2 = new eege(f20, iB).a(-f18, fA7, fMin3);
            eegeVarA2.f(fB6, 0.0f, eefrVarB.f, i16, true);
            if (eefrVarB.d > 0) {
                eegeVarA2.c(fB7, fA9, eefrVarB.e, false);
            }
            int i18 = eefrVarB.c;
            if (i18 > 0) {
                eegeVarA2.e(fB8, fA8, eefrVarB.b, i18);
            }
            eegeVarA2.a(f6 + f18, fA7, fMin3);
            eeggVarB = eegeVarA2.b();
        }
        int i19 = -1;
        if (L()) {
            int iW = W();
            eege eegeVar = new eege(eeggVarB.a, iW);
            float f23 = iW - eeggVarB.d().b;
            float f24 = eeggVarB.d().d / 2.0f;
            List list2 = eeggVarB.c;
            float f25 = f23 - f24;
            for (int size = list2.size() - 1; size >= 0; size--) {
                eegf eegfVar3 = (eegf) list2.get(size);
                float f26 = eegfVar3.d;
                float f27 = (f26 / 2.0f) + f25;
                if (size < eeggVarB.d || size > eeggVarB.e) {
                    f = f27;
                    z = false;
                } else {
                    f = f27;
                    z = true;
                }
                eegeVar.h(f, eegfVar3.c, f26, z, eegfVar3.e);
                f25 += f26;
            }
            eeggVarB = eegeVar.b();
        }
        if (as() > 0) {
            wc wcVar2 = (wc) aE(0).getLayoutParams();
            if (this.j.b == 0) {
                i7 = wcVar2.leftMargin;
                i8 = wcVar2.rightMargin;
            } else {
                i7 = wcVar2.topMargin;
                i8 = wcVar2.bottomMargin;
            }
            i = i8 + i7;
        } else {
            i = 0;
        }
        if (bj()) {
            iAB = 0;
            i2 = 1;
        } else {
            i2 = 1;
            iAB = k() == 1 ? aB() : az();
        }
        int iAy = bj() ? 0 : k() == i2 ? ay() : aA();
        ArrayList arrayList = new ArrayList();
        arrayList.add(eeggVarB);
        int i20 = 0;
        while (true) {
            list = eeggVarB.c;
            if (i20 >= list.size()) {
                i20 = -1;
                break;
            } else if (!((eegf) list.get(i20)).e) {
                break;
            } else {
                i20++;
            }
        }
        int iC = g() ? c() : b();
        float f28 = i;
        float f29 = iAB;
        if (eeggVarB.a().b - (eeggVarB.a().d / 2.0f) >= 0.0f) {
            eegf eegfVarA = eeggVarB.a();
            int i21 = 0;
            while (true) {
                if (i21 >= list.size()) {
                    eegfVar2 = null;
                    break;
                }
                eegfVar2 = (eegf) list.get(i21);
                if (!eegfVar2.e) {
                    break;
                } else {
                    i21++;
                }
            }
            if (eegfVarA == eegfVar2) {
                i5 = -1;
                if (f29 > 0.0f) {
                    arrayList.add(eegh.f(eeggVarB, f29, iC, true, f28));
                }
            } else if (i20 != -1) {
                int i22 = eeggVarB.d;
                float f30 = eeggVarB.b().b - (eeggVarB.b().d / 2.0f);
                int i23 = i22 - i20;
                if (i23 > 0 || eeggVarB.a().f <= 0.0f) {
                    int i24 = 0;
                    float f31 = 0.0f;
                    while (i24 < i23) {
                        eegg eeggVar = (eegg) arrayList.get(arrayList.size() - 1);
                        int i25 = i19;
                        int i26 = i20 + i24;
                        int size2 = list.size() - 1;
                        float f32 = f31 + ((eegf) list.get(i26)).f;
                        int i27 = i26 - 1;
                        if (i27 >= 0) {
                            float f33 = ((eegf) list.get(i27)).c;
                            int size3 = eeggVar.e;
                            i3 = i20;
                            while (true) {
                                List list3 = eeggVar.c;
                                i4 = iC;
                                if (size3 >= list3.size()) {
                                    size3 = list3.size() - 1;
                                    break;
                                } else {
                                    if (f33 == ((eegf) list3.get(size3)).c) {
                                        break;
                                    }
                                    size3++;
                                    iC = i4;
                                }
                            }
                            size2 = size3 - 1;
                        } else {
                            i3 = i20;
                            i4 = iC;
                        }
                        int i28 = i3;
                        eegg eeggVarD = eegh.d(eeggVar, i28, size2, f30 + f32, (i22 - i24) - 1, (eeggVarB.e - i24) - 1, i4);
                        iC = i4;
                        if (i24 == i23 - 1 && f29 > 0.0f) {
                            eeggVarD = eegh.f(eeggVarD, f29, iC, true, f28);
                        }
                        arrayList.add(eeggVarD);
                        i24++;
                        i20 = i28;
                        i19 = i25;
                        f31 = f32;
                    }
                } else {
                    arrayList.add(eegh.e(eeggVarB, f30 + eeggVarB.a().f + f29, iC));
                }
                i5 = i19;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(eeggVarB);
        int size4 = list.size() - 1;
        while (true) {
            if (size4 < 0) {
                size4 = i5;
                break;
            } else if (!((eegf) list.get(size4)).e) {
                break;
            } else {
                size4--;
            }
        }
        int iC2 = g() ? c() : b();
        int iB2 = b();
        if (g()) {
            iB2 = c();
        }
        float f34 = iAy;
        if (eeggVarB.c().b + (eeggVarB.c().d / 2.0f) <= iB2) {
            eegf eegfVarC = eeggVarB.c();
            int size5 = list.size() - 1;
            while (true) {
                if (size5 < 0) {
                    eegfVar = null;
                    break;
                }
                eegfVar = (eegf) list.get(size5);
                if (!eegfVar.e) {
                    break;
                } else {
                    size5--;
                }
            }
            if (eegfVarC == eegfVar) {
                if (f34 > 0.0f) {
                    arrayList2.add(eegh.f(eeggVarB, f34, iC2, false, f28));
                }
            } else if (size4 != i5) {
                int i29 = eeggVarB.e;
                float f35 = eeggVarB.b().b - (eeggVarB.b().d / 2.0f);
                int i30 = size4 - i29;
                if (i30 > 0 || eeggVarB.c().f <= 0.0f) {
                    int i31 = 0;
                    float f36 = 0.0f;
                    while (i31 < i30) {
                        eegg eeggVar2 = (eegg) arrayList2.get(arrayList2.size() - 1);
                        int i32 = size4;
                        int i33 = i32 - i31;
                        f36 += ((eegf) list.get(i33)).f;
                        int i34 = i33 + 1;
                        int i35 = iC2;
                        if (i34 < list.size()) {
                            float f37 = ((eegf) list.get(i34)).c;
                            int i36 = eeggVar2.d - 1;
                            while (true) {
                                if (i36 < 0) {
                                    i36 = 0;
                                    break;
                                }
                                float f38 = f37;
                                if (f38 == ((eegf) eeggVar2.c.get(i36)).c) {
                                    break;
                                }
                                i36--;
                                f37 = f38;
                            }
                            i6 = i36 + 1;
                        } else {
                            i6 = 0;
                        }
                        eegg eeggVarD2 = eegh.d(eeggVar2, i32, i6, f35 - f36, eeggVarB.d + i31 + 1, i29 + i31 + 1, i35);
                        iC2 = i35;
                        if (i31 == i30 - 1 && f34 > 0.0f) {
                            eeggVarD2 = eegh.f(eeggVarD2, f34, iC2, false, f28);
                        }
                        arrayList2.add(eeggVarD2);
                        i31++;
                        size4 = i32;
                    }
                } else {
                    arrayList2.add(eegh.e(eeggVarB, (f35 - eeggVarB.c().f) - f34, iC2));
                }
            }
        }
        this.d = new eegh(eeggVarB, arrayList, arrayList2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v0, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    private final void bI(View view, float f, eefy eefyVar) {
        if (view instanceof eegi) {
            eegf eegfVar = eefyVar.a;
            eegf eegfVar2 = eefyVar.b;
            float fA = eecd.a(eegfVar.c, eegfVar2.c, eegfVar.a, eegfVar2.a, f);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFF = this.j.f(height, width, eecd.a(0.0f, height / 2.0f, 0.0f, 1.0f, fA), eecd.a(0.0f, width / 2.0f, 0.0f, 1.0f, fA));
            float fO = O(f, eefyVar);
            RectF rectF = new RectF(fO - (rectFF.width() / 2.0f), fO - (rectFF.height() / 2.0f), fO + (rectFF.width() / 2.0f), (rectFF.height() / 2.0f) + fO);
            RectF rectF2 = new RectF(r(), w(), s(), l());
            this.j.g(rectFF, rectF, rectF2);
            this.j.i(rectFF, rectF, rectF2);
            ((eegi) view).a(rectFF);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bJ(eegh eeghVar) {
        int i = this.c;
        int i2 = this.b;
        if (i <= i2) {
            this.g = an(eeghVar);
        } else {
            this.g = eeghVar.b(this.a, i2, i);
        }
        this.e.a = DesugarCollections.unmodifiableList(this.g.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bK() {
        int iAu = au();
        int i = this.l;
        if (iAu == i || this.d == null) {
            return;
        }
        eegk eegkVar = (eegk) this.f;
        if ((i < eegkVar.e && au() >= eegkVar.e) || (i >= eegkVar.e && au() < eegkVar.e)) {
            I();
        }
        this.l = iAu;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean bL(float f, eefy eefyVar) {
        float fN = N(f, bN(f, eefyVar) / 2.0f);
        return L() ? fN < 0.0f : fN > ((float) W());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean bM(float f, eefy eefyVar) {
        float fM = M(f, bN(f, eefyVar) / 2.0f);
        return L() ? fM > ((float) W()) : fM < 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float bN(float f, eefy eefyVar) {
        eegf eegfVar = eefyVar.b;
        eegf eegfVar2 = eefyVar.a;
        return eecd.a(eegfVar2.d, eegfVar.d, eegfVar2.b, eegfVar.b, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void A(int i, int i2) {
        bK();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int C(ws wsVar) {
        if (as() == 0 || this.d == null || au() <= 1) {
            return 0;
        }
        return (int) (this.H * (this.d.a.a / E(wsVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int D(ws wsVar) {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int E(ws wsVar) {
        return this.c - this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int F(ws wsVar) {
        if (as() == 0 || this.d == null || au() <= 1) {
            return 0;
        }
        return (int) (this.I * (this.d.a.a / H(wsVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int G(ws wsVar) {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int H(ws wsVar) {
        return this.c - this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void I() {
        this.d = null;
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void J(eegc eegcVar) {
        this.f = eegcVar;
        I();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void K(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(a.g(i, "invalid orientation:"));
        }
        U(null);
        eegb eegbVar = this.j;
        if (eegbVar == null || i != eegbVar.b) {
            this.j = i != 0 ? new eefz(this) : new eega(this);
            I();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean L() {
        return g() && av() == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wq
    public final PointF P(int i) {
        if (this.d == null) {
            return null;
        }
        float fAc = ac(i, ao(i)) - this.a;
        return g() ? new PointF(fAc, 0.0f) : new PointF(0.0f, fAc);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void X(RecyclerView recyclerView, wj wjVar) {
        recyclerView.removeOnLayoutChangeListener(this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void Y(AccessibilityEvent accessibilityEvent) {
        super.Y(accessibilityEvent);
        if (as() > 0) {
            accessibilityEvent.setFromIndex(bu(aE(0)));
            accessibilityEvent.setToIndex(bu(aE(as() - 1)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eefs
    public final int a() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aP(View view, Rect rect) {
        RecyclerView.P(view, rect);
        float fCenterY = rect.centerY();
        if (g()) {
            fCenterY = rect.centerX();
        }
        float fBN = bN(fCenterY, aj(this.g.c, fCenterY, true));
        float fWidth = g() ? (rect.width() - fBN) / 2.0f : 0.0f;
        float fHeight = g() ? 0.0f : (rect.height() - fBN) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aS(RecyclerView recyclerView) throws Resources.NotFoundException {
        eegc eegcVar = this.f;
        Context context = recyclerView.getContext();
        float dimension = eegcVar.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        eegcVar.a = dimension;
        float dimension2 = eegcVar.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        eegcVar.b = dimension2;
        I();
        recyclerView.addOnLayoutChangeListener(this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aa(int i) {
        this.m = i;
        if (this.d == null) {
            return;
        }
        this.a = ac(i, ao(i));
        this.h = kzz.b(i, 0, Math.max(0, au() - 1));
        bJ(this.d);
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ae() {
        return g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean af() {
        return !g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ag() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aq(RecyclerView recyclerView, int i) {
        eefv eefvVar = new eefv(this, recyclerView.getContext());
        eefvVar.g = i;
        bi(eefvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eefs
    public final int b() {
        return this.I;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean bm(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iAd;
        if (this.d == null || (iAd = ad(bu(view), ao(bu(view)))) == 0) {
            return false;
        }
        int i = this.a;
        int iAd2 = ad(bu(view), this.d.b(i + V(iAd, i, r0, r1), this.b, this.c));
        if (g()) {
            recyclerView.scrollBy(iAd2, 0);
            return true;
        }
        recyclerView.scrollBy(0, iAd2);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void by(View view) {
        if (!(view instanceof eegi)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        wc wcVar = (wc) view.getLayoutParams();
        Rect rect = new Rect();
        aK(view, rect);
        int i = rect.left + rect.right;
        int i2 = rect.top + rect.bottom;
        eegh eeghVar = this.d;
        float f = (eeghVar == null || this.j.b != 0) ? wcVar.width : eeghVar.a.a;
        eegh eeghVar2 = this.d;
        view.measure(at(this.H, this.F, az() + aA() + wcVar.leftMargin + wcVar.rightMargin + i, (int) f, g()), at(this.I, this.G, aB() + ay() + wcVar.topMargin + wcVar.bottomMargin + i2, (int) ((eeghVar2 == null || this.j.b != 1) ? wcVar.height : eeghVar2.a.a), af()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eefs
    public final int c() {
        return this.H;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int d(int i, wj wjVar, ws wsVar) {
        if (g()) {
            return ah(i, wjVar, wsVar);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int e(int i, wj wjVar, ws wsVar) {
        if (af()) {
            return ah(i, wjVar, wsVar);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final wc f() {
        return new wc(-2, -2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eefs
    public final boolean g() {
        return this.j.b == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int i(int i) {
        return (int) (this.a - ac(i, ao(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004a  */
    @Override // defpackage.wb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View j(View view, int i, wj wjVar, ws wsVar) {
        char c;
        if (as() == 0) {
            return null;
        }
        int iK = k();
        if (i == 1) {
            c = 65535;
        } else if (i == 2) {
            c = 1;
        } else if (i == 17) {
            if (iK == 0) {
                if (L()) {
                }
            }
            c = 0;
        } else if (i != 33) {
            if (i != 66) {
                if (i != 130) {
                    Log.d("CarouselLayoutManager", a.g(i, "Unknown focus request:"));
                } else if (iK == 1) {
                }
                c = 0;
            } else {
                if (iK == 0) {
                    if (L()) {
                    }
                }
                c = 0;
            }
        } else if (iK != 1) {
            c = 0;
        }
        if (c == 0) {
            return null;
        }
        if (c == 65535) {
            if (bu(view) == 0) {
                return null;
            }
            bD(wjVar, bu(aE(0)) - 1, 0);
            return aE(L() ? as() - 1 : 0);
        }
        if (bu(view) == au() - 1) {
            return null;
        }
        bD(wjVar, bu(aE(as() - 1)) + 1, -1);
        return aE(L() ? 0 : as() - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int k() {
        return this.j.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int l() {
        return this.j.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void o(wj wjVar, ws wsVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if (wsVar.a() <= 0 || W() <= 0.0f) {
            aW(wjVar);
            this.h = 0;
            return;
        }
        boolean zL = L();
        eegh eeghVar = this.d;
        int i6 = 1;
        boolean z2 = eeghVar == null;
        if (z2 || eeghVar.a.f != W()) {
            bH(wjVar);
        }
        eegh eeghVar2 = this.d;
        boolean zL2 = L();
        eegg eeggVarA = zL2 ? eeghVar2.a() : eeghVar2.c();
        float fAb = ab() - N((zL2 ? eeggVarA.c() : eeggVarA.a()).a, eeggVarA.a / 2.0f);
        eegh eeghVar3 = this.d;
        boolean zL3 = L();
        eegg eeggVarC = zL3 ? eeghVar3.c() : eeghVar3.a();
        eegf eegfVarA = zL3 ? eeggVarC.a() : eeggVarC.c();
        int i7 = -1;
        int iA = (int) (((((wsVar.a() - 1) * eeggVarC.a) * (true != zL3 ? 1.0f : -1.0f)) - (eegfVarA.a - ab())) + (((true != zL3 ? 1 : -1) * eegfVarA.d) / 2.0f));
        int iMin = zL3 ? Math.min(0, iA) : Math.max(0, iA);
        int i8 = (int) fAb;
        this.b = true != zL ? i8 : iMin;
        if (true == zL) {
            iMin = i8;
        }
        this.c = iMin;
        if (z2) {
            this.a = i8;
            eegh eeghVar4 = this.d;
            int iAu = au();
            int i9 = this.b;
            int i10 = this.c;
            boolean zL4 = L();
            float f = eeghVar4.a.a;
            HashMap map = new HashMap();
            int i11 = 0;
            int i12 = 0;
            while (i11 < iAu) {
                if (zL4) {
                    i3 = (iAu - i11) + i7;
                    i2 = i6;
                } else {
                    i2 = 0;
                    i3 = i11;
                }
                float f2 = i3 * f;
                if (i6 != i2) {
                    i4 = i6;
                    i5 = i7;
                } else {
                    i4 = i7;
                    i5 = i4;
                }
                if (f2 * i4 > i10 - eeghVar4.e || i11 >= iAu - eeghVar4.c.size()) {
                    map.put(Integer.valueOf(i3), (eegg) eeghVar4.c.get(kzz.b(i12, 0, r11.size() - 1)));
                    i12++;
                }
                i11++;
                i7 = i5;
                i6 = 1;
            }
            int i13 = i7;
            int i14 = 0;
            for (int i15 = iAu - 1; i15 >= 0; i15--) {
                if (zL4) {
                    i = (iAu - i15) - 1;
                    z = true;
                } else {
                    z = false;
                    i = i15;
                }
                if (i * f * (true != z ? 1 : i13) < i9 + eeghVar4.d || i15 < eeghVar4.b.size()) {
                    map.put(Integer.valueOf(i), (eegg) eeghVar4.b.get(kzz.b(i14, 0, r11.size() - 1)));
                    i14++;
                }
            }
            this.i = map;
            int i16 = this.m;
            if (i16 != i13) {
                this.a = ac(i16, ao(i16));
            }
        }
        int i17 = this.a;
        this.a = i17 + V(0, i17, this.b, this.c);
        this.h = kzz.b(this.h, 0, wsVar.a());
        bJ(this.d);
        aL(wjVar);
        bG(wjVar, wsVar);
        this.l = au();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void p(ws wsVar) {
        if (as() == 0) {
            this.h = 0;
        } else {
            this.h = bu(aE(0));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int r() {
        return this.j.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int s() {
        return this.j.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int w() {
        return this.j.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void x(int i, int i2) {
        bK();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void y() {
        bK();
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.e = new eefx();
        this.h = 0;
        this.k = new View.OnLayoutChangeListener() { // from class: eefu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i22, int i32, int i4, int i5, int i6, int i7, int i8) {
                if (i32 - i3 == i7 - i5 && i4 - i22 == i8 - i6) {
                    return;
                }
                final CarouselLayoutManager carouselLayoutManager = this.a;
                view.post(new Runnable() { // from class: eeft
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        carouselLayoutManager.I();
                    }
                });
            }
        };
        this.m = -1;
        this.n = 0;
        J(new eegk());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, eegl.a);
            this.n = typedArrayObtainStyledAttributes.getInt(0, 0);
            I();
            int[] iArr = ma.a;
            K(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
