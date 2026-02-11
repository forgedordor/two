package android.support.v7.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.car.app.model.Alert;
import defpackage.lhf;
import defpackage.lhg;
import defpackage.tw;
import defpackage.uc;
import defpackage.uk;
import defpackage.vc;
import defpackage.wa;
import defpackage.wb;
import defpackage.wc;
import defpackage.wj;
import defpackage.wq;
import defpackage.ws;
import defpackage.xd;
import defpackage.yf;
import defpackage.yg;
import defpackage.yh;
import defpackage.yj;
import defpackage.yk;
import defpackage.ym;
import defpackage.yn;
import java.util.Arrays;
import java.util.BitSet;

/* compiled from: PG */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends wb implements wq {
    private final yg J;
    private boolean K;
    private final boolean L;
    private int[] M;
    private final Runnable N;
    yn[] a;
    public vc b;
    vc c;
    public int d;
    public boolean e;
    boolean f;
    public int g;
    public int h;
    public final yk i;
    public ym j;
    private int k;
    private int l;
    private final uc m;
    private BitSet n;
    private int o;
    private boolean p;
    private boolean q;
    private int r;
    private final Rect s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StaggeredGridLayoutManager(int i) {
        this.k = -1;
        this.e = false;
        this.f = false;
        this.g = -1;
        this.h = Integer.MIN_VALUE;
        this.i = new yk();
        this.o = 2;
        this.s = new Rect();
        this.J = new yg(this);
        this.K = false;
        this.L = true;
        this.N = new yf(this);
        this.d = 1;
        J(i);
        this.m = new uc();
        ad();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int O(int i) {
        if (as() == 0) {
            return this.f ? 1 : -1;
        }
        return (i < c()) != this.f ? -1 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int R(ws wsVar) {
        if (as() == 0) {
            return 0;
        }
        vc vcVar = this.b;
        boolean z = this.L;
        boolean z2 = !z;
        return xd.a(wsVar, vcVar, r(z2), l(z2), this, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int S(ws wsVar) {
        if (as() == 0) {
            return 0;
        }
        vc vcVar = this.b;
        boolean z = this.L;
        boolean z2 = !z;
        return xd.b(wsVar, vcVar, r(z2), l(z2), this, z, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int V(ws wsVar) {
        if (as() == 0) {
            return 0;
        }
        vc vcVar = this.b;
        boolean z = this.L;
        boolean z2 = !z;
        return xd.c(wsVar, vcVar, r(z2), l(z2), this, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0337  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int W(wj wjVar, uc ucVar, ws wsVar) {
        yn ynVar;
        int i;
        int iAc;
        int iB;
        int i2;
        int iJ;
        int iB2;
        boolean z;
        int i3;
        int i4;
        int i5;
        wj wjVar2 = wjVar;
        int i6 = 0;
        int i7 = 1;
        this.n.set(0, this.k, true);
        uc ucVar2 = this.m;
        int i8 = ucVar2.i ? ucVar.e == 1 ? Alert.DURATION_SHOW_INDEFINITELY : Integer.MIN_VALUE : ucVar.e == 1 ? ucVar.g + ucVar.b : ucVar.f - ucVar.b;
        bH(ucVar.e, i8);
        int iF = this.f ? this.b.f() : this.b.j();
        boolean z2 = false;
        while (ucVar.a(wsVar) && (ucVar2.i || !this.n.isEmpty())) {
            View viewC = wjVar2.c(ucVar.c);
            ucVar.c += ucVar.d;
            yh yhVar = (yh) viewC.getLayoutParams();
            int iA = yhVar.a();
            yk ykVar = this.i;
            int[] iArr = ykVar.a;
            int i9 = (iArr == null || iA >= iArr.length) ? -1 : iArr[iA];
            int i10 = i9 == -1 ? i7 : i6;
            if (i10 != 0) {
                if (yhVar.b) {
                    ynVar = this.a[i6];
                } else {
                    if (bK(ucVar.e)) {
                        i5 = this.k - 1;
                        i4 = -1;
                        i3 = -1;
                    } else {
                        i3 = i7;
                        i4 = this.k;
                        i5 = i6;
                    }
                    yn ynVar2 = null;
                    if (ucVar.e == i7) {
                        int iJ2 = this.b.j();
                        int i11 = Alert.DURATION_SHOW_INDEFINITELY;
                        while (i5 != i4) {
                            yn ynVar3 = this.a[i5];
                            int i12 = i5;
                            int iD = ynVar3.d(iJ2);
                            int i13 = iD < i11 ? iD : i11;
                            if (iD < i11) {
                                ynVar2 = ynVar3;
                            }
                            i5 = i12 + i3;
                            i11 = i13;
                        }
                    } else {
                        int iF2 = this.b.f();
                        int i14 = Integer.MIN_VALUE;
                        while (i5 != i4) {
                            yn ynVar4 = this.a[i5];
                            int i15 = i5;
                            int iF3 = ynVar4.f(iF2);
                            int i16 = iF3 > i14 ? iF3 : i14;
                            if (iF3 > i14) {
                                ynVar2 = ynVar4;
                            }
                            i5 = i15 + i3;
                            i14 = i16;
                        }
                    }
                    ynVar = ynVar2;
                }
                ykVar.d(iA);
                ykVar.a[iA] = ynVar.e;
            } else {
                ynVar = this.a[i9];
            }
            yhVar.a = ynVar;
            if (ucVar.e == 1) {
                aI(viewC);
            } else {
                aJ(viewC, 0);
            }
            if (!yhVar.b) {
                i = i10;
                if (this.d == 1) {
                    bL(viewC, at(this.l, this.F, 0, yhVar.width, false), at(this.I, this.G, aB() + ay(), yhVar.height, true));
                } else {
                    bL(viewC, at(this.H, this.F, az() + aA(), yhVar.width, true), at(this.l, this.G, 0, yhVar.height, false));
                }
            } else if (this.d == 1) {
                i = i10;
                bL(viewC, this.r, at(this.I, this.G, aB() + ay(), yhVar.height, true));
            } else {
                i = i10;
                bL(viewC, at(this.H, this.F, az() + aA(), yhVar.width, true), this.r);
            }
            if (ucVar.e == 1) {
                iB = yhVar.b ? ab(iF) : ynVar.d(iF);
                iAc = this.b.b(viewC) + iB;
                if (i != 0 && yhVar.b) {
                    yj yjVar = new yj();
                    yjVar.c = new int[this.k];
                    for (int i17 = 0; i17 < this.k; i17++) {
                        yjVar.c[i17] = iB - this.a[i17].d(iB);
                    }
                    yjVar.b = -1;
                    yjVar.a = iA;
                    ykVar.b(yjVar);
                }
            } else {
                iAc = yhVar.b ? ac(iF) : ynVar.f(iF);
                iB = iAc - this.b.b(viewC);
                if (i != 0 && yhVar.b) {
                    yj yjVar2 = new yj();
                    yjVar2.c = new int[this.k];
                    for (int i18 = 0; i18 < this.k; i18++) {
                        yjVar2.c[i18] = this.a[i18].f(iAc) - iAc;
                    }
                    yjVar2.b = 1;
                    yjVar2.a = iA;
                    ykVar.b(yjVar2);
                }
            }
            if (!yhVar.b || ucVar.d != -1) {
                i2 = 1;
            } else if (i != 0) {
                i2 = 1;
                this.K = true;
            } else {
                if (ucVar.e != 1) {
                    int iF4 = this.a[0].f(Integer.MIN_VALUE);
                    int i19 = 1;
                    while (true) {
                        if (i19 >= this.k) {
                            z = true;
                            break;
                        }
                        if (this.a[i19].f(Integer.MIN_VALUE) != iF4) {
                            z = false;
                            break;
                        }
                        i19++;
                    }
                } else {
                    int iD2 = this.a[0].d(Integer.MIN_VALUE);
                    int i20 = 1;
                    while (true) {
                        if (i20 >= this.k) {
                            z = true;
                            break;
                        }
                        if (this.a[i20].d(Integer.MIN_VALUE) != iD2) {
                            z = false;
                            break;
                        }
                        i20++;
                    }
                }
                i2 = 1;
                if (!z) {
                    yj yjVarA = ykVar.a(iA);
                    if (yjVarA != null) {
                        yjVarA.d = true;
                    }
                    this.K = true;
                }
                if (ucVar.e != i2) {
                    if (yhVar.b) {
                        for (int i21 = this.k - 1; i21 >= 0; i21--) {
                            this.a[i21].h(viewC);
                        }
                    } else {
                        yhVar.a.h(viewC);
                    }
                } else if (yhVar.b) {
                    for (int i22 = this.k - 1; i22 >= 0; i22--) {
                        this.a[i22].o(viewC);
                    }
                } else {
                    yhVar.a.o(viewC);
                }
                if (M() || this.d != 1) {
                    iJ = !yhVar.b ? this.c.j() : (ynVar.e * this.l) + this.c.j();
                    iB2 = this.c.b(viewC) + iJ;
                } else {
                    iB2 = yhVar.b ? this.c.f() : this.c.f() - (((this.k - 1) - ynVar.e) * this.l);
                    iJ = iB2 - this.c.b(viewC);
                }
                if (this.d != 1) {
                    bx(viewC, iJ, iB, iB2, iAc);
                } else {
                    bx(viewC, iB, iJ, iAc, iB2);
                }
                if (yhVar.b) {
                    bJ(ynVar, ucVar2.e, i8);
                } else {
                    bH(ucVar2.e, i8);
                }
                wjVar2 = wjVar;
                ap(wjVar2, ucVar2);
                if (!ucVar2.h && viewC.hasFocusable()) {
                    if (yhVar.b) {
                        this.n.clear();
                    } else {
                        this.n.set(ynVar.e, false);
                        i6 = 0;
                        i7 = 1;
                        z2 = true;
                    }
                }
                i7 = 1;
                z2 = true;
                i6 = 0;
            }
            if (ucVar.e != i2) {
            }
            if (M()) {
                iJ = !yhVar.b ? this.c.j() : (ynVar.e * this.l) + this.c.j();
                iB2 = this.c.b(viewC) + iJ;
            }
            if (this.d != 1) {
            }
            if (yhVar.b) {
            }
            wjVar2 = wjVar;
            ap(wjVar2, ucVar2);
            if (!ucVar2.h) {
            }
            i7 = 1;
            z2 = true;
            i6 = 0;
        }
        if (!z2) {
            ap(wjVar2, ucVar2);
        }
        int iJ3 = ucVar2.e == -1 ? this.b.j() - ac(this.b.j()) : ab(this.b.f()) - this.b.f();
        if (iJ3 > 0) {
            return Math.min(ucVar.b, iJ3);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ab(int i) {
        int iD = this.a[0].d(i);
        for (int i2 = 1; i2 < this.k; i2++) {
            int iD2 = this.a[i2].d(i);
            if (iD2 > iD) {
                iD = iD2;
            }
        }
        return iD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int ac(int i) {
        int iF = this.a[0].f(i);
        for (int i2 = 1; i2 < this.k; i2++) {
            int iF2 = this.a[i2].f(i);
            if (iF2 < iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ad() {
        this.b = vc.p(this, this.d);
        this.c = vc.p(this, 1 - this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ah(wj wjVar, ws wsVar, boolean z) {
        int iF;
        int i;
        int iAb = ab(Integer.MIN_VALUE);
        if (iAb != Integer.MIN_VALUE && (iF = this.b.f() - iAb) > 0) {
            int i2 = -k(-iF, wjVar, wsVar);
            if (!z || (i = iF - i2) <= 0) {
                return;
            }
            this.b.n(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aj(wj wjVar, ws wsVar, boolean z) {
        int iJ;
        int iAc = ac(Alert.DURATION_SHOW_INDEFINITELY);
        if (iAc != Integer.MAX_VALUE && (iJ = iAc - this.b.j()) > 0) {
            int iK = iJ - k(iJ, wjVar, wsVar);
            if (!z || iK <= 0) {
                return;
            }
            this.b.n(-iK);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void an(int i, int i2, int i3) {
        int i4;
        int i5;
        int i6 = this.f ? i() : c();
        if (i3 != 8) {
            i4 = i + i2;
        } else {
            if (i >= i2) {
                i4 = i + 1;
                i5 = i2;
                yk ykVar = this.i;
                ykVar.i(i5);
                if (i3 != 1) {
                    ykVar.e(i, i2);
                } else if (i3 == 2) {
                    ykVar.f(i, i2);
                } else if (i3 == 8) {
                    ykVar.f(i, 1);
                    ykVar.e(i2, 1);
                }
                if (i4 > i6) {
                    return;
                }
                if (i5 <= (this.f ? c() : i())) {
                    bb();
                    return;
                }
                return;
            }
            i4 = i2 + 1;
        }
        i5 = i;
        yk ykVar2 = this.i;
        ykVar2.i(i5);
        if (i3 != 1) {
        }
        if (i4 > i6) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void ao(wj wjVar, ws wsVar, boolean z) {
        ym ymVar;
        int iBu;
        int i;
        yg ygVar = this.J;
        if (!(this.j == null && this.g == -1) && wsVar.a() == 0) {
            aW(wjVar);
            ygVar.a();
            return;
        }
        boolean z2 = true;
        boolean z3 = (ygVar.e && this.g == -1 && this.j == null) ? false : true;
        if (z3) {
            ygVar.a();
            ym ymVar2 = this.j;
            if (ymVar2 != null) {
                int i2 = ymVar2.c;
                if (i2 > 0) {
                    if (i2 == this.k) {
                        for (int i3 = 0; i3 < this.k; i3++) {
                            this.a[i3].k();
                            ym ymVar3 = this.j;
                            int iF = ymVar3.d[i3];
                            if (iF != Integer.MIN_VALUE) {
                                iF += ymVar3.i ? this.b.f() : this.b.j();
                            }
                            this.a[i3].p(iF);
                        }
                    } else {
                        ymVar2.b();
                        ym ymVar4 = this.j;
                        ymVar4.a = ymVar4.b;
                    }
                }
                ym ymVar5 = this.j;
                this.q = ymVar5.j;
                I(ymVar5.h);
                bF();
                ym ymVar6 = this.j;
                int i4 = ymVar6.a;
                if (i4 != -1) {
                    this.g = i4;
                    ygVar.c = ymVar6.i;
                } else {
                    ygVar.c = this.f;
                }
                if (ymVar6.e > 1) {
                    yk ykVar = this.i;
                    ykVar.a = ymVar6.f;
                    ykVar.b = ymVar6.g;
                }
            } else {
                bF();
                ygVar.c = this.f;
            }
            if (wsVar.g || (i = this.g) == -1) {
                if (this.p) {
                    int iA = wsVar.a();
                    int iAs = as();
                    for (int i5 = 0; i5 < iAs; i5++) {
                        int iBu2 = bu(aE(i5));
                        if (iBu2 >= 0 && iBu2 < iA) {
                            iBu = iBu2;
                            break;
                        }
                    }
                    iBu = 0;
                    ygVar.a = iBu;
                    ygVar.b = Integer.MIN_VALUE;
                    ygVar.e = true;
                } else {
                    int iA2 = wsVar.a();
                    for (int iAs2 = as() - 1; iAs2 >= 0; iAs2--) {
                        iBu = bu(aE(iAs2));
                        if (iBu >= 0 && iBu < iA2) {
                            break;
                        }
                    }
                    iBu = 0;
                    ygVar.a = iBu;
                    ygVar.b = Integer.MIN_VALUE;
                    ygVar.e = true;
                }
            } else if (i < 0 || i >= wsVar.a()) {
                this.g = -1;
                this.h = Integer.MIN_VALUE;
                if (this.p) {
                }
            } else {
                ym ymVar7 = this.j;
                if (ymVar7 == null || ymVar7.a == -1 || ymVar7.c <= 0) {
                    View viewT = T(this.g);
                    if (viewT != null) {
                        ygVar.a = this.f ? i() : c();
                        if (this.h != Integer.MIN_VALUE) {
                            if (ygVar.c) {
                                ygVar.b = (this.b.f() - this.h) - this.b.a(viewT);
                            } else {
                                ygVar.b = (this.b.j() + this.h) - this.b.d(viewT);
                            }
                        } else if (this.b.b(viewT) > this.b.k()) {
                            ygVar.b = ygVar.c ? this.b.f() : this.b.j();
                        } else {
                            int iD = this.b.d(viewT) - this.b.j();
                            if (iD < 0) {
                                ygVar.b = -iD;
                            } else {
                                int iF2 = this.b.f() - this.b.a(viewT);
                                if (iF2 < 0) {
                                    ygVar.b = iF2;
                                } else {
                                    ygVar.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i6 = this.g;
                        ygVar.a = i6;
                        int i7 = this.h;
                        if (i7 == Integer.MIN_VALUE) {
                            boolean z4 = O(i6) == 1;
                            ygVar.c = z4;
                            ygVar.b = z4 ? ygVar.g.b.f() : ygVar.g.b.j();
                        } else if (ygVar.c) {
                            ygVar.b = ygVar.g.b.f() - i7;
                        } else {
                            ygVar.b = ygVar.g.b.j() + i7;
                        }
                        ygVar.d = true;
                    }
                } else {
                    ygVar.b = Integer.MIN_VALUE;
                    ygVar.a = this.g;
                }
                ygVar.e = true;
            }
        }
        if (this.j == null && this.g == -1 && (ygVar.c != this.p || M() != this.q)) {
            this.i.c();
            ygVar.d = true;
        }
        if (as() > 0 && ((ymVar = this.j) == null || ymVar.c <= 0)) {
            if (ygVar.d) {
                for (int i8 = 0; i8 < this.k; i8++) {
                    this.a[i8].k();
                    int i9 = ygVar.b;
                    if (i9 != Integer.MIN_VALUE) {
                        this.a[i8].p(i9);
                    }
                }
            } else if (z3 || ygVar.f == null) {
                for (int i10 = 0; i10 < this.k; i10++) {
                    yn ynVar = this.a[i10];
                    boolean z5 = this.f;
                    int i11 = ygVar.b;
                    int iD2 = z5 ? ynVar.d(Integer.MIN_VALUE) : ynVar.f(Integer.MIN_VALUE);
                    ynVar.k();
                    if (iD2 != Integer.MIN_VALUE && ((!z5 || iD2 >= ynVar.f.b.f()) && (z5 || iD2 <= ynVar.f.b.j()))) {
                        if (i11 != Integer.MIN_VALUE) {
                            iD2 += i11;
                        }
                        ynVar.c = iD2;
                        ynVar.b = iD2;
                    }
                }
                yn[] ynVarArr = this.a;
                int length = ynVarArr.length;
                int[] iArr = ygVar.f;
                if (iArr == null || iArr.length < length) {
                    ygVar.f = new int[ygVar.g.a.length];
                }
                for (int i12 = 0; i12 < length; i12++) {
                    ygVar.f[i12] = ynVarArr[i12].f(Integer.MIN_VALUE);
                }
            } else {
                for (int i13 = 0; i13 < this.k; i13++) {
                    yn ynVar2 = this.a[i13];
                    ynVar2.k();
                    ynVar2.p(ygVar.f[i13]);
                }
            }
        }
        aL(wjVar);
        uc ucVar = this.m;
        ucVar.a = false;
        this.K = false;
        K(this.c.k());
        bI(ygVar.a, wsVar);
        if (ygVar.c) {
            bG(-1);
            W(wjVar, ucVar, wsVar);
            bG(1);
            ucVar.c = ygVar.a + ucVar.d;
            W(wjVar, ucVar, wsVar);
        } else {
            bG(1);
            W(wjVar, ucVar, wsVar);
            bG(-1);
            ucVar.c = ygVar.a + ucVar.d;
            W(wjVar, ucVar, wsVar);
        }
        if (this.c.h() != 1073741824) {
            int iAs3 = as();
            float fMax = 0.0f;
            for (int i14 = 0; i14 < iAs3; i14++) {
                View viewAE = aE(i14);
                float fB = this.c.b(viewAE);
                if (fB >= fMax) {
                    if (((yh) viewAE.getLayoutParams()).b) {
                        fB /= this.k;
                    }
                    fMax = Math.max(fMax, fB);
                }
            }
            int i15 = this.l;
            int iRound = Math.round(fMax * this.k);
            if (this.c.h() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.c.k());
            }
            K(iRound);
            if (this.l != i15) {
                for (int i16 = 0; i16 < iAs3; i16++) {
                    View viewAE2 = aE(i16);
                    yh yhVar = (yh) viewAE2.getLayoutParams();
                    if (!yhVar.b) {
                        if (M() && this.d == 1) {
                            int i17 = -((this.k - 1) - yhVar.a.e);
                            viewAE2.offsetLeftAndRight((this.l * i17) - (i17 * i15));
                        } else {
                            int i18 = yhVar.a.e;
                            int i19 = this.d;
                            int i20 = (this.l * i18) - (i18 * i15);
                            if (i19 == 1) {
                                viewAE2.offsetLeftAndRight(i20);
                            } else {
                                viewAE2.offsetTopAndBottom(i20);
                            }
                        }
                    }
                }
            }
        }
        if (as() > 0) {
            if (this.f) {
                ah(wjVar, wsVar, true);
                aj(wjVar, wsVar, false);
            } else {
                aj(wjVar, wsVar, true);
                ah(wjVar, wsVar, false);
            }
        }
        if (!z || wsVar.g || this.o == 0 || as() <= 0 || (!this.K && s() == null)) {
            z2 = false;
        } else {
            bB(this.N);
            if (!L()) {
            }
        }
        if (wsVar.g) {
            ygVar.a();
        }
        this.p = ygVar.c;
        this.q = M();
        if (z2) {
            ygVar.a();
            ao(wjVar, wsVar, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ap(wj wjVar, uc ucVar) {
        if (!ucVar.a || ucVar.i) {
            return;
        }
        if (ucVar.b == 0) {
            if (ucVar.e == -1) {
                bD(wjVar, ucVar.g);
                return;
            } else {
                bE(wjVar, ucVar.f);
                return;
            }
        }
        int i = 1;
        if (ucVar.e == -1) {
            int i2 = ucVar.f;
            int iF = this.a[0].f(i2);
            while (i < this.k) {
                int iF2 = this.a[i].f(i2);
                if (iF2 > iF) {
                    iF = iF2;
                }
                i++;
            }
            int i3 = i2 - iF;
            bD(wjVar, i3 < 0 ? ucVar.g : ucVar.g - Math.min(i3, ucVar.b));
            return;
        }
        int i4 = ucVar.g;
        int iD = this.a[0].d(i4);
        while (i < this.k) {
            int iD2 = this.a[i].d(i4);
            if (iD2 < iD) {
                iD = iD2;
            }
            i++;
        }
        int i5 = iD - ucVar.g;
        bE(wjVar, i5 < 0 ? ucVar.f : Math.min(i5, ucVar.b) + ucVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bD(wj wjVar, int i) {
        int iAs = as();
        while (true) {
            iAs--;
            if (iAs < 0) {
                return;
            }
            View viewAE = aE(iAs);
            if (this.b.d(viewAE) < i || this.b.m(viewAE) < i) {
                return;
            }
            yh yhVar = (yh) viewAE.getLayoutParams();
            if (yhVar.b) {
                for (int i2 = 0; i2 < this.k; i2++) {
                    if (this.a[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.k; i3++) {
                    this.a[i3].m();
                }
            } else if (yhVar.a.a.size() == 1) {
                return;
            } else {
                yhVar.a.m();
            }
            aY(viewAE, wjVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bE(wj wjVar, int i) {
        while (as() > 0) {
            View viewAE = aE(0);
            if (this.b.a(viewAE) > i || this.b.l(viewAE) > i) {
                return;
            }
            yh yhVar = (yh) viewAE.getLayoutParams();
            if (yhVar.b) {
                for (int i2 = 0; i2 < this.k; i2++) {
                    if (this.a[i2].a.size() == 1) {
                        return;
                    }
                }
                for (int i3 = 0; i3 < this.k; i3++) {
                    this.a[i3].n();
                }
            } else if (yhVar.a.a.size() == 1) {
                return;
            } else {
                yhVar.a.n();
            }
            aY(viewAE, wjVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bF() {
        this.f = (this.d == 1 || !M()) ? this.e : !this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bG(int i) {
        uc ucVar = this.m;
        ucVar.e = i;
        ucVar.d = this.f != (i == -1) ? -1 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bH(int i, int i2) {
        for (int i3 = 0; i3 < this.k; i3++) {
            if (!this.a[i3].a.isEmpty()) {
                bJ(this.a[i3], i, i2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bI(int i, ws wsVar) {
        int iK;
        int iK2;
        int i2;
        uc ucVar = this.m;
        boolean z = false;
        ucVar.b = 0;
        ucVar.c = i;
        if (!bl() || (i2 = wsVar.a) == -1) {
            iK = 0;
            iK2 = 0;
        } else {
            if (this.f == (i2 < i)) {
                iK = this.b.k();
                iK2 = 0;
            } else {
                iK2 = this.b.k();
                iK = 0;
            }
        }
        if (bj()) {
            ucVar.f = this.b.j() - iK2;
            ucVar.g = this.b.f() + iK;
        } else {
            ucVar.g = this.b.e() + iK;
            ucVar.f = -iK2;
        }
        ucVar.h = false;
        ucVar.a = true;
        if (this.b.h() == 0 && this.b.e() == 0) {
            z = true;
        }
        ucVar.i = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bJ(yn ynVar, int i, int i2) {
        int i3 = ynVar.d;
        if (i == -1) {
            if (ynVar.e() + i3 <= i2) {
                this.n.set(ynVar.e, false);
            }
        } else if (ynVar.c() - i3 >= i2) {
            this.n.set(ynVar.e, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean bK(int i) {
        int i2 = this.d;
        boolean z = i == -1;
        if (i2 == 0) {
            return z != this.f;
        }
        return (z == this.f) == M();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void bL(View view, int i, int i2) {
        Rect rect = this.s;
        aK(view, rect);
        yh yhVar = (yh) view.getLayoutParams();
        int iBM = bM(i, yhVar.leftMargin + rect.left, yhVar.rightMargin + rect.right);
        int iBM2 = bM(i2, yhVar.topMargin + rect.top, yhVar.bottomMargin + rect.bottom);
        if (bn(view, iBM, iBM2, yhVar)) {
            view.measure(iBM, iBM2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final int bM(int i, int i2, int i3) {
        int mode;
        if (i2 != 0) {
            mode = View.MeasureSpec.getMode(i);
            if (mode != Integer.MIN_VALUE) {
                if (mode == 1073741824) {
                    mode = 1073741824;
                }
            }
            return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode);
        }
        if (i3 != 0) {
            i2 = 0;
            mode = View.MeasureSpec.getMode(i);
            if (mode != Integer.MIN_VALUE) {
            }
            return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - i2) - i3), mode);
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void A(int i, int i2) {
        an(i, i2, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void B(int i, int i2) {
        an(i, i2, 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int C(ws wsVar) {
        return R(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int D(ws wsVar) {
        return S(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int E(ws wsVar) {
        return V(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int F(ws wsVar) {
        return R(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int G(ws wsVar) {
        return S(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int H(ws wsVar) {
        return V(wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void I(boolean z) {
        U(null);
        ym ymVar = this.j;
        if (ymVar != null && ymVar.h != z) {
            ymVar.h = z;
        }
        this.e = z;
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void J(int i) {
        U(null);
        if (i != this.k) {
            this.i.c();
            bb();
            this.k = i;
            this.n = new BitSet(i);
            this.a = new yn[this.k];
            for (int i2 = 0; i2 < this.k; i2++) {
                this.a[i2] = new yn(this, i2);
            }
            bb();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void K(int i) {
        this.l = i / this.k;
        this.r = View.MeasureSpec.makeMeasureSpec(i, this.c.h());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean L() {
        int iC;
        int i;
        if (as() != 0 && this.o != 0 && this.z) {
            if (this.f) {
                iC = i();
                i = c();
            } else {
                iC = c();
                i = i();
            }
            if (iC == 0) {
                if (s() != null) {
                    this.i.c();
                    bc();
                    bb();
                    return true;
                }
                iC = 0;
            }
            if (this.K) {
                int i2 = true != this.f ? 1 : -1;
                yk ykVar = this.i;
                int i3 = i + 1;
                yj yjVarH = ykVar.h(iC, i3, i2);
                if (yjVarH == null) {
                    this.K = false;
                    ykVar.g(i3);
                    return false;
                }
                yj yjVarH2 = ykVar.h(iC, yjVarH.a, -i2);
                if (yjVarH2 == null) {
                    ykVar.g(yjVarH.a);
                } else {
                    ykVar.g(yjVarH2.a + 1);
                }
                bc();
                bb();
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean M() {
        return av() == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void N() {
        U(null);
        if (this.o == 2) {
            return;
        }
        this.o = 2;
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wq
    public final PointF P(int i) {
        int iO = O(i);
        PointF pointF = new PointF();
        if (iO == 0) {
            return null;
        }
        float f = iO;
        if (this.d == 0) {
            pointF.x = f;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = f;
        return pointF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final Parcelable Q() {
        int iF;
        int iJ;
        int[] iArr;
        ym ymVar = this.j;
        if (ymVar != null) {
            return new ym(ymVar);
        }
        ym ymVar2 = new ym();
        ymVar2.h = this.e;
        ymVar2.i = this.p;
        ymVar2.j = this.q;
        yk ykVar = this.i;
        if (ykVar == null || (iArr = ykVar.a) == null) {
            ymVar2.e = 0;
        } else {
            ymVar2.f = iArr;
            ymVar2.e = ymVar2.f.length;
            ymVar2.g = ykVar.b;
        }
        if (as() <= 0) {
            ymVar2.a = -1;
            ymVar2.b = -1;
            ymVar2.c = 0;
            return ymVar2;
        }
        ymVar2.a = this.p ? i() : c();
        View viewL = this.f ? l(true) : r(true);
        ymVar2.b = viewL != null ? bu(viewL) : -1;
        int i = this.k;
        ymVar2.c = i;
        ymVar2.d = new int[i];
        for (int i2 = 0; i2 < this.k; i2++) {
            if (this.p) {
                iF = this.a[i2].d(Integer.MIN_VALUE);
                if (iF != Integer.MIN_VALUE) {
                    iJ = this.b.f();
                    iF -= iJ;
                }
            } else {
                iF = this.a[i2].f(Integer.MIN_VALUE);
                if (iF != Integer.MIN_VALUE) {
                    iJ = this.b.j();
                    iF -= iJ;
                }
            }
            ymVar2.d[i2] = iF;
        }
        return ymVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void U(String str) {
        if (this.j == null) {
            super.U(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public void X(RecyclerView recyclerView, wj wjVar) {
        bB(this.N);
        for (int i = 0; i < this.k; i++) {
            this.a[i].k();
        }
        recyclerView.requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void Y(AccessibilityEvent accessibilityEvent) {
        super.Y(accessibilityEvent);
        if (as() > 0) {
            View viewR = r(false);
            View viewL = l(false);
            if (viewR == null || viewL == null) {
                return;
            }
            int iBu = bu(viewR);
            int iBu2 = bu(viewL);
            if (iBu < iBu2) {
                accessibilityEvent.setFromIndex(iBu);
                accessibilityEvent.setToIndex(iBu2);
            } else {
                accessibilityEvent.setFromIndex(iBu2);
                accessibilityEvent.setToIndex(iBu);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void Z(Parcelable parcelable) {
        if (parcelable instanceof ym) {
            ym ymVar = (ym) parcelable;
            this.j = ymVar;
            if (this.g != -1) {
                ymVar.a();
                this.j.b();
            }
            bb();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aQ(int i) {
        super.aQ(i);
        for (int i2 = 0; i2 < this.k; i2++) {
            this.a[i2].l(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aR(int i) {
        super.aR(i);
        for (int i2 = 0; i2 < this.k; i2++) {
            this.a[i2].l(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aU(int i) {
        if (i == 0) {
            L();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aa(int i) {
        ym ymVar = this.j;
        if (ymVar != null && ymVar.a != i) {
            ymVar.a();
        }
        this.g = i;
        this.h = Integer.MIN_VALUE;
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ae() {
        return this.d == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean af() {
        return this.d == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ag() {
        return this.o != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean ai() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001c  */
    @Override // defpackage.wb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void al(int i, int i2, ws wsVar, tw twVar) {
        int iD;
        if (1 == this.d) {
            i = i2;
        }
        if (as() == 0 || i == 0) {
            return;
        }
        w(i, wsVar);
        int[] iArr = this.M;
        if (iArr != null) {
            if (iArr.length < this.k) {
                this.M = new int[this.k];
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.k; i4++) {
            uc ucVar = this.m;
            if (ucVar.d == -1) {
                int i5 = ucVar.f;
                iD = i5 - this.a[i4].f(i5);
            } else {
                iD = this.a[i4].d(ucVar.g) - ucVar.g;
            }
            if (iD >= 0) {
                this.M[i3] = iD;
                i3++;
            }
        }
        Arrays.sort(this.M, 0, i3);
        for (int i6 = 0; i6 < i3; i6++) {
            uc ucVar2 = this.m;
            if (!ucVar2.a(wsVar)) {
                return;
            }
            twVar.a(ucVar2.c, this.M[i6]);
            ucVar2.c += ucVar2.d;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void aq(RecyclerView recyclerView, int i) {
        uk ukVar = new uk(recyclerView.getContext());
        ukVar.g = i;
        bi(ukVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int bS(wj wjVar, ws wsVar) {
        if (this.d == 1) {
            return Math.min(this.k, wsVar.a());
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int bT(wj wjVar, ws wsVar) {
        if (this.d == 0) {
            return Math.min(this.k, wsVar.a());
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final wc bU(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new yh((ViewGroup.MarginLayoutParams) layoutParams) : new yh(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void bz() {
        this.i.c();
        for (int i = 0; i < this.k; i++) {
            this.a[i].k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int c() {
        if (as() == 0) {
            return 0;
        }
        return bu(aE(0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int d(int i, wj wjVar, ws wsVar) {
        return k(i, wjVar, wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final int e(int i, wj wjVar, ws wsVar) {
        return k(i, wjVar, wsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final wc f() {
        return this.d == 0 ? new yh(-2, -1) : new yh(-1, -2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final wc h(Context context, AttributeSet attributeSet) {
        return new yh(context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int i() {
        int iAs = as();
        if (iAs == 0) {
            return 0;
        }
        return bu(aE(iAs - 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0052  */
    @Override // defpackage.wb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View j(View view, int i, wj wjVar, ws wsVar) {
        View viewAD;
        int i2;
        View viewG;
        if (as() == 0 || (viewAD = aD(view)) == null) {
            return null;
        }
        bF();
        if (i != 1) {
            if (i != 2) {
                if (i != 17) {
                    if (i != 33) {
                        if (i == 66 ? this.d == 0 : !(i != 130 || this.d != 1)) {
                            i2 = 1;
                        }
                    } else if (this.d == 1) {
                        i2 = -1;
                    }
                    i2 = Integer.MIN_VALUE;
                } else if (this.d != 0) {
                    i2 = Integer.MIN_VALUE;
                }
            } else if (this.d != 1 && M()) {
            }
        } else if (this.d != 1 && M()) {
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        yh yhVar = (yh) viewAD.getLayoutParams();
        boolean z = yhVar.b;
        yn ynVar = yhVar.a;
        int i3 = i2 == 1 ? i() : c();
        bI(i3, wsVar);
        bG(i2);
        uc ucVar = this.m;
        ucVar.c = ucVar.d + i3;
        ucVar.b = (int) (this.b.k() * 0.33333334f);
        ucVar.h = true;
        ucVar.a = false;
        W(wjVar, ucVar, wsVar);
        this.p = this.f;
        if (!z && (viewG = ynVar.g(i3, i2)) != null && viewG != viewAD) {
            return viewG;
        }
        if (bK(i2)) {
            for (int i4 = this.k - 1; i4 >= 0; i4--) {
                View viewG2 = this.a[i4].g(i3, i2);
                if (viewG2 != null && viewG2 != viewAD) {
                    return viewG2;
                }
            }
        } else {
            for (int i5 = 0; i5 < this.k; i5++) {
                View viewG3 = this.a[i5].g(i3, i2);
                if (viewG3 != null && viewG3 != viewAD) {
                    return viewG3;
                }
            }
        }
        boolean z2 = (this.e ^ true) == (i2 == -1);
        if (!z) {
            View viewT = T(z2 ? ynVar.a() : ynVar.b());
            if (viewT != null && viewT != viewAD) {
                return viewT;
            }
        }
        if (bK(i2)) {
            for (int i6 = this.k - 1; i6 >= 0; i6--) {
                if (i6 != ynVar.e) {
                    View viewT2 = T(z2 ? this.a[i6].a() : this.a[i6].b());
                    if (viewT2 != null && viewT2 != viewAD) {
                        return viewT2;
                    }
                }
            }
        } else {
            for (int i7 = 0; i7 < this.k; i7++) {
                View viewT3 = T(z2 ? this.a[i7].a() : this.a[i7].b());
                if (viewT3 != null && viewT3 != viewAD) {
                    return viewT3;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int k(int i, wj wjVar, ws wsVar) {
        if (as() == 0 || i == 0) {
            return 0;
        }
        w(i, wsVar);
        uc ucVar = this.m;
        int iW = W(wjVar, ucVar, wsVar);
        if (ucVar.b >= iW) {
            i = i < 0 ? -iW : iW;
        }
        this.b.n(-i);
        this.p = this.f;
        ucVar.b = 0;
        ap(wjVar, ucVar);
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final View l(boolean z) {
        int iJ = this.b.j();
        int iF = this.b.f();
        View view = null;
        for (int iAs = as() - 1; iAs >= 0; iAs--) {
            View viewAE = aE(iAs);
            int iD = this.b.d(viewAE);
            int iA = this.b.a(viewAE);
            if (iA > iJ && iD < iF) {
                if (iA <= iF || !z) {
                    return viewAE;
                }
                if (view == null) {
                    view = viewAE;
                }
            }
        }
        return view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void m(wj wjVar, ws wsVar, lhg lhgVar) {
        super.m(wjVar, wsVar, lhgVar);
        lhgVar.s("android.support.v7.widget.StaggeredGridLayoutManager");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void n(wj wjVar, ws wsVar, View view, lhg lhgVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof yh)) {
            super.aT(view, lhgVar);
            return;
        }
        yh yhVar = (yh) layoutParams;
        if (this.d == 0) {
            lhgVar.v(lhf.a(yhVar.d(), yhVar.b ? this.k : 1, -1, -1, false));
        } else {
            lhgVar.v(lhf.a(-1, -1, yhVar.d(), yhVar.b ? this.k : 1, false));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void o(wj wjVar, ws wsVar) {
        ao(wjVar, wsVar, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void p(ws wsVar) {
        this.g = -1;
        this.h = Integer.MIN_VALUE;
        this.j = null;
        this.J.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void q(Rect rect, int i, int i2) {
        int iAr;
        int iAr2;
        int iAz = az() + aA();
        int iAB = aB() + ay();
        if (this.d == 1) {
            iAr2 = ar(i2, rect.height() + iAB, aw());
            iAr = ar(i, (this.l * this.k) + iAz, ax());
        } else {
            iAr = ar(i, rect.width() + iAz, ax());
            iAr2 = ar(i2, (this.l * this.k) + iAB, aw());
        }
        bf(iAr, iAr2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final View r(boolean z) {
        int iJ = this.b.j();
        int iF = this.b.f();
        int iAs = as();
        View view = null;
        for (int i = 0; i < iAs; i++) {
            View viewAE = aE(i);
            int iD = this.b.d(viewAE);
            if (this.b.a(viewAE) > iJ && iD < iF) {
                if (iD >= iJ || !z) {
                    return viewAE;
                }
                if (view == null) {
                    view = viewAE;
                }
            }
        }
        return view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x002e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final View s() {
        int iAs = as();
        int i = iAs - 1;
        BitSet bitSet = new BitSet(this.k);
        bitSet.set(0, this.k, true);
        char c = (this.d == 1 && M()) ? (char) 1 : (char) 65535;
        if (this.f) {
            iAs = -1;
        } else {
            i = 0;
        }
        int i2 = i < iAs ? 1 : -1;
        while (i != iAs) {
            View viewAE = aE(i);
            yh yhVar = (yh) viewAE.getLayoutParams();
            if (bitSet.get(yhVar.a.e)) {
                yn ynVar = yhVar.a;
                if (this.f) {
                    if (ynVar.c() < this.b.f()) {
                        if (!yn.r((View) ynVar.a.get(r10.size() - 1)).b) {
                        }
                    }
                    bitSet.clear(yhVar.a.e);
                } else {
                    if (ynVar.e() > this.b.j() && !yn.r((View) ynVar.a.get(0)).b) {
                    }
                    bitSet.clear(yhVar.a.e);
                }
                i += i2;
                if (!yhVar.b && i != iAs) {
                    View viewAE2 = aE(i);
                    if (this.f) {
                        int iD = this.b.d(viewAE);
                        int iD2 = this.b.d(viewAE2);
                        if (iD <= iD2) {
                            if (iD != iD2) {
                                continue;
                            } else {
                                if ((yhVar.a.e - ((yh) viewAE2.getLayoutParams()).a.e >= 0) != (c >= 0)) {
                                }
                            }
                        }
                    } else {
                        int iA = this.b.a(viewAE);
                        int iA2 = this.b.a(viewAE2);
                        if (iA >= iA2) {
                            if (iA == iA2) {
                                if ((yhVar.a.e - ((yh) viewAE2.getLayoutParams()).a.e >= 0) != (c >= 0)) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            } else {
                i += i2;
                if (!yhVar.b) {
                    View viewAE22 = aE(i);
                    if (this.f) {
                    }
                }
            }
            return viewAE;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean t(wc wcVar) {
        return wcVar instanceof yh;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final boolean v() {
        return this.j == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void w(int i, ws wsVar) {
        int iC;
        int i2;
        if (i > 0) {
            iC = i();
            i2 = 1;
        } else {
            iC = c();
            i2 = -1;
        }
        uc ucVar = this.m;
        ucVar.a = true;
        bI(iC, wsVar);
        bG(i2);
        ucVar.c = iC + ucVar.d;
        ucVar.b = Math.abs(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void x(int i, int i2) {
        an(i, i2, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void y() {
        this.i.c();
        bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wb
    public final void z(int i, int i2) {
        an(i, i2, 8);
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.k = -1;
        this.e = false;
        this.f = false;
        this.g = -1;
        this.h = Integer.MIN_VALUE;
        this.i = new yk();
        this.o = 2;
        this.s = new Rect();
        this.J = new yg(this);
        this.K = false;
        this.L = true;
        this.N = new yf(this);
        wa waVarAC = aC(context, attributeSet, i, i2);
        int i3 = waVarAC.a;
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        U(null);
        if (i3 != this.d) {
            this.d = i3;
            vc vcVar = this.b;
            this.b = this.c;
            this.c = vcVar;
            bb();
        }
        J(waVarAC.b);
        I(waVarAC.c);
        this.m = new uc();
        ad();
    }
}
