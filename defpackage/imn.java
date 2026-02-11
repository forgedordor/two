package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class imn extends ilg {
    private static final ilt q = new ilt() { // from class: ilz
        @Override // defpackage.ilt
        public final double a(double d) {
            return d;
        }
    };
    public final imq d;
    public final float e;
    public final float f;
    public final imp g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final ilt k;
    public final fdap l;
    public final ilt m;
    public final ilt n;
    public final fdap o;
    public final ilt p;
    private final boolean r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public imn(String str, float[] fArr, imq imqVar, final double d, float f, float f2, int i) {
        this(str, fArr, imqVar, null, d == 1.0d ? q : new ilt() { // from class: ima
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ilt
            public final double a(double d2) {
                if (d2 < 0.0d) {
                    d2 = 0.0d;
                }
                return Math.pow(d2, 1.0d / d);
            }
        }, d == 1.0d ? q : new ilt() { // from class: imb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ilt
            public final double a(double d2) {
                if (d2 < 0.0d) {
                    d2 = 0.0d;
                }
                return Math.pow(d2, d);
            }
        }, f, f2, new imp(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final float a(int i) {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final float b(int i) {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final float c(float f, float f2, float f3) {
        ilt iltVar = this.p;
        float fA = (float) iltVar.a(f);
        float fA2 = (float) iltVar.a(f2);
        float fA3 = (float) iltVar.a(f3);
        float[] fArr = this.i;
        return (fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final long d(float f, float f2, float f3) {
        ilt iltVar = this.p;
        float fA = (float) iltVar.a(f);
        float fA2 = (float) iltVar.a(f2);
        float fA3 = (float) iltVar.a(f3);
        float[] fArr = this.i;
        int length = fArr.length;
        float f4 = fArr[0] * fA;
        float f5 = fArr[3] * fA2;
        float f6 = fArr[6] * fA3;
        float f7 = fArr[1] * fA;
        float f8 = fArr[4] * fA2;
        float f9 = fArr[7] * fA3;
        return (Float.floatToRawIntBits(f7 + f8 + f9) & 4294967295L) | (Float.floatToRawIntBits((f4 + f5) + f6) << 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final long e(float f, float f2, float f3, float f4, ilg ilgVar) {
        float[] fArr = this.j;
        float f5 = fArr[0] * f;
        float f6 = fArr[3] * f2;
        float f7 = fArr[6] * f3;
        float f8 = fArr[1] * f;
        float f9 = fArr[4] * f2;
        float f10 = fArr[7] * f3;
        float f11 = fArr[2] * f;
        float f12 = fArr[5] * f2;
        float f13 = fArr[8] * f3;
        ilt iltVar = this.m;
        return ijg.f((float) iltVar.a(f5 + f6 + f7), (float) iltVar.a(f8 + f9 + f10), (float) iltVar.a(f11 + f12 + f13), f4, ilgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        imn imnVar = (imn) obj;
        if (Float.compare(imnVar.e, this.e) != 0 || Float.compare(imnVar.f, this.f) != 0 || !fdbq.f(this.d, imnVar.d) || !Arrays.equals(this.h, imnVar.h)) {
            return false;
        }
        imp impVar = this.g;
        if (impVar != null) {
            return fdbq.f(impVar, imnVar.g);
        }
        if (imnVar.g == null) {
            return true;
        }
        if (fdbq.f(this.k, imnVar.k)) {
            return fdbq.f(this.n, imnVar.n);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final boolean f() {
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ilg
    public final int hashCode() {
        int iHashCode = (((super.hashCode() * 31) + this.d.hashCode()) * 31) + Arrays.hashCode(this.h);
        float f = this.e;
        int iFloatToIntBits = ((iHashCode * 31) + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        imp impVar = this.g;
        int iHashCode2 = iFloatToIntBits2 + (impVar != null ? impVar.hashCode() : 0);
        return impVar == null ? (((iHashCode2 * 31) + this.k.hashCode()) * 31) + this.n.hashCode() : iHashCode2;
    }

    public imn(String str, float[] fArr, imq imqVar, final imp impVar, int i) {
        ilt iltVar;
        ilt iltVar2;
        if (impVar.a()) {
            iltVar = new ilt() { // from class: img
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    float[] fArr2 = ilo.a;
                    return ilo.b(impVar, d);
                }
            };
        } else if (impVar.b()) {
            iltVar = new ilt() { // from class: imh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    float[] fArr2 = ilo.a;
                    return ilo.d(impVar, d);
                }
            };
        } else if (impVar.f == 0.0d && impVar.g == 0.0d) {
            iltVar = new ilt() { // from class: imi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    imp impVar2 = impVar;
                    return ilh.a(d, impVar2.b, impVar2.c, impVar2.d, impVar2.e, impVar2.a);
                }
            };
        } else {
            iltVar = new ilt() { // from class: imj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    imp impVar2 = impVar;
                    double d2 = impVar2.e;
                    double d3 = impVar2.d;
                    if (d < d2 * d3) {
                        return (d - impVar2.g) / d3;
                    }
                    double d4 = impVar2.a;
                    double d5 = impVar2.f;
                    double d6 = impVar2.c;
                    return (Math.pow(d - d5, 1.0d / d4) - d6) / impVar2.b;
                }
            };
        }
        ilt iltVar3 = iltVar;
        if (impVar.a()) {
            iltVar2 = new ilt() { // from class: imc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    float[] fArr2 = ilo.a;
                    return ilo.a(impVar, d);
                }
            };
        } else if (impVar.b()) {
            iltVar2 = new ilt() { // from class: imd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    float[] fArr2 = ilo.a;
                    return ilo.c(impVar, d);
                }
            };
        } else if (impVar.f == 0.0d && impVar.g == 0.0d) {
            iltVar2 = new ilt() { // from class: ime
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    imp impVar2 = impVar;
                    return ilh.b(d, impVar2.b, impVar2.c, impVar2.d, impVar2.e, impVar2.a);
                }
            };
        } else {
            iltVar2 = new ilt() { // from class: imf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ilt
                public final double a(double d) {
                    imp impVar2 = impVar;
                    if (d < impVar2.e) {
                        return (impVar2.d * d) + impVar2.g;
                    }
                    double d2 = impVar2.a;
                    return Math.pow((impVar2.b * d) + impVar2.c, d2) + impVar2.f;
                }
            };
        }
        this(str, fArr, imqVar, null, iltVar3, iltVar2, 0.0f, 1.0f, impVar, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0147 A[EDGE_INSN: B:26:0x0147->B:41:0x0176 BREAK  A[LOOP:1: B:32:0x0157->B:40:0x016f], EDGE_INSN: B:46:0x0147->B:26:0x0147 BREAK  A[LOOP:0: B:17:0x011d->B:23:0x013a]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public imn(String str, float[] fArr, imq imqVar, float[] fArr2, ilt iltVar, ilt iltVar2, float f, float f2, imp impVar, int i) {
        char c;
        char c2;
        char c3;
        double d;
        super(str, 12884901888L, i);
        this.d = imqVar;
        this.e = f;
        this.f = f2;
        this.g = impVar;
        this.k = iltVar;
        this.l = new imm(this);
        this.m = new ilt() { // from class: ilx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ilt
            public final double a(double d2) {
                return fddu.b(this.a.k.a(d2), r0.e, r0.f);
            }
        };
        this.n = iltVar2;
        this.o = new iml(this);
        this.p = new ilt() { // from class: ily
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ilt
            public final double a(double d2) {
                return this.a.n.a(fddu.b(d2, r0.e, r0.f));
            }
        };
        int length = fArr.length;
        if (f < f2) {
            float[] fArr3 = new float[6];
            fcur.p(fArr, fArr3, 6, 6);
            this.h = fArr3;
            boolean z = true;
            if (fArr2 == null) {
                float f3 = fArr3[0];
                float f4 = fArr3[1];
                float f5 = fArr3[2];
                float f6 = fArr3[3];
                float f7 = fArr3[4];
                float f8 = fArr3[5];
                c = 5;
                float f9 = imqVar.a;
                c2 = 4;
                float f10 = imqVar.b;
                float f11 = 1.0f - f3;
                float f12 = f11 / f4;
                float f13 = 1.0f - f5;
                float f14 = 1.0f - f7;
                float f15 = (1.0f - f9) / f10;
                float f16 = f3 / f4;
                float f17 = (f7 / f8) - f16;
                float f18 = (f5 / f6) - f16;
                float f19 = (f9 / f10) - f16;
                float f20 = (f13 / f6) - f12;
                float f21 = (((f15 - f12) * f18) - (f20 * f19)) / ((((f14 / f8) - f12) * f18) - (f17 * f20));
                float f22 = (f19 - (f17 * f21)) / f18;
                float f23 = (1.0f - f22) - f21;
                float f24 = f23 / f4;
                float f25 = f22 / f6;
                float f26 = f21 / f8;
                c3 = 3;
                this.i = new float[]{f3 * f24, f23, f24 * (f11 - f4), f5 * f25, f22, f25 * (f13 - f6), f7 * f26, f21, f26 * (f14 - f8)};
            } else {
                c = 5;
                c2 = 4;
                c3 = 3;
                this.i = fArr2;
            }
            this.j = ilh.e(this.i);
            float fA = imk.a(fArr3);
            float[] fArr4 = ilo.a;
            if (fA / imk.a(ilo.b) > 0.9f) {
                float f27 = fArr3[0];
                float f28 = fArr3[1];
                float f29 = fArr3[2];
                float f30 = fArr3[c3];
                float f31 = fArr3[c2];
                float f32 = fArr3[c];
            }
            if (i != 0) {
                float[] fArr5 = ilo.a;
                if (fArr3 == fArr5) {
                    imq imqVar2 = ilu.a;
                    if (!ilh.c(imqVar, ilu.d) || f != 0.0f || f2 != 1.0f) {
                        z = false;
                        break;
                    }
                    imn imnVar = ilo.e;
                    for (d = 0.0d; d <= 1.0d; d += 0.00392156862745098d) {
                        if (!imk.b(d, iltVar, imnVar.k) || !imk.b(d, iltVar2, imnVar.n)) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < 6; i2++) {
                        if (Float.compare(fArr3[i2], fArr5[i2]) != 0 && Math.abs(fArr3[i2] - fArr5[i2]) > 0.001f) {
                            break;
                        }
                    }
                    imq imqVar22 = ilu.a;
                    if (!ilh.c(imqVar, ilu.d)) {
                        imn imnVar2 = ilo.e;
                        while (d <= 1.0d) {
                        }
                    }
                }
            }
            this.r = z;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
    }
}
