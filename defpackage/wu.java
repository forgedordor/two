package defpackage;

import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class wu implements Runnable {
    public OverScroller a;
    Interpolator b;
    final /* synthetic */ RecyclerView c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wu(RecyclerView recyclerView) {
        this.c = recyclerView;
        Interpolator interpolator = RecyclerView.c;
        this.b = interpolator;
        this.f = false;
        this.g = false;
        this.a = new OverScroller(recyclerView.getContext(), interpolator);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e() {
        RecyclerView recyclerView = this.c;
        recyclerView.removeCallbacks(this);
        int[] iArr = ley.a;
        recyclerView.postOnAnimation(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i, int i2) {
        RecyclerView recyclerView = this.c;
        recyclerView.aq(2);
        this.e = 0;
        this.d = 0;
        Interpolator interpolator = this.b;
        Interpolator interpolator2 = RecyclerView.c;
        if (interpolator != interpolator2) {
            this.b = interpolator2;
            this.a = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.a.fling(0, 0, i, i2, Integer.MIN_VALUE, Alert.DURATION_SHOW_INDEFINITELY, Integer.MIN_VALUE, Alert.DURATION_SHOW_INDEFINITELY);
        b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b() {
        if (this.f) {
            this.g = true;
        } else {
            e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i, int i2, int i3, Interpolator interpolator) {
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int width = z ? this.c.getWidth() : this.c.getHeight();
            if (true != z) {
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.c;
        }
        if (this.b != interpolator) {
            this.b = interpolator;
            this.a = new OverScroller(this.c.getContext(), interpolator);
        }
        this.e = 0;
        this.d = 0;
        this.c.aq(2);
        this.a.startScroll(0, 0, i, i2, i4);
        b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.c.removeCallbacks(this);
        this.a.abortAnimation();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0186  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        wr wrVar;
        RecyclerView recyclerView = this.c;
        if (recyclerView.o == null) {
            d();
            return;
        }
        this.g = false;
        this.f = true;
        recyclerView.E();
        OverScroller overScroller = this.a;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i5 = currX - this.d;
            int i6 = currY - this.e;
            this.d = currX;
            this.e = currY;
            int iAG = RecyclerView.aG(i5, recyclerView.A, recyclerView.C, recyclerView.getWidth());
            int iAG2 = RecyclerView.aG(i6, recyclerView.B, recyclerView.D, recyclerView.getHeight());
            int[] iArr = recyclerView.S;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.az(iAG, iAG2, iArr, null, 1)) {
                iAG -= iArr[0];
                iAG2 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.D(iAG, iAG2);
            }
            if (recyclerView.n != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.ai(iAG, iAG2, iArr);
                int i7 = iArr[0];
                i3 = iArr[1];
                iAG -= i7;
                int i8 = iAG2 - i3;
                wr wrVar2 = recyclerView.o.x;
                if (wrVar2 != null && !wrVar2.j && wrVar2.k) {
                    int iA = recyclerView.N.a();
                    if (iA == 0) {
                        wrVar2.n();
                    } else if (wrVar2.g >= iA) {
                        wrVar2.g = iA - 1;
                        wrVar2.m(i7, i3);
                    } else {
                        wrVar2.m(i7, i3);
                    }
                }
                i = i8;
                i2 = i7;
            } else {
                i = iAG2;
                i2 = 0;
                i3 = 0;
            }
            if (!recyclerView.q.isEmpty()) {
                recyclerView.invalidate();
            }
            iArr[0] = 0;
            iArr[1] = 0;
            int i9 = iAG;
            int i10 = i2;
            int i11 = i3;
            recyclerView.I(i10, i11, i9, i, null, 1, iArr);
            int i12 = i;
            int i13 = i9 - iArr[0];
            int i14 = i12 - iArr[1];
            if (i10 != 0) {
                recyclerView.J(i10, i11);
                i4 = i11;
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                int currX2 = overScroller.getCurrX();
                int finalX = overScroller.getFinalX();
                int currY2 = overScroller.getCurrY();
                int finalY = overScroller.getFinalY();
                if (overScroller.isFinished()) {
                    z = true;
                    wrVar = recyclerView.o.x;
                    if (!(wrVar == null && wrVar.j) && z) {
                        if (recyclerView.getOverScrollMode() != 2) {
                            int currVelocity = (int) overScroller.getCurrVelocity();
                            int i15 = i13 < 0 ? -currVelocity : i13 > 0 ? currVelocity : 0;
                            if (i14 < 0) {
                                currVelocity = -currVelocity;
                            } else if (i14 <= 0) {
                                currVelocity = 0;
                            }
                            if (i15 < 0) {
                                recyclerView.L();
                                if (recyclerView.A.isFinished()) {
                                    recyclerView.A.onAbsorb(-i15);
                                }
                            } else if (i15 > 0) {
                                recyclerView.M();
                                if (recyclerView.C.isFinished()) {
                                    recyclerView.C.onAbsorb(i15);
                                }
                            }
                            if (currVelocity < 0) {
                                recyclerView.N();
                                if (recyclerView.B.isFinished()) {
                                    recyclerView.B.onAbsorb(-currVelocity);
                                }
                            } else if (currVelocity > 0) {
                                recyclerView.K();
                                if (recyclerView.D.isFinished()) {
                                    recyclerView.D.onAbsorb(currVelocity);
                                }
                            }
                            if (i15 != 0 || currVelocity != 0) {
                                recyclerView.postInvalidateOnAnimation();
                            }
                        }
                        if (RecyclerView.b) {
                            recyclerView.M.b();
                        }
                    } else {
                        b();
                        ty tyVar = recyclerView.L;
                        if (tyVar != null) {
                            tyVar.a(recyclerView, i10, i4);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 35) {
                        vr.a(recyclerView, Math.abs(overScroller.getCurrVelocity()));
                    }
                } else {
                    if (currX2 != finalX && i13 == 0) {
                        z = false;
                        i13 = 0;
                    } else if (currY2 != finalY && i14 == 0) {
                        z = false;
                        i14 = 0;
                    }
                    wrVar = recyclerView.o.x;
                    if (wrVar == null) {
                        if (recyclerView.getOverScrollMode() != 2) {
                        }
                        if (RecyclerView.b) {
                        }
                        if (Build.VERSION.SDK_INT >= 35) {
                        }
                    } else {
                        if (recyclerView.getOverScrollMode() != 2) {
                        }
                        if (RecyclerView.b) {
                        }
                        if (Build.VERSION.SDK_INT >= 35) {
                        }
                    }
                }
            } else if (i11 != 0) {
                i10 = 0;
                recyclerView.J(i10, i11);
                i4 = i11;
                if (!recyclerView.awakenScrollBars()) {
                }
                int currX22 = overScroller.getCurrX();
                int finalX2 = overScroller.getFinalX();
                int currY22 = overScroller.getCurrY();
                int finalY2 = overScroller.getFinalY();
                if (overScroller.isFinished()) {
                }
            } else {
                i10 = 0;
                i4 = 0;
                if (!recyclerView.awakenScrollBars()) {
                }
                int currX222 = overScroller.getCurrX();
                int finalX22 = overScroller.getFinalX();
                int currY222 = overScroller.getCurrY();
                int finalY22 = overScroller.getFinalY();
                if (overScroller.isFinished()) {
                }
            }
        }
        wr wrVar3 = recyclerView.o.x;
        if (wrVar3 != null && wrVar3.j) {
            wrVar3.m(0, 0);
        }
        this.f = false;
        if (this.g) {
            e();
        } else {
            recyclerView.aq(0);
            recyclerView.aw(1);
        }
    }
}
