package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eefr {
    final int a;
    public float b;
    public int c;
    public int d;
    public float e;
    public float f;
    public final int g;
    final float h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eefr(int i, float f, float f2, float f3, int i2, float f4, int i3, float f5, int i4, float f6) {
        int i5;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float fMax;
        this.a = i;
        float fA = kzz.a(f, f2, f3);
        this.b = fA;
        this.c = i2;
        this.e = f4;
        this.d = i3;
        this.f = f5;
        this.g = i4;
        float f13 = i2;
        float f14 = f6 - (((i4 * f5) + (f4 * i3)) + (fA * f13));
        if (i2 <= 0 || f14 <= 0.0f) {
            fMax = (i2 > 0 && f14 < 0.0f) ? Math.max(f14 / f13, f2 - fA) : fMax;
            int i6 = this.c;
            fA = i6 <= 0 ? 0.0f : fA;
            this.b = fA;
            i5 = this.d;
            f7 = i5;
            float f15 = f7 / 2.0f;
            float f16 = f6 - ((i6 + f15) * (i6 <= 0 ? fA : 0.0f));
            f8 = i4;
            f9 = f16 / (f15 + f8);
            this.f = f9;
            f10 = (fA + f9) / 2.0f;
            this.e = f10;
            if (i5 > 0 && f9 != f5) {
                f11 = (f5 - f9) * f8;
                float fMin = Math.min(Math.abs(f11), f10 * 0.1f * f7);
                if (f11 <= 0.0f) {
                    float f17 = this.e;
                    i5 = this.d;
                    f12 = f17 - (fMin / i5);
                    this.e = f12;
                    f9 = this.f + (fMin / i4);
                    this.f = f9;
                } else {
                    float f18 = this.e;
                    i5 = this.d;
                    f12 = f18 + (fMin / i5);
                    this.e = f12;
                    f9 = this.f - (fMin / i4);
                    this.f = f9;
                }
                f10 = f12;
            }
            float fAbs = Float.MAX_VALUE;
            if (i4 > 0 || this.c <= 0 || i5 <= 0 ? i4 <= 0 || this.c <= 0 || f9 > this.b : f9 > f10 && f10 > this.b) {
            }
            this.h = fAbs;
        }
        fMax = Math.min(f14 / f13, f3 - fA);
        fA += fMax;
        int i62 = this.c;
        if (i62 <= 0) {
        }
        this.b = fA;
        i5 = this.d;
        f7 = i5;
        float f152 = f7 / 2.0f;
        float f162 = f6 - ((i62 + f152) * (i62 <= 0 ? fA : 0.0f));
        f8 = i4;
        f9 = f162 / (f152 + f8);
        this.f = f9;
        f10 = (fA + f9) / 2.0f;
        this.e = f10;
        if (i5 > 0) {
            f11 = (f5 - f9) * f8;
            float fMin2 = Math.min(Math.abs(f11), f10 * 0.1f * f7);
            if (f11 <= 0.0f) {
            }
            f10 = f12;
        }
        float fAbs2 = Float.MAX_VALUE;
        fAbs2 = i4 > 0 ? Math.abs(f5 - f9) * i : Math.abs(f5 - f9) * i;
        this.h = fAbs2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eefr b(float f, float f2, float f3, float f4, int[] iArr, float f5, int[] iArr2, float f6, int[] iArr3) {
        int i = 1;
        eefr eefrVar = null;
        for (int i2 : iArr3) {
            int length = iArr2.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = iArr2[i3];
                int length2 = iArr.length;
                int i5 = 0;
                while (i5 < length2) {
                    int i6 = i3;
                    int i7 = length2;
                    int i8 = i5;
                    int i9 = i;
                    eefr eefrVar2 = new eefr(i9, f2, f3, f4, iArr[i5], f5, i4, f6, i2, f);
                    if (eefrVar == null || eefrVar2.h < eefrVar.h) {
                        if (eefrVar2.h == 0.0f) {
                            return eefrVar2;
                        }
                        eefrVar = eefrVar2;
                    }
                    i5 = i8 + 1;
                    i3 = i6;
                    i = i9 + 1;
                    length2 = i7;
                }
                i3++;
                i = i;
            }
        }
        return eefrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.c + this.d + this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Arrangement [priority=" + this.a + ", smallCount=" + this.c + ", smallSize=" + this.b + ", mediumCount=" + this.d + ", mediumSize=" + this.e + ", largeCount=" + this.g + ", largeSize=" + this.f + ", cost=" + this.h + "]";
    }
}
