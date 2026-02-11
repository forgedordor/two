package defpackage;

import java.io.IOException;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgpt implements fgqf, fgqd {
    private final String a;
    private final String b;
    private final boolean c;
    private final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgpt(String str, String str2, boolean z, int i) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int e(CharSequence charSequence, int i, int i2) {
        int i3 = 0;
        for (int iMin = Math.min(charSequence.length() - i, i2); iMin > 0; iMin--) {
            char cCharAt = charSequence.charAt(i + i3);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i3++;
        }
        return i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int a() {
        return b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final int b() {
        int i = true != this.c ? 6 : 7;
        String str = this.a;
        return (str == null || str.length() <= i) ? i : str.length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b3, code lost:
    
        if (r0 == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a4  */
    @Override // defpackage.fgqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(fgpz fgpzVar, CharSequence charSequence, int i) {
        boolean z;
        int iA;
        boolean z2;
        int iA2;
        int i2;
        int iA3;
        char cCharAt;
        int length = charSequence.length() - i;
        String str = this.b;
        int i3 = 0;
        if (str != null) {
            if (str.length() == 0) {
                if (length <= 0 || ((cCharAt = charSequence.charAt(i)) != '-' && cCharAt != '+')) {
                    fgpzVar.e(0);
                    return i;
                }
            } else if (fgpw.d(charSequence, i, str)) {
                fgpzVar.e(0);
                return i + str.length();
            }
        }
        if (length > 1) {
            char cCharAt2 = charSequence.charAt(i);
            if (cCharAt2 == '-') {
                z = true;
            } else if (cCharAt2 == '+') {
                z = false;
            }
            int i4 = i + 1;
            if (e(charSequence, i4, 2) >= 2 && (iA = fgqb.a(charSequence, i4)) <= 23) {
                int iCharAt = iA * 3600000;
                int i5 = length - 3;
                int i6 = i + 3;
                if (i5 > 0) {
                    char cCharAt3 = charSequence.charAt(i6);
                    if (cCharAt3 == ':') {
                        i += 4;
                        i5 = length - 4;
                        z2 = true;
                    } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                        z2 = false;
                        i = i6;
                    }
                    int iE = e(charSequence, i, 2);
                    if (iE == 0) {
                        if (z2) {
                            z2 = true;
                            iE = 0;
                            if (iE >= 2) {
                                iCharAt += iA2 * 60000;
                                i2 = i5 - 2;
                                int i7 = i + 2;
                                if (i2 > 0) {
                                }
                            }
                        }
                        i6 = i;
                    } else if (iE >= 2 && (iA2 = fgqb.a(charSequence, i)) <= 59) {
                        iCharAt += iA2 * 60000;
                        i2 = i5 - 2;
                        int i72 = i + 2;
                        if (i2 > 0) {
                            if (z2) {
                                if (charSequence.charAt(i72) == ':') {
                                    i += 3;
                                    i2 = i5 - 3;
                                }
                                i6 = i72;
                            } else {
                                i = i72;
                            }
                            int iE2 = e(charSequence, i, 2);
                            if (iE2 != 0) {
                                if (iE2 >= 2 && (iA3 = fgqb.a(charSequence, i)) <= 59) {
                                    iCharAt += iA3 * 1000;
                                    int i8 = i + 2;
                                    if (i2 - 2 > 0) {
                                        if (z2) {
                                            if (charSequence.charAt(i8) == '.' || charSequence.charAt(i8) == ',') {
                                                i += 3;
                                            }
                                            i6 = i8;
                                        } else {
                                            i = i8;
                                        }
                                        int iE3 = e(charSequence, i, 3);
                                        if (iE3 != 0) {
                                            i3 = iE3;
                                        } else if (!z2) {
                                            i6 = i;
                                        }
                                        if (i3 > 0) {
                                            i6 = i + 1;
                                            iCharAt += (charSequence.charAt(i) - '0') * 100;
                                            if (i3 > 1) {
                                                int i9 = i + 2;
                                                iCharAt += (charSequence.charAt(i6) - '0') * 10;
                                                if (i3 > 2) {
                                                    i6 = i + 3;
                                                    iCharAt += charSequence.charAt(i9) - '0';
                                                } else {
                                                    i6 = i9;
                                                }
                                            }
                                        }
                                    } else {
                                        i6 = i8;
                                    }
                                }
                            }
                        } else {
                            i6 = i72;
                        }
                    }
                }
                if (z) {
                    iCharAt = -iCharAt;
                }
                fgpzVar.e(Integer.valueOf(iCharAt));
                return i6;
            }
            i = i4;
        }
        return ~i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final void d(Appendable appendable, long j, fgmq fgmqVar, int i, fgmz fgmzVar, Locale locale) throws IOException {
        int i2;
        int i3;
        if (fgmzVar == null) {
            return;
        }
        if (i == 0) {
            String str = this.a;
            if (str != null) {
                appendable.append(str);
                return;
            }
            i = 0;
        }
        if (i >= 0) {
            appendable.append('+');
        } else {
            appendable.append('-');
            i = -i;
        }
        int i4 = i / 3600000;
        fgqb.b(appendable, i4, 2);
        int i5 = i - (i4 * 3600000);
        int i6 = i5 != 0 ? i5 : 0;
        boolean z = this.c;
        if (z) {
            appendable.append(':');
        }
        int i7 = i6 / 60000;
        fgqb.b(appendable, i7, 2);
        int i8 = this.d;
        if (i8 == 2 || (i2 = i6 - (i7 * 60000)) == 0) {
            return;
        }
        int i9 = i2 / 1000;
        if (z) {
            appendable.append(':');
        }
        fgqb.b(appendable, i9, 2);
        if (i8 == 3 || (i3 = i2 - (i9 * 1000)) == 0) {
            return;
        }
        if (z) {
            appendable.append('.');
        }
        fgqb.b(appendable, i3, 3);
    }
}
