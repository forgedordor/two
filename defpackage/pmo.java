package defpackage;

import android.view.animation.AnimationUtils;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pmo extends pmy {
    public boolean b;
    public boolean c;
    public lnz e;
    public Runnable g;
    public final /* synthetic */ pmx h;
    public long a = -1;
    public int d = 0;
    public final pnj f = new pnj();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pmo(pmx pmxVar) {
        this.h = pmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0093 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l() {
        long[] jArr;
        long j;
        long j2;
        char c;
        long[] jArr2;
        float f;
        float fB;
        if (this.e != null) {
            return;
        }
        pnj pnjVar = this.f;
        pnjVar.a(AnimationUtils.currentAnimationTimeMillis(), this.a);
        this.e = new lnz(new lny());
        loa loaVar = new loa();
        loaVar.c(1.0f);
        loaVar.e(200.0f);
        lnz lnzVar = this.e;
        lnzVar.r = loaVar;
        lnzVar.d(this.a);
        lnz lnzVar2 = this.e;
        if (lnzVar2.l) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = lnzVar2.q;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        lnz lnzVar3 = this.e;
        int i = pnjVar.c;
        long j3 = Long.MIN_VALUE;
        int i2 = 0;
        if (i != 0) {
            jArr = pnjVar.a;
            j = jArr[i];
            while (true) {
                j2 = jArr[i];
                c = 20;
                if (j2 != j3) {
                    jArr2 = jArr;
                    f = 0.0f;
                    break;
                }
                jArr2 = jArr;
                f = 0.0f;
                float fAbs = Math.abs(j2 - j);
                if (r9 - j2 <= 100.0f && fAbs <= 40.0f) {
                    if (i == 0) {
                        i = 20;
                    }
                    i--;
                    i2++;
                    if (i2 >= 20) {
                        break;
                    }
                    j = j2;
                    jArr = jArr2;
                    j3 = Long.MIN_VALUE;
                } else {
                    break;
                }
            }
            if (i2 >= 2) {
                if (i2 == 2) {
                    int i3 = pnjVar.c;
                    int i4 = i3 == 0 ? 19 : i3 - 1;
                    float f2 = jArr2[i3] - jArr2[i4];
                    if (f2 == f) {
                        fB = f;
                    } else {
                        float[] fArr = pnjVar.b;
                        fB = 1000.0f * ((fArr[i3] - fArr[i4]) / f2);
                    }
                } else {
                    int i5 = pnjVar.c;
                    int i6 = ((i5 - i2) + 21) % 20;
                    int i7 = (i5 + 21) % 20;
                    float[] fArr2 = pnjVar.b;
                    int i8 = i6 + 1;
                    int i9 = i8 % 20;
                    long j4 = jArr2[i6];
                    float f3 = fArr2[i6];
                    float fB2 = f;
                    while (i9 != i7) {
                        long j5 = jArr2[i9];
                        char c2 = c;
                        float f4 = f;
                        float f5 = j5 - j4;
                        if (f5 != f4) {
                            float f6 = fArr2[i9];
                            float f7 = (f6 - f3) / f5;
                            fB2 += (f7 - pnj.b(fB2)) * Math.abs(f7);
                            if (i9 == i8) {
                                fB2 *= 0.5f;
                            }
                            f3 = f6;
                            j4 = j5;
                        }
                        i9 = (i9 + 1) % 20;
                        c = c2;
                        f = f4;
                    }
                    fB = 1000.0f * pnj.b(fB2);
                }
            }
        } else if (pnjVar.a[0] == Long.MIN_VALUE) {
            fB = 0.0f;
        } else {
            i = 0;
            jArr = pnjVar.a;
            j = jArr[i];
            while (true) {
                j2 = jArr[i];
                c = 20;
                if (j2 != j3) {
                }
                j = j2;
                jArr = jArr2;
                j3 = Long.MIN_VALUE;
            }
            if (i2 >= 2) {
            }
        }
        lnzVar3.g = fB;
        lnz lnzVar4 = this.e;
        lnzVar4.m = h() + 1;
        lnzVar4.n = -1.0f;
        lnzVar4.o = 4.0f;
        pmn pmnVar = new pmn(this);
        ArrayList arrayList2 = lnzVar4.p;
        if (arrayList2.contains(pmnVar)) {
            return;
        }
        arrayList2.add(pmnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void a(pmx pmxVar) {
        this.c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long h() {
        return this.h.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        if (this.b) {
            l();
            this.e.e(h() + 1);
        } else {
            this.d = 1;
            this.g = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(Runnable runnable) {
        this.g = runnable;
        if (!this.b) {
            this.d = 2;
        } else {
            l();
            this.e.e(0.0f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(float f) {
        long jMax = Math.max(-1L, Math.min(h() + 1, Math.round(f)));
        this.h.y(jMax, this.a);
        this.a = jMax;
    }
}
