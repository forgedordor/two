package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class del {
    public final dek[][] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c A[PHI: r9
      0x002c: PHI (r9v1 int) = (r9v0 int), (r9v3 int), (r9v4 int) binds: [B:5:0x0014, B:11:0x001e, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public del(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        int length = fArr.length - 1;
        dek[][] dekVarArr = new dek[length][];
        int i2 = 0;
        int i3 = 1;
        int i4 = 1;
        while (i2 < length) {
            int i5 = iArr[i2];
            int i6 = 3;
            if (i5 == 0) {
                i = i6;
            } else if (i5 == 1) {
                i3 = 1;
                i = i3;
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        i6 = 4;
                        if (i5 != 4) {
                            i6 = 5;
                            if (i5 != 5) {
                                i = i4;
                            }
                        }
                    } else {
                        if (i3 == 1) {
                        }
                        i = i3;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i2];
            int i7 = i2 + 1;
            float[] fArr4 = fArr2[i7];
            float f = fArr[i2];
            float f2 = fArr[i7];
            int length2 = fArr3.length;
            int i8 = (length2 & 1) + (length2 >> 1);
            dek[] dekVarArr2 = new dek[i8];
            int i9 = 0;
            while (i9 < i8) {
                int i10 = i9 + i9;
                dek[] dekVarArr3 = dekVarArr2;
                int i11 = i10 + 1;
                int i12 = i9;
                dekVarArr3[i12] = new dek(i, f, f2, fArr3[i10], fArr3[i11], fArr4[i10], fArr4[i11]);
                i9 = i12 + 1;
                i8 = i8;
                dekVarArr2 = dekVarArr3;
            }
            dekVarArr[i2] = dekVarArr2;
            i4 = i;
            i2 = i7;
        }
        this.a = dekVarArr;
    }
}
