package defpackage;

import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avbh {
    private final cogw a;
    private final long b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;
    private final feav g;
    private double h;
    private long i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avbh(cogw cogwVar, int i, Duration duration) {
        this.a = cogwVar;
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (duration.compareTo(Duration.ZERO) < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        long jA = eont.a(duration);
        this.b = jA;
        double dA = eont.a(eoob.g(1)) / i;
        this.c = dA;
        double d = jA;
        double d2 = (0.5d * d) / dA;
        this.d = d2;
        double d3 = 3.0d * dA;
        double d4 = ((d + d) / (dA + d3)) + d2;
        this.e = d4;
        this.f = (d3 - dA) / (d4 - d2);
        this.g = new feaz();
        this.h = d4;
        Instant instantF = cogwVar.f();
        instantF.getClass();
        d(eonu.a(instantF));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final double c(double d) {
        return this.c + (d * this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(long j) {
        if (j > this.i) {
            long j2 = this.b;
            double d = this.e;
            this.h = Math.min(d, this.h + ((j - r0) / (j2 / d)));
            this.i = j;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) throws Throwable {
        avbf avbfVar;
        if (fcxyVar instanceof avbf) {
            avbfVar = (avbf) fcxyVar;
            int i2 = avbfVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avbfVar.d = i2 - Integer.MIN_VALUE;
            } else {
                avbfVar = new avbf(this, fcxyVar);
            }
        }
        Object objB = avbfVar.b;
        Object obj = fcyl.a;
        int i3 = avbfVar.d;
        if (i3 == 0) {
            fctl.b(objB);
            avbfVar.d = 1;
            objB = b(i, avbfVar);
            if (objB != obj) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = avbfVar.a;
            fctl.b(objB);
            return obj2;
        }
        fctl.b(objB);
        avbfVar.a = objB;
        avbfVar.d = 2;
        return eooa.a((Duration) objB, avbfVar) == obj ? obj : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        avbg avbgVar;
        feav feavVar;
        int i2;
        feav feavVar2;
        double d;
        long jC;
        if (fcxyVar instanceof avbg) {
            avbgVar = (avbg) fcxyVar;
            int i3 = avbgVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                avbgVar.d = i3 - Integer.MIN_VALUE;
            } else {
                avbgVar = new avbg(this, fcxyVar);
            }
        }
        Object obj = avbgVar.b;
        fcyl fcylVar = fcyl.a;
        int i4 = avbgVar.d;
        if (i4 == 0) {
            fctl.b(obj);
            feav feavVar3 = this.g;
            avbgVar.e = (feaz) feavVar3;
            avbgVar.a = i;
            avbgVar.d = 1;
            if (feavVar3.b(avbgVar) == fcylVar) {
                return fcylVar;
            }
            feavVar = feavVar3;
            i2 = i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = avbgVar.a;
            feavVar = avbgVar.e;
            fctl.b(obj);
        }
        try {
            Instant instantF = this.a.f();
            instantF.getClass();
            long jA = eonu.a(instantF);
            d(jA);
            long j = this.i;
            double d2 = i2;
            double dMin = Math.min(d2, this.h);
            double d3 = d2 - dMin;
            double d4 = this.h - this.d;
            if (d4 > 0.0d) {
                double dMin2 = Math.min(d4, dMin);
                jC = (long) (((c(d4) + c(d4 - dMin2)) * dMin2) / 2.0d);
                d = dMin - dMin2;
            } else {
                d = dMin;
                jC = 0;
            }
            double d5 = this.c;
            feavVar2 = feavVar;
            try {
                this.i = eolp.g(this.i, jC + ((long) (d5 * d)) + ((long) (d3 * d5)));
                this.h -= dMin;
                Duration durationC = eoob.c(Math.max(j - jA, 0L));
                feavVar2.d();
                return durationC;
            } catch (Throwable th) {
                th = th;
                feavVar2.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            feavVar2 = feavVar;
        }
    }
}
