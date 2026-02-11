package defpackage;

import androidx.car.app.navigation.model.Maneuver;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rwe {
    private static final float[] b = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f, 1.0E11f, 1.0E12f, 1.0E13f, 1.0E14f, 1.0E15f, 1.0E16f, 1.0E17f, 1.0E18f, 1.0E19f, 1.0E20f, 1.0E21f, 1.0E22f, 1.0E23f, 1.0E24f, 1.0E25f, 1.0E26f, 1.0E27f, 1.0E28f, 1.0E29f, 1.0E30f, 1.0E31f, 1.0E32f, 1.0E33f, 1.0E34f, 1.0E35f, 1.0E36f, 1.0E37f, 1.0E38f};
    private static final float[] c = {1.0f, 0.1f, 0.01f, 0.001f, 1.0E-4f, 1.0E-5f, 1.0E-6f, 1.0E-7f, 1.0E-8f, 1.0E-9f, 1.0E-10f, 1.0E-11f, 1.0E-12f, 1.0E-13f, 1.0E-14f, 1.0E-15f, 1.0E-16f, 1.0E-17f, 1.0E-18f, 1.0E-19f, 1.0E-20f, 1.0E-21f, 1.0E-22f, 1.0E-23f, 1.0E-24f, 1.0E-25f, 1.0E-26f, 1.0E-27f, 1.0E-28f, 1.0E-29f, 1.0E-30f, 1.0E-31f, 1.0E-32f, 1.0E-33f, 1.0E-34f, 1.0E-35f, 1.0E-36f, 1.0E-37f, 1.0E-38f};
    int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x008f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(String str, int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j;
        int i8;
        int i9;
        float f;
        char cCharAt;
        int i10;
        int i11;
        int i12;
        char cCharAt2;
        this.a = i;
        if (i >= i2) {
            return Float.NaN;
        }
        char cCharAt3 = str.charAt(i);
        int i13 = 1;
        if (cCharAt3 == '+') {
            z = false;
        } else {
            if (cCharAt3 != '-') {
                z = false;
                int i14 = this.a;
                i3 = 0;
                long j2 = 0;
                i4 = 0;
                int i15 = 0;
                i5 = 0;
                int i16 = 0;
                while (true) {
                    i6 = this.a;
                    i7 = i13;
                    if (i6 < i2) {
                        j = 0;
                        break;
                    }
                    char cCharAt4 = str.charAt(i6);
                    if (cCharAt4 != '0') {
                        j = 0;
                        if (cCharAt4 >= '1' && cCharAt4 <= '9') {
                            int i17 = i3 + i4;
                            while (i4 > 0) {
                                if (j2 > 922337203685477580L) {
                                    return Float.NaN;
                                }
                                j2 *= 10;
                                i4--;
                            }
                            if (j2 > 922337203685477580L) {
                                return Float.NaN;
                            }
                            i3 = i17 + 1;
                            j2 = (j2 * 10) + (cCharAt4 - '0');
                            if (j2 < 0) {
                                return Float.NaN;
                            }
                        } else {
                            if (cCharAt4 != '.' || i5 != 0) {
                                break;
                            }
                            i16 = this.a - i14;
                            i5 = i7;
                        }
                    } else if (i3 == 0) {
                        i15++;
                        i3 = 0;
                    } else {
                        i4++;
                    }
                    this.a++;
                    i13 = i7;
                }
                if (i5 == 0 && this.a == i16 + 1) {
                    return Float.NaN;
                }
                if (i3 == 0) {
                    if (i15 == 0) {
                        return Float.NaN;
                    }
                    i3 = i7;
                }
                if (i5 != 0) {
                    i4 = (i16 - i15) - i3;
                }
                i8 = this.a;
                if (i8 < i2 && ((cCharAt = str.charAt(i8)) == 'E' || cCharAt == 'e')) {
                    i10 = this.a + 1;
                    this.a = i10;
                    if (i10 != i2) {
                        return Float.NaN;
                    }
                    char cCharAt5 = str.charAt(i10);
                    if (cCharAt5 == '+') {
                        i11 = 0;
                    } else if (cCharAt5 != '-') {
                        switch (cCharAt5) {
                            case '0':
                            case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                i11 = 0;
                                i12 = 0;
                                break;
                            default:
                                this.a--;
                                i12 = i7;
                                i11 = 0;
                                break;
                        }
                        if (i12 == 0) {
                            int i18 = this.a;
                            int i19 = 0;
                            while (true) {
                                int i20 = this.a;
                                if (i20 < i2 && (cCharAt2 = str.charAt(i20)) >= '0' && cCharAt2 <= '9') {
                                    this.a++;
                                    i19 = (i19 * 10) + (cCharAt2 - '0');
                                }
                            }
                            if (this.a == i18) {
                                return Float.NaN;
                            }
                            i4 = i11 != 0 ? i4 - i19 : i4 + i19;
                        }
                    } else {
                        i11 = i7;
                    }
                    this.a++;
                    i12 = 0;
                    if (i12 == 0) {
                    }
                }
                i9 = i3 + i4;
                if (i9 <= 39 || i9 < -44) {
                    return Float.NaN;
                }
                float f2 = j2;
                if (j2 != j) {
                    if (i4 > 0) {
                        f = b[i4];
                    } else if (i4 < 0) {
                        if (i4 < -38) {
                            i4 += 20;
                            f2 = (float) (f2 * 1.0E-20d);
                        }
                        f = c[-i4];
                    }
                    f2 *= f;
                }
                return z ? -f2 : f2;
            }
            z = true;
        }
        this.a++;
        int i142 = this.a;
        i3 = 0;
        long j22 = 0;
        i4 = 0;
        int i152 = 0;
        i5 = 0;
        int i162 = 0;
        while (true) {
            i6 = this.a;
            i7 = i13;
            if (i6 < i2) {
            }
            this.a++;
            i13 = i7;
        }
        if (i5 == 0) {
        }
        if (i3 == 0) {
        }
        if (i5 != 0) {
        }
        i8 = this.a;
        if (i8 < i2) {
            i10 = this.a + 1;
            this.a = i10;
            if (i10 != i2) {
            }
        }
        i9 = i3 + i4;
        if (i9 <= 39) {
        }
        return Float.NaN;
    }
}
