package android.support.v7.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.a;
import defpackage.aal;
import defpackage.lhd;
import defpackage.lhg;
import defpackage.tw;
import defpackage.uf;
import defpackage.ug;
import defpackage.uh;
import defpackage.uj;
import defpackage.uk;
import defpackage.vc;
import defpackage.vo;
import defpackage.wa;
import defpackage.wb;
import defpackage.wc;
import defpackage.wj;
import defpackage.wq;
import defpackage.ws;
import defpackage.wv;
import defpackage.xd;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public class LinearLayoutManager extends wb implements aal, wq {
    private uh a;
    private boolean b;
    private boolean c;
    private final ug d;
    private int e;
    private int[] f;
    public int k;
    vc l;
    public boolean m;
    boolean n;
    public boolean o;
    int p;
    int q;
    uj r;
    final uf s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LinearLayoutManager() {
        this(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int bD(ws wsVar) {
        if (as() == 0) {
            return 0;
        }
        W();
        return xd.c(wsVar, this.l, ao(!this.c), an(!this.c), this, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int bE(int i, wj wjVar, ws wsVar, boolean z) {
        int iF;
        int iF2 = this.l.f() - i;
        if (iF2 <= 0) {
            return 0;
        }
        int i2 = -O(-iF2, wjVar, wsVar);
        int i3 = i + i2;
        if (!z || (iF = this.l.f() - i3) <= 0) {
            return i2;
        }
        this.l.n(iF);
        return iF + i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int bF(int i, wj wjVar, ws wsVar, boolean z) {
        int iJ;
        int iJ2 = i - this.l.j();
        if (iJ2 <= 0) {
            return 0;
        }
        int i2 = -O(iJ2, wjVar, wsVar);
        int i3 = i + i2;
        if (!z || (iJ = i3 - this.l.j()) <= 0) {
            return i2;
        }
        this.l.n(-iJ);
        return i2 - iJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final View bG() {
        return R(0, as());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final View bH() {
        return R(as() - 1, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final View bI() {
        return aE(this.n ? 0 : as() - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final View bJ() {
        return aE(this.n ? as() - 1 : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bK(wj wjVar, uh uhVar) {
        if (!uhVar.a || uhVar.m) {
            return;
        }
        int i = uhVar.g;
        int i2 = uhVar.i;
        if (uhVar.f == -1) {
            int iAs = as();
            if (i >= 0) {
                int iE = (this.l.e() - i) + i2;
                if (this.n) {
                    for (int i3 = 0; i3 < iAs; i3++) {
                        View viewAE = aE(i3);
                        if (this.l.d(viewAE) < iE || this.l.m(viewAE) < iE) {
                            bL(wjVar, 0, i3);
                            return;
                        }
                    }
                    return;
                }
                int i4 = iAs - 1;
                for (int i5 = i4; i5 >= 0; i5--) {
                    View viewAE2 = aE(i5);
                    if (this.l.d(viewAE2) < iE || this.l.m(viewAE2) < iE) {
                        bL(wjVar, i4, i5);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i >= 0) {
            int i6 = i - i2;
            int iAs2 = as();
            if (!this.n) {
                for (int i7 = 0; i7 < iAs2; i7++) {
                    View viewAE3 = aE(i7);
                    if (this.l.a(viewAE3) > i6 || this.l.l(viewAE3) > i6) {
                        bL(wjVar, 0, i7);
                        return;
                    }
                }
                return;
            }
            int i8 = iAs2 - 1;
            for (int i9 = i8; i9 >= 0; i9--) {
                View viewAE4 = aE(i9);
                if (this.l.a(viewAE4) > i6 || this.l.l(viewAE4) > i6) {
                    bL(wjVar, i8, i9);
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bL(wj wjVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                aZ(i, wjVar);
                i--;
            }
        } else {
            while (true) {
                i2--;
                if (i2 < i) {
                    return;
                } else {
                    aZ(i2, wjVar);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bM() {
        this.n = (this.k == 1 || !ah()) ? this.m : !this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bN(int i, int i2, boolean z, ws wsVar) {
        int iJ;
        this.a.m = aj();
        this.a.f = i;
        int[] iArr = this.f;
        iArr[0] = 0;
        iArr[1] = 0;
        V(wsVar, iArr);
        int iMax = Math.max(0, this.f[0]);
        int iMax2 = Math.max(0, this.f[1]);
        int i3 = i == 1 ? iMax2 : iMax;
        uh uhVar = this.a;
        uhVar.h = i3;
        if (i != 1) {
            iMax = iMax2;
        }
        uhVar.i = iMax;
        if (i == 1) {
            uhVar.h = i3 + this.l.g();
            View viewBI = bI();
            uh uhVar2 = this.a;
            uhVar2.e = true == this.n ? -1 : 1;
            int iBu = bu(viewBI);
            uh uhVar3 = this.a;
            uhVar2.d = iBu + uhVar3.e;
            uhVar3.b = this.l.a(viewBI);
            iJ = this.l.a(viewBI) - this.l.f();
        } else {
            View viewBJ = bJ();
            this.a.h += this.l.j();
            uh uhVar4 = this.a;
            uhVar4.e = true != this.n ? -1 : 1;
            int iBu2 = bu(viewBJ);
            uh uhVar5 = this.a;
            uhVar4.d = iBu2 + uhVar5.e;
            uhVar5.b = this.l.d(viewBJ);
            iJ = (-this.l.d(viewBJ)) + this.l.j();
        }
        uh uhVar6 = this.a;
        uhVar6.c = i2;
        if (z) {
            uhVar6.c = i2 - iJ;
        }
        uhVar6.g = iJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bO(uf ufVar) {
        bP(ufVar.b, ufVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bP(int i, int i2) {
        this.a.c = this.l.f() - i2;
        uh uhVar = this.a;
        uhVar.e = true != this.n ? 1 : -1;
        uhVar.d = i;
        uhVar.f = 1;
        uhVar.b = i2;
        uhVar.g = Integer.MIN_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bQ(uf ufVar) {
        bR(ufVar.b, ufVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bR(int i, int i2) {
        this.a.c = i2 - this.l.j();
        uh uhVar = this.a;
        uhVar.d = i;
        uhVar.e = true != this.n ? -1 : 1;
        uhVar.f = -1;
        uhVar.b = i2;
        uhVar.g = Integer.MIN_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int c(ws wsVar) {
        if (as() == 0) {
            return 0;
        }
        W();
        return xd.a(wsVar, this.l, ao(!this.c), an(!this.c), this, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int r(ws wsVar) {
        if (as() == 0) {
            return 0;
        }
        W();
        return xd.b(wsVar, this.l, ao(!this.c), an(!this.c), this, this.c, this.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int C(ws wsVar) {
        return c(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int D(ws wsVar) {
        return r(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int E(ws wsVar) {
        return bD(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int F(ws wsVar) {
        return c(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int G(ws wsVar) {
        return r(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int H(ws wsVar) {
        return bD(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int I(int i) {
        int i2 = -1;
        int i3 = 1;
        if (i == 1) {
            return (this.k != 1 && ah()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.k != 1 && ah()) ? -1 : 1;
        }
        if (i == 17) {
            i3 = 0;
        } else if (i != 33) {
            if (i != 66) {
                return (i == 130 && this.k == 1) ? 1 : Integer.MIN_VALUE;
            }
            i2 = 1;
            i3 = 0;
        }
        if (this.k == i3) {
            return i2;
        }
        return Integer.MIN_VALUE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int J(wj wjVar, uh uhVar, ws wsVar, boolean z) {
        int i = uhVar.c;
        int i2 = uhVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                uhVar.g = i2 + i;
            }
            bK(wjVar, uhVar);
        }
        int i3 = uhVar.c + uhVar.h;
        ug ugVar = this.d;
        while (true) {
            if ((!uhVar.m && i3 <= 0) || !uhVar.d(wsVar)) {
                break;
            }
            ugVar.a = 0;
            ugVar.b = false;
            ugVar.c = false;
            ugVar.d = false;
            k(wjVar, wsVar, uhVar, ugVar);
            if (!ugVar.b) {
                int i4 = uhVar.b;
                int i5 = ugVar.a;
                uhVar.b = i4 + (uhVar.f * i5);
                if (!ugVar.c || uhVar.l != null || !wsVar.g) {
                    uhVar.c -= i5;
                    i3 -= i5;
                }
                int i6 = uhVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + i5;
                    uhVar.g = i7;
                    int i8 = uhVar.c;
                    if (i8 < 0) {
                        uhVar.g = i7 + i8;
                    }
                    bK(wjVar, uhVar);
                }
                if (z && ugVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - uhVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int K() {
        View viewS = S(0, as(), true, false);
        if (viewS == null) {
            return -1;
        }
        return bu(viewS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int L() {
        View viewS = S(0, as(), false, true);
        if (viewS == null) {
            return -1;
        }
        return bu(viewS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int M() {
        View viewS = S(as() - 1, -1, false, true);
        if (viewS == null) {
            return -1;
        }
        return bu(viewS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    protected int N(ws wsVar) {
        if (wsVar.a != -1) {
            return this.l.k();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int O(int i, wj wjVar, ws wsVar) {
        if (as() != 0 && i != 0) {
            W();
            this.a.a = true;
            int i2 = i > 0 ? 1 : -1;
            int iAbs = Math.abs(i);
            bN(i2, iAbs, true, wsVar);
            uh uhVar = this.a;
            int iJ = uhVar.g + J(wjVar, uhVar, wsVar, false);
            if (iJ >= 0) {
                if (iAbs > iJ) {
                    i = i2 * iJ;
                }
                this.l.n(-i);
                this.a.k = i;
                return i;
            }
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wq
    public final PointF P(int i) {
        if (as() == 0) {
            return null;
        }
        float f = (i < bu(aE(0))) != this.n ? -1 : 1;
        return this.k == 0 ? new PointF(f, 0.0f) : new PointF(0.0f, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final Parcelable Q() {
        uj ujVar = this.r;
        if (ujVar != null) {
            return new uj(ujVar);
        }
        uj ujVar2 = new uj();
        if (as() <= 0) {
            ujVar2.a();
            return ujVar2;
        }
        W();
        boolean z = this.b ^ this.n;
        ujVar2.c = z;
        if (z) {
            View viewBI = bI();
            ujVar2.b = this.l.f() - this.l.a(viewBI);
            ujVar2.a = bu(viewBI);
            return ujVar2;
        }
        View viewBJ = bJ();
        ujVar2.a = bu(viewBJ);
        ujVar2.b = this.l.d(viewBJ) - this.l.j();
        return ujVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final View R(int i, int i2) {
        W();
        if (i2 <= i && i2 >= i) {
            return aE(i);
        }
        int iD = this.l.d(aE(i));
        int iJ = this.l.j();
        int i3 = iD < iJ ? 16388 : 4097;
        int i4 = iD < iJ ? 16644 : 4161;
        return this.k == 0 ? this.v.a(i, i2, i4, i3) : this.w.a(i, i2, i4, i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final View S(int i, int i2, boolean z, boolean z2) {
        W();
        int i3 = this.k;
        int i4 = true != z ? 320 : 24579;
        int i5 = true != z2 ? 0 : 320;
        return i3 == 0 ? this.v.a(i, i2, i4, i5) : this.w.a(i, i2, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final View T(int i) {
        int iAs = as();
        if (iAs == 0) {
            return null;
        }
        int iBu = i - bu(aE(0));
        if (iBu >= 0 && iBu < iAs) {
            View viewAE = aE(iBu);
            if (bu(viewAE) == i) {
                return viewAE;
            }
        }
        return super.T(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void U(String str) {
        if (this.r == null) {
            super.U(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected void V(ws wsVar, int[] iArr) {
        int iN = N(wsVar);
        int i = this.a.f;
        int i2 = i == -1 ? 0 : iN;
        if (i != -1) {
            iN = 0;
        }
        iArr[0] = iN;
        iArr[1] = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void W() {
        if (this.a == null) {
            this.a = new uh();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void Y(AccessibilityEvent accessibilityEvent) {
        super.Y(accessibilityEvent);
        if (as() > 0) {
            accessibilityEvent.setFromIndex(L());
            accessibilityEvent.setToIndex(M());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void Z(Parcelable parcelable) {
        if (parcelable instanceof uj) {
            uj ujVar = (uj) parcelable;
            this.r = ujVar;
            if (this.p != -1) {
                ujVar.a();
            }
            bb();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aa(int i) {
        this.p = i;
        this.q = Integer.MIN_VALUE;
        uj ujVar = this.r;
        if (ujVar != null) {
            ujVar.a();
        }
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ab(int i, int i2) {
        this.p = i;
        this.q = i2;
        uj ujVar = this.r;
        if (ujVar != null) {
            ujVar.a();
        }
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ac(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(a.g(i, "invalid orientation:"));
        }
        U(null);
        if (i != this.k || this.l == null) {
            vc vcVarP = vc.p(this, i);
            this.l = vcVarP;
            this.s.a = vcVarP;
            this.k = i;
            bb();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ad(boolean z) {
        U(null);
        if (z == this.m) {
            return;
        }
        this.m = z;
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public boolean ae() {
        return this.k == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public boolean af() {
        return this.k == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ag() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean ah() {
        return av() == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ai() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean aj() {
        return this.l.h() == 0 && this.l.e() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ak() {
        if (this.G != 1073741824 && this.F != 1073741824) {
            int iAs = as();
            for (int i = 0; i < iAs; i++) {
                ViewGroup.LayoutParams layoutParams = aE(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void al(int i, int i2, ws wsVar, tw twVar) {
        if (1 == this.k) {
            i = i2;
        }
        if (as() == 0 || i == 0) {
            return;
        }
        W();
        bN(i > 0 ? 1 : -1, Math.abs(i), true, wsVar);
        w(wsVar, this.a, twVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void am(int i, tw twVar) {
        boolean z;
        int i2;
        uj ujVar = this.r;
        if (ujVar == null || !ujVar.b()) {
            bM();
            z = this.n;
            i2 = this.p;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            z = ujVar.c;
            i2 = ujVar.a;
        }
        int i3 = true != z ? 1 : -1;
        for (int i4 = 0; i4 < this.e && i2 >= 0 && i2 < i; i4++) {
            twVar.a(i2, 0);
            i2 += i3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final View an(boolean z) {
        return this.n ? S(0, as(), z, true) : S(as() - 1, -1, z, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final View ao(boolean z) {
        return this.n ? S(as() - 1, -1, z, true) : S(0, as(), z, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aal
    public final void ap(View view, View view2) {
        U("Cannot drop a view during a scroll or layout calculation");
        W();
        bM();
        int iBu = bu(view);
        int iBu2 = bu(view2);
        boolean z = this.n;
        char c = iBu < iBu2 ? (char) 1 : (char) 65535;
        if (z) {
            if (c == 1) {
                ab(iBu2, this.l.f() - (this.l.d(view2) + this.l.b(view)));
                return;
            } else {
                ab(iBu2, this.l.f() - this.l.a(view2));
                return;
            }
        }
        if (c == 65535) {
            ab(iBu2, this.l.d(view2));
        } else {
            ab(iBu2, this.l.a(view2) - this.l.b(view));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public void aq(RecyclerView recyclerView, int i) {
        uk ukVar = new uk(recyclerView.getContext());
        ukVar.g = i;
        bi(ukVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public int d(int i, wj wjVar, ws wsVar) {
        if (this.k == 1) {
            return 0;
        }
        return O(i, wjVar, wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public int e(int i, wj wjVar, ws wsVar) {
        if (this.k == 0) {
            return 0;
        }
        return O(i, wjVar, wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public wc f() {
        return new wc(-2, -2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View i(wj wjVar, ws wsVar, boolean z, boolean z2) {
        int i;
        int i2;
        int iAs;
        W();
        int iAs2 = as();
        if (z2) {
            i = -1;
            iAs = as() - 1;
            i2 = -1;
        } else {
            i = iAs2;
            i2 = 1;
            iAs = 0;
        }
        int iA = wsVar.a();
        int iJ = this.l.j();
        int iF = this.l.f();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iAs != i) {
            View viewAE = aE(iAs);
            int iBu = bu(viewAE);
            int iD = this.l.d(viewAE);
            int iA2 = this.l.a(viewAE);
            if (iBu >= 0 && iBu < iA) {
                if (!((wc) viewAE.getLayoutParams()).c()) {
                    boolean z3 = iA2 <= iJ && iD < iJ;
                    boolean z4 = iD >= iF && iA2 > iF;
                    if (!z3 && !z4) {
                        return viewAE;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewAE;
                        } else if (view == null) {
                            view = viewAE;
                        }
                    } else if (!z3) {
                        if (view == null) {
                        }
                    }
                } else if (view3 == null) {
                    view3 = viewAE;
                }
            }
            iAs += i2;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public View j(View view, int i, wj wjVar, ws wsVar) {
        int I;
        View viewBG;
        bM();
        if (as() == 0 || (I = I(i)) == Integer.MIN_VALUE) {
            return null;
        }
        W();
        bN(I, (int) (this.l.k() * 0.33333334f), false, wsVar);
        uh uhVar = this.a;
        uhVar.g = Integer.MIN_VALUE;
        uhVar.a = false;
        J(wjVar, uhVar, wsVar, true);
        if (I == -1) {
            viewBG = this.n ? bH() : bG();
            I = -1;
        } else {
            viewBG = this.n ? bG() : bH();
        }
        View viewBJ = I == -1 ? bJ() : bI();
        if (!viewBJ.hasFocusable()) {
            return viewBG;
        }
        if (viewBG == null) {
            return null;
        }
        return viewBJ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void k(wj wjVar, ws wsVar, uh uhVar, ug ugVar) {
        int iAz;
        int i;
        int i2;
        int iC;
        View viewA = uhVar.a(wjVar);
        if (viewA == null) {
            ugVar.b = true;
            return;
        }
        wc wcVar = (wc) viewA.getLayoutParams();
        if (uhVar.l == null) {
            if (this.n == (uhVar.f == -1)) {
                aI(viewA);
            } else {
                aJ(viewA, 0);
            }
        } else {
            if (this.n == (uhVar.f == -1)) {
                aG(viewA);
            } else {
                aH(viewA, 0);
            }
        }
        by(viewA);
        ugVar.a = this.l.b(viewA);
        if (this.k == 1) {
            if (ah()) {
                iC = this.H - aA();
                iAz = iC - this.l.c(viewA);
            } else {
                iAz = az();
                iC = this.l.c(viewA) + iAz;
            }
            if (uhVar.f == -1) {
                i = uhVar.b;
                i2 = i - ugVar.a;
            } else {
                i2 = uhVar.b;
                i = ugVar.a + i2;
            }
        } else {
            int iAB = aB();
            int iC2 = this.l.c(viewA) + iAB;
            if (uhVar.f == -1) {
                int i3 = uhVar.b;
                int i4 = i3 - ugVar.a;
                iC = i3;
                i = iC2;
                iAz = i4;
                i2 = iAB;
            } else {
                int i5 = uhVar.b;
                int i6 = ugVar.a + i5;
                iAz = i5;
                i = iC2;
                i2 = iAB;
                iC = i6;
            }
        }
        bx(viewA, iAz, i2, iC, i);
        if (wcVar.c() || wcVar.b()) {
            ugVar.c = true;
        }
        ugVar.d = viewA.hasFocusable();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public void m(wj wjVar, ws wsVar, lhg lhgVar) {
        super.m(wjVar, wsVar, lhgVar);
        vo voVar = this.u.n;
        if (voVar == null || voVar.a() <= 0) {
            return;
        }
        lhgVar.i(lhd.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a4  */
    @Override // defpackage.wb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o(wj wjVar, ws wsVar) {
        View viewI;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int iBE;
        int i6;
        View viewT;
        int iD;
        int iF;
        int i7 = -1;
        if (!(this.r == null && this.p == -1) && wsVar.a() == 0) {
            aW(wjVar);
            return;
        }
        uj ujVar = this.r;
        if (ujVar != null && ujVar.b()) {
            this.p = ujVar.a;
        }
        W();
        this.a.a = false;
        bM();
        View viewAF = aF();
        uf ufVar = this.s;
        boolean z = true;
        if (!ufVar.e || this.p != -1 || this.r != null) {
            ufVar.d();
            ufVar.d = this.n ^ this.o;
            if (wsVar.g || (i = this.p) == -1) {
                if (as() != 0) {
                    View viewAF2 = aF();
                    if (viewAF2 != null) {
                        wc wcVar = (wc) viewAF2.getLayoutParams();
                        if (wcVar.c() || wcVar.a() < 0 || wcVar.a() >= wsVar.a()) {
                            boolean z2 = this.b;
                            boolean z3 = this.o;
                            if (z2 != z3 || (viewI = i(wjVar, wsVar, ufVar.d, z3)) == null) {
                                ufVar.a();
                                ufVar.b = this.o ? wsVar.a() - 1 : 0;
                            } else {
                                ufVar.b(viewI, bu(viewI));
                                if (!wsVar.g && v()) {
                                    int iD2 = this.l.d(viewI);
                                    int iA = this.l.a(viewI);
                                    int iJ = this.l.j();
                                    int iF2 = this.l.f();
                                    boolean z4 = iA <= iJ && iD2 < iJ;
                                    boolean z5 = iD2 >= iF2 && iA > iF2;
                                    if (z4 || z5) {
                                        if (true == ufVar.d) {
                                            iJ = iF2;
                                        }
                                        ufVar.c = iJ;
                                    }
                                }
                            }
                        } else {
                            ufVar.c(viewAF2, bu(viewAF2));
                        }
                        ufVar.e = true;
                    }
                }
            } else if (i < 0 || i >= wsVar.a()) {
                this.p = -1;
                this.q = Integer.MIN_VALUE;
                if (as() != 0) {
                }
            } else {
                int i8 = this.p;
                ufVar.b = i8;
                uj ujVar2 = this.r;
                if (ujVar2 != null && ujVar2.b()) {
                    boolean z6 = ujVar2.c;
                    ufVar.d = z6;
                    if (z6) {
                        ufVar.c = this.l.f() - this.r.b;
                    } else {
                        ufVar.c = this.l.j() + this.r.b;
                    }
                } else if (this.q == Integer.MIN_VALUE) {
                    View viewT2 = T(i8);
                    if (viewT2 == null) {
                        if (as() > 0) {
                            ufVar.d = (this.p < bu(aE(0))) == this.n;
                        }
                        ufVar.a();
                    } else if (this.l.b(viewT2) > this.l.k()) {
                        ufVar.a();
                    } else if (this.l.d(viewT2) - this.l.j() < 0) {
                        ufVar.c = this.l.j();
                        ufVar.d = false;
                    } else if (this.l.f() - this.l.a(viewT2) < 0) {
                        ufVar.c = this.l.f();
                        ufVar.d = true;
                    } else {
                        ufVar.c = ufVar.d ? this.l.a(viewT2) + this.l.o() : this.l.d(viewT2);
                    }
                } else {
                    boolean z7 = this.n;
                    ufVar.d = z7;
                    if (z7) {
                        ufVar.c = this.l.f() - this.q;
                    } else {
                        ufVar.c = this.l.j() + this.q;
                    }
                }
                ufVar.e = true;
            }
        } else if (viewAF != null && (this.l.d(viewAF) >= this.l.f() || this.l.a(viewAF) <= this.l.j())) {
            ufVar.c(viewAF, bu(viewAF));
        }
        uh uhVar = this.a;
        uhVar.f = uhVar.k >= 0 ? 1 : -1;
        int[] iArr = this.f;
        iArr[0] = 0;
        iArr[1] = 0;
        V(wsVar, iArr);
        int iMax = Math.max(0, this.f[0]) + this.l.j();
        int iMax2 = Math.max(0, this.f[1]) + this.l.g();
        if (wsVar.g && (i6 = this.p) != -1 && this.q != Integer.MIN_VALUE && (viewT = T(i6)) != null) {
            if (this.n) {
                iF = this.l.f() - this.l.a(viewT);
                iD = this.q;
            } else {
                iD = this.l.d(viewT) - this.l.j();
                iF = this.q;
            }
            int i9 = iF - iD;
            if (i9 > 0) {
                iMax += i9;
            } else {
                iMax2 -= i9;
            }
        }
        if (!ufVar.d ? true != this.n : true == this.n) {
            i7 = 1;
        }
        l(wjVar, wsVar, ufVar, i7);
        aL(wjVar);
        this.a.m = aj();
        uh uhVar2 = this.a;
        uhVar2.j = wsVar.g;
        uhVar2.i = 0;
        if (ufVar.d) {
            bQ(ufVar);
            uh uhVar3 = this.a;
            uhVar3.h = iMax;
            J(wjVar, uhVar3, wsVar, false);
            uh uhVar4 = this.a;
            i3 = uhVar4.b;
            int i10 = uhVar4.d;
            int i11 = uhVar4.c;
            if (i11 > 0) {
                iMax2 += i11;
            }
            bO(ufVar);
            uh uhVar5 = this.a;
            uhVar5.h = iMax2;
            uhVar5.d += uhVar5.e;
            J(wjVar, uhVar5, wsVar, false);
            uh uhVar6 = this.a;
            i2 = uhVar6.b;
            int i12 = uhVar6.c;
            if (i12 > 0) {
                bR(i10, i3);
                uh uhVar7 = this.a;
                uhVar7.h = i12;
                J(wjVar, uhVar7, wsVar, false);
                i3 = this.a.b;
            }
        } else {
            bO(ufVar);
            uh uhVar8 = this.a;
            uhVar8.h = iMax2;
            J(wjVar, uhVar8, wsVar, false);
            uh uhVar9 = this.a;
            i2 = uhVar9.b;
            int i13 = uhVar9.d;
            int i14 = uhVar9.c;
            if (i14 > 0) {
                iMax += i14;
            }
            bQ(ufVar);
            uh uhVar10 = this.a;
            uhVar10.h = iMax;
            uhVar10.d += uhVar10.e;
            J(wjVar, uhVar10, wsVar, false);
            uh uhVar11 = this.a;
            i3 = uhVar11.b;
            int i15 = uhVar11.c;
            if (i15 > 0) {
                bP(i13, i2);
                uh uhVar12 = this.a;
                uhVar12.h = i15;
                J(wjVar, uhVar12, wsVar, false);
                i2 = this.a.b;
            }
        }
        if (as() > 0) {
            if (this.n ^ this.o) {
                int iBE2 = bE(i2, wjVar, wsVar, true);
                i4 = i3 + iBE2;
                i5 = i2 + iBE2;
                iBE = bF(i4, wjVar, wsVar, false);
            } else {
                int iBF = bF(i3, wjVar, wsVar, true);
                i4 = i3 + iBF;
                i5 = i2 + iBF;
                iBE = bE(i5, wjVar, wsVar, false);
            }
            i3 = i4 + iBE;
            i2 = i5 + iBE;
        }
        if (wsVar.k && as() != 0 && !wsVar.g && v()) {
            List list = wjVar.d;
            int size = list.size();
            int iBu = bu(aE(0));
            int i16 = 0;
            int iB = 0;
            int iB2 = 0;
            while (i16 < size) {
                wv wvVar = (wv) list.get(i16);
                if (!wvVar.v()) {
                    if ((wvVar.gl() >= iBu ? false : z) != this.n) {
                        iB += this.l.b(wvVar.a);
                    } else {
                        iB2 += this.l.b(wvVar.a);
                    }
                }
                i16++;
                z = true;
            }
            this.a.l = list;
            if (iB > 0) {
                bR(bu(bJ()), i3);
                uh uhVar13 = this.a;
                uhVar13.h = iB;
                uhVar13.c = 0;
                uhVar13.b();
                J(wjVar, this.a, wsVar, false);
            }
            if (iB2 > 0) {
                bP(bu(bI()), i2);
                uh uhVar14 = this.a;
                uhVar14.h = iB2;
                uhVar14.c = 0;
                uhVar14.b();
                J(wjVar, this.a, wsVar, false);
            }
            this.a.l = null;
        }
        if (wsVar.g) {
            ufVar.d();
        } else {
            vc vcVar = this.l;
            vcVar.b = vcVar.k();
        }
        this.b = this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public void p(ws wsVar) {
        this.r = null;
        this.p = -1;
        this.q = Integer.MIN_VALUE;
        this.s.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void s(boolean z) {
        U(null);
        if (this.o == z) {
            return;
        }
        this.o = z;
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public boolean u(int i, Bundle bundle) {
        int iMin;
        if (super.u(i, bundle)) {
            return true;
        }
        if (i == 16908343 && bundle != null) {
            if (this.k == 1) {
                int i2 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i2 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.u;
                iMin = Math.min(i2, bT(recyclerView.e, recyclerView.N) - 1);
            } else {
                int i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i3 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.u;
                iMin = Math.min(i3, bS(recyclerView2.e, recyclerView2.N) - 1);
            }
            if (iMin >= 0) {
                ab(iMin, 0);
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public boolean v() {
        return this.r == null && this.b == this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void w(ws wsVar, uh uhVar, tw twVar) {
        int i = uhVar.d;
        if (i < 0 || i >= wsVar.a()) {
            return;
        }
        twVar.a(i, Math.max(0, uhVar.g));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LinearLayoutManager(int i) {
        this.k = 1;
        this.m = false;
        this.n = false;
        this.o = false;
        this.c = true;
        this.p = -1;
        this.q = Integer.MIN_VALUE;
        this.r = null;
        this.s = new uf();
        this.d = new ug();
        this.e = 2;
        this.f = new int[2];
        ac(i);
        ad(false);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.k = 1;
        this.m = false;
        this.n = false;
        this.o = false;
        this.c = true;
        this.p = -1;
        this.q = Integer.MIN_VALUE;
        this.r = null;
        this.s = new uf();
        this.d = new ug();
        this.e = 2;
        this.f = new int[2];
        wa waVarAC = aC(context, attributeSet, i, i2);
        ac(waVarAC.a);
        ad(waVarAC.c);
        s(waVarAC.d);
    }

    @Override // defpackage.wb
    public void X(RecyclerView recyclerView, wj wjVar) {
    }

    public void l(wj wjVar, ws wsVar, uf ufVar, int i) {
    }
}
