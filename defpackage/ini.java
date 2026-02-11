package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ini {
    public final inl a;
    public ikd e;
    public ikd f;
    public boolean g;
    public imu h;
    public ikb i;
    public int j;
    public boolean l;
    public long m;
    public long n;
    public long o;
    public boolean p;
    private Outline s;
    private float v;
    private ijz w;
    private RectF x;
    public kio b = imx.a;
    public kji c = kji.a;
    private fdap q = inh.a;
    private final fdap r = new ing(this);
    public boolean d = true;
    private long t = 0;
    private long u = 9205357640488583168L;
    public final ine k = new ine();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i = inr.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ini(inl inlVar) {
        this.a = inlVar;
        inlVar.x(false);
        this.m = 0L;
        this.n = 0L;
        this.o = 9205357640488583168L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Outline n() {
        Outline outline = this.s;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.s = outline2;
        return outline2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o() {
        this.j--;
        e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p() {
        this.w = null;
        this.e = null;
        this.u = 9205357640488583168L;
        this.t = 0L;
        this.v = 0.0f;
        this.d = true;
        this.g = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float b() {
        return this.a.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ijz c() {
        ijz ijxVar;
        ijz ijzVar = this.w;
        ikd ikdVar = this.e;
        if (ijzVar != null) {
            return ijzVar;
        }
        if (ikdVar != null) {
            ijw ijwVar = new ijw(ikdVar);
            this.w = ijwVar;
            return ijwVar;
        }
        long jD = kjh.d(this.n);
        long j = this.t;
        long j2 = this.u;
        if (j2 != 9205357640488583168L) {
            jD = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = fIntBitsToFloat + Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat4 = fIntBitsToFloat2 + Float.intBitsToFloat((int) (jD & 4294967295L));
        if (this.v > 0.0f) {
            ijxVar = new ijy(ihx.b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (Float.floatToRawIntBits(r1) << 32) | (Float.floatToRawIntBits(r1) & 4294967295L)));
        } else {
            ijxVar = new ijx(new ihu(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.w = ijxVar;
        return ijxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        Outline outlineN;
        if (this.d) {
            boolean z = this.p;
            Outline outline = null;
            if (z || b() > 0.0f) {
                ikd ikdVar = this.e;
                if (ikdVar != null) {
                    RectF rectF = this.x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.x = rectF;
                    }
                    Path path = ((iik) ikdVar).a;
                    path.computeBounds(rectF, false);
                    if (Build.VERSION.SDK_INT > 28 || ikdVar.p()) {
                        outlineN = n();
                        if (Build.VERSION.SDK_INT >= 30) {
                            outlineN.setPath(path);
                        } else {
                            outlineN.setConvexPath(path);
                        }
                        this.g = !outlineN.canClip();
                    } else {
                        Outline outline2 = this.s;
                        if (outline2 != null) {
                            outline2.setEmpty();
                        }
                        this.g = true;
                        outlineN = null;
                    }
                    this.e = ikdVar;
                    if (outlineN != null) {
                        outlineN.setAlpha(a());
                        outline = outlineN;
                    }
                    inl inlVar = this.a;
                    inlVar.z(outline, (4294967295L & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                    if (this.g && this.p) {
                        inlVar.x(false);
                        inlVar.q();
                    } else {
                        inlVar.x(this.p);
                    }
                } else {
                    inl inlVar2 = this.a;
                    inlVar2.x(z);
                    Outline outlineN2 = n();
                    long jD = kjh.d(this.n);
                    long j = this.t;
                    long j2 = this.u;
                    long j3 = j2 == 9205357640488583168L ? jD : j2;
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    outlineN2.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i) + Float.intBitsToFloat((int) (j3 >> 32))), Math.round(Float.intBitsToFloat(i2) + Float.intBitsToFloat((int) (4294967295L & j3))), this.v);
                    outlineN2.setAlpha(a());
                    inlVar2.z(outlineN2, kjh.c(j3));
                }
            } else {
                inl inlVar3 = this.a;
                inlVar3.x(false);
                inlVar3.z(null, 0L);
            }
        }
        this.d = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        int i;
        if (this.l && this.j == 0) {
            ine ineVar = this.k;
            ini iniVar = ineVar.a;
            if (iniVar != null) {
                iniVar.o();
                ineVar.a = null;
            }
            cva cvaVar = ineVar.c;
            if (cvaVar != null) {
                Object[] objArr = cvaVar.b;
                long[] jArr = cvaVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = i2 - length;
                            int i4 = 0;
                            while (true) {
                                i = 8 - ((~i3) >>> 31);
                                if (i4 >= i) {
                                    break;
                                }
                                if ((255 & j) < 128) {
                                    ((ini) objArr[(i2 << 3) + i4]).o();
                                }
                                j >>= 8;
                                i4++;
                            }
                            if (i != 8) {
                                break;
                            } else if (i2 == length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                cvaVar.a();
            }
            this.a.q();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(imz imzVar) {
        int i;
        ine ineVar = this.k;
        ineVar.b = ineVar.a;
        cva cvaVar = ineVar.c;
        if (cvaVar != null && cvaVar.l()) {
            cva cvaVar2 = ineVar.d;
            if (cvaVar2 == null) {
                int i2 = cvs.a;
                cvaVar2 = new cva((byte[]) null);
                ineVar.d = cvaVar2;
            }
            cvaVar2.c(cvaVar);
            cvaVar.a();
        }
        ineVar.e = true;
        this.q.invoke(imzVar);
        ineVar.e = false;
        ini iniVar = ineVar.b;
        if (iniVar != null) {
            iniVar.o();
        }
        cva cvaVar3 = ineVar.d;
        if (cvaVar3 == null || !cvaVar3.l()) {
            return;
        }
        Object[] objArr = cvaVar3.b;
        long[] jArr = cvaVar3.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = i3 - length;
                    int i5 = 0;
                    while (true) {
                        i = 8 - ((~i4) >>> 31);
                        if (i5 >= i) {
                            break;
                        }
                        if ((255 & j) < 128) {
                            ((ini) objArr[(i3 << 3) + i5]).o();
                        }
                        j >>= 8;
                        i5++;
                    }
                    if (i != 8) {
                        break;
                    } else if (i3 == length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        cvaVar3.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(kio kioVar, kji kjiVar, long j, fdap fdapVar) {
        if (!kjg.e(this.n, j)) {
            this.n = j;
            l(this.m, j);
            if (this.u == 9205357640488583168L) {
                this.d = true;
                d();
            }
        }
        this.b = kioVar;
        this.c = kjiVar;
        this.q = fdapVar;
        h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        this.a.s(this.b, this.c, this, this.r);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(float f) {
        inl inlVar = this.a;
        if (inlVar.a() == f) {
            return;
        }
        inlVar.t(f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(ikd ikdVar) {
        p();
        this.e = ikdVar;
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(long j) {
        if (ihs.h(this.o, j)) {
            return;
        }
        this.o = j;
        this.a.A(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(long j, long j2) {
        this.a.B(kjb.a(j), kjb.b(j), j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(long j, long j2, float f) {
        if (ihs.h(this.t, j) && ihz.f(this.u, j2) && this.v == f && this.e == null) {
            return;
        }
        p();
        this.t = j;
        this.u = j2;
        this.v = f;
        d();
    }
}
