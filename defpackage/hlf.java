package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hlf {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hlf(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(hlh hlhVar) {
        float fSqrt;
        float f = this.b;
        if (f == 0.0f) {
            fSqrt = 0.0f;
        } else {
            if (this.c != 0.0f) {
                fSqrt = f / ((float) Math.sqrt(r4 / 100.0f));
            }
        }
        float fPow = (float) Math.pow(1.64f - ((float) Math.pow((float) Math.pow(0.28999999165534973d, hlhVar.b), 0.7300000190734863d)), 1.1111111640930176d);
        float f2 = (this.a * 3.1415927f) / 180.0f;
        float fCos = (float) Math.cos(2.0f + f2);
        float f3 = hlhVar.c;
        float f4 = this.c / 100.0f;
        float f5 = hlhVar.f;
        float fPow2 = f3 * ((float) Math.pow(f4, 1.4492753f / hlhVar.j));
        float f6 = (fCos + 3.8f) * 0.25f * 3846.1538f * hlhVar.e;
        float f7 = fPow2 / hlhVar.d;
        double d = f2;
        float fSin = (float) Math.sin(d);
        float fCos2 = (float) Math.cos(d);
        float f8 = fSqrt / fPow;
        float f9 = (((0.305f + f7) * 23.0f) * f8) / (((f6 * 23.0f) + ((11.0f * f8) * fCos2)) + ((108.0f * f8) * fSin));
        float f10 = fCos2 * f9;
        float f11 = f9 * fSin;
        float f12 = f7 * 460.0f;
        float f13 = (((451.0f * f10) + f12) + (288.0f * f11)) / 1403.0f;
        float fMax = Math.max(0.0f, (Math.abs(f13) * 27.13f) / (400.0f - Math.abs(f13)));
        float f14 = 100.0f / hlhVar.h;
        float fSignum = Math.signum(f13) * f14;
        float fPow3 = (float) Math.pow(fMax, 2.3809523582458496d);
        float f15 = ((f12 - (891.0f * f10)) - (261.0f * f11)) / 1403.0f;
        float fMax2 = Math.max(0.0f, (Math.abs(f15) * 27.13f) / (400.0f - Math.abs(f15)));
        float fSignum2 = Math.signum(f15) * f14;
        float fPow4 = (float) Math.pow(fMax2, 2.3809523582458496d);
        float f16 = ((f12 - (f10 * 220.0f)) - (f11 * 6300.0f)) / 1403.0f;
        float fMax3 = Math.max(0.0f, (Math.abs(f16) * 27.13f) / (400.0f - Math.abs(f16)));
        float f17 = fSignum2 * fPow4;
        float fSignum3 = Math.signum(f16) * f14;
        float fPow5 = (float) Math.pow(fMax3, 2.3809523582458496d);
        float[] fArr = hlhVar.g;
        float f18 = (fSignum * fPow3) / fArr[0];
        float f19 = f17 / fArr[1];
        float f20 = (fSignum3 * fPow5) / fArr[2];
        float[][] fArr2 = hlg.a;
        float[][] fArr3 = hlg.b;
        float[] fArr4 = fArr3[0];
        float f21 = fArr4[0] * f18;
        float f22 = fArr4[1] * f19;
        float f23 = fArr4[2] * f20;
        float[] fArr5 = fArr3[1];
        float f24 = fArr5[0] * f18;
        float f25 = fArr5[1] * f19;
        float f26 = fArr5[2] * f20;
        float[] fArr6 = fArr3[2];
        return kzb.d(f21 + f22 + f23, f24 + f25 + f26, (f18 * fArr6[0]) + (f19 * fArr6[1]) + (f20 * fArr6[2]));
    }
}
