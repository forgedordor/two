package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nlc {
    private final nlb b;
    private final nlg c;
    private final long d;
    private boolean e;
    private long h;
    private boolean k;
    private boolean m;
    private boolean n;
    private int f = 0;
    private long g = -9223372036854775807L;
    private long i = -9223372036854775807L;
    private long j = -9223372036854775807L;
    private float l = 1.0f;
    public mej a = mej.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nlc(Context context, nlb nlbVar, long j) {
        this.b = nlbVar;
        this.d = j;
        this.c = new nlg(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(int i) {
        this.f = Math.min(this.f, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: boolean */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x012c, code lost:
    
        if (r4 > 100000) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0137, code lost:
    
        if (r28 >= r32) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013c, code lost:
    
        if (r25.e != false) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(long j, long j2, long j3, long j4, boolean z, boolean z2, nla nlaVar) {
        long j5;
        long j6;
        long j7;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j8;
        nlaVar.a = -9223372036854775807L;
        nlaVar.b = -9223372036854775807L;
        if (this.g == -9223372036854775807L) {
            this.g = j2;
        }
        if (this.i != j) {
            nlg nlgVar = this.c;
            j5 = -9223372036854775807L;
            long j9 = nlgVar.l;
            if (j9 != -1) {
                nlgVar.n = j9;
                nlgVar.o = nlgVar.m;
            }
            nlgVar.k++;
            njv njvVar = nlgVar.a;
            j7 = 1000;
            long j10 = j * 1000;
            njvVar.a.c(j10);
            if (njvVar.a.e()) {
                njvVar.c = false;
                j6 = -1;
            } else {
                j6 = -1;
                if (njvVar.d != -9223372036854775807L) {
                    if (njvVar.c) {
                        nju njuVar = njvVar.b;
                        long j11 = njuVar.a;
                        if (j11 != 0 && njuVar.c[nju.a(j11 - 1)]) {
                            njvVar.b.d();
                            njvVar.b.c(njvVar.d);
                        }
                        njvVar.c = true;
                        njvVar.b.c(j10);
                    }
                }
            }
            if (njvVar.c && njvVar.b.e()) {
                nju njuVar2 = njvVar.a;
                njvVar.a = njvVar.b;
                njvVar.b = njuVar2;
                njvVar.c = false;
            }
            njvVar.d = j10;
            njvVar.e = njvVar.a.e() ? 0 : njvVar.e + 1;
            nlgVar.d();
            this.i = j;
        } else {
            j5 = -9223372036854775807L;
            j6 = -1;
            j7 = 1000;
        }
        long jW = (long) ((j - j2) / this.l);
        if (this.e) {
            jW -= mgb.w(SystemClock.elapsedRealtime()) - j3;
        }
        long j12 = jW;
        nlaVar.a = j12;
        if (z && !z2) {
            return 3;
        }
        if (!this.m) {
            this.n = true;
            if (this.b.aJ(j12, j2, z2, true)) {
                return 4;
            }
            return (!this.e || nlaVar.a >= 30000) ? 5 : 3;
        }
        if (this.j == j5 || this.k) {
            int i6 = this.f;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            throw new IllegalStateException();
                        }
                        long jW2 = mgb.w(SystemClock.elapsedRealtime()) - this.h;
                        if (this.e) {
                            if (j12 < -30000) {
                            }
                        }
                    }
                }
                return 0;
            }
        }
        if (!this.e || j2 == this.g) {
            return 5;
        }
        nlg nlgVar2 = this.c;
        long jNanoTime = System.nanoTime();
        long j13 = (nlaVar.a * j7) + jNanoTime;
        if (nlgVar2.n != j6) {
            njv njvVar2 = nlgVar2.a;
            if (njvVar2.a()) {
                i = 3;
                i2 = 4;
                i3 = 5;
                i4 = 2;
                i5 = 1;
                long jB = nlgVar2.o + ((long) (((njvVar2.a() ? njvVar2.a.b() : j5) * (nlgVar2.k - nlgVar2.n)) / nlgVar2.g));
                if (Math.abs(j13 - jB) > 20000000) {
                    nlgVar2.b();
                } else {
                    j13 = jB;
                }
            } else {
                i = 3;
                i2 = 4;
                i3 = 5;
                i4 = 2;
                i5 = 1;
            }
        }
        nlgVar2.l = nlgVar2.k;
        nlgVar2.m = j13;
        nlf nlfVar = nlgVar2.c;
        if (nlfVar != null && nlgVar2.i != j5) {
            long j14 = nlfVar.b;
            if (j14 != j5) {
                long j15 = nlgVar2.i;
                long j16 = j14 + (((j13 - j14) / j15) * j15);
                if (j13 <= j16) {
                    j8 = j16 - j15;
                } else {
                    long j17 = j15 + j16;
                    j8 = j16;
                    j16 = j17;
                }
                long j18 = nlgVar2.j;
                if (j16 - j13 >= j13 - j8) {
                    j16 = j8;
                }
                j13 = j16 - j18;
            }
        }
        nlaVar.b = j13;
        long j19 = (j13 - jNanoTime) / j7;
        nlaVar.a = j19;
        boolean z3 = (this.j == j5 || this.k) ? 0 : i5;
        if (this.b.aJ(j19, j2, z2, z3)) {
            return i2;
        }
        long j20 = nlaVar.a;
        return (j20 >= -30000 || z2) ? j20 > 50000 ? i3 : i5 : z3 != 0 ? i : i4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (this.f == 0) {
            this.f = 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        this.k = z;
        long j = this.d;
        this.j = j > 0 ? SystemClock.elapsedRealtime() + j : -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.e = true;
        this.h = mgb.w(SystemClock.elapsedRealtime());
        nlg nlgVar = this.c;
        nlgVar.d = true;
        nlgVar.b();
        nle nleVar = nlgVar.b;
        if (nleVar != null) {
            nlf nlfVar = nlgVar.c;
            mee.f(nlfVar);
            nlfVar.c.sendEmptyMessage(2);
            nleVar.a.registerDisplayListener(nleVar, mgb.E());
            nleVar.b.c(nleVar.a());
        }
        nlgVar.e(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.e = false;
        this.j = -9223372036854775807L;
        nlg nlgVar = this.c;
        nlgVar.d = false;
        nle nleVar = nlgVar.b;
        if (nleVar != null) {
            nleVar.a.unregisterDisplayListener(nleVar);
            nlf nlfVar = nlgVar.c;
            mee.f(nlfVar);
            nlfVar.c.sendEmptyMessage(3);
        }
        nlgVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i) {
        if (i == 0) {
            this.f = 1;
        } else if (i != 1) {
            n(2);
        } else {
            this.f = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        this.c.b();
        this.i = -9223372036854775807L;
        this.g = -9223372036854775807L;
        n(1);
        this.j = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i) {
        nlg nlgVar = this.c;
        if (nlgVar.h == i) {
            return;
        }
        nlgVar.h = i;
        nlgVar.e(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(float f) {
        nlg nlgVar = this.c;
        nlgVar.f = f;
        njv njvVar = nlgVar.a;
        njvVar.a.d();
        njvVar.b.d();
        njvVar.c = false;
        njvVar.d = -9223372036854775807L;
        njvVar.e = 0;
        nlgVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(Surface surface) {
        this.m = surface != null;
        this.n = false;
        nlg nlgVar = this.c;
        if (nlgVar.e != surface) {
            nlgVar.a();
            nlgVar.e = surface;
            nlgVar.e(true);
        }
        n(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(float f) {
        mee.a(f > 0.0f);
        if (f == this.l) {
            return;
        }
        this.l = f;
        nlg nlgVar = this.c;
        nlgVar.g = f;
        nlgVar.b();
        nlgVar.e(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(boolean z) {
        if (z && (this.f == 3 || (!this.m && this.n))) {
            this.j = -9223372036854775807L;
            return true;
        }
        if (this.j != -9223372036854775807L) {
            if (SystemClock.elapsedRealtime() < this.j) {
                return true;
            }
            this.j = -9223372036854775807L;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean m() {
        int i = this.f;
        this.f = 3;
        this.h = mgb.w(SystemClock.elapsedRealtime());
        return i != 3;
    }
}
