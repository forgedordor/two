package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mdp {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    private final float[] e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mdp(int i, int i2, float[] fArr) {
        mee.b(i > 0, "Input channel count must be positive.");
        mee.b(i2 > 0, "Output channel count must be positive.");
        mee.b(fArr.length == i * i2, "Coefficient array length is invalid.");
        this.a = i;
        this.b = i2;
        for (int i3 = 0; i3 < fArr.length; i3++) {
            if (fArr[i3] < 0.0f) {
                throw new IllegalArgumentException(a.e(i3, "Coefficient at index ", " is negative."));
            }
        }
        this.e = fArr;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        int i4 = 0;
        while (i4 < i) {
            int i5 = 0;
            while (i5 < i2) {
                float fA = a(i4, i5);
                boolean z4 = i4 == i5;
                if (fA != 1.0f && z4) {
                    z3 = false;
                }
                if (fA != 0.0f) {
                    z = false;
                    if (!z4) {
                        z2 = false;
                    }
                }
                i5++;
            }
            i4++;
        }
        this.c = z;
        this.d = this.a == this.b && z2 && z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mdp b(int i, int i2) {
        float[] fArr;
        if (i == i2) {
            fArr = new float[i2 * i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr[(i2 * i3) + i3] = 1.0f;
            }
        } else {
            int i4 = 2;
            if (i != 1) {
                int i5 = i;
                if (i == 2) {
                    i4 = i;
                } else if (i2 == 1) {
                    fArr = new float[]{0.5f, 0.5f};
                    i = i5;
                }
                throw new UnsupportedOperationException(a.z(i2, i4, "Default channel mixing coefficients for ", "->", " are not yet implemented."));
            }
            if (i2 != 2) {
                i = 1;
                int i52 = i;
                if (i == 2) {
                }
                throw new UnsupportedOperationException(a.z(i2, i4, "Default channel mixing coefficients for ", "->", " are not yet implemented."));
            }
            i2 = 2;
            fArr = new float[]{1.0f, 1.0f};
            i = 1;
        }
        return new mdp(i, i2, fArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(int i, int i2) {
        return this.e[(i * this.b) + i2];
    }
}
