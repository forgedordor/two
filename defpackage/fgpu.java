package defpackage;

import java.io.IOException;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgpu implements fgqf, fgqd {
    private final fgmu a;
    private final int b;
    private final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgpu(fgmu fgmuVar, int i, boolean z) {
        this.a = fgmuVar;
        this.b = i;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int a() {
        return this.c ? 4 : 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final int b() {
        return 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:76:0x003b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0038 A[SYNTHETIC] */
    @Override // defpackage.fgqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(fgpz fgpzVar, CharSequence charSequence, int i) throws NumberFormatException {
        int i2;
        int i3;
        int length = charSequence.length() - i;
        if (this.c) {
            int i4 = 0;
            boolean z = false;
            boolean z2 = false;
            while (i4 < length) {
                char cCharAt = charSequence.charAt(i + i4);
                if (i4 == 0) {
                    if (cCharAt == '-') {
                        z2 = cCharAt == '-';
                        if (z2) {
                            i++;
                            length--;
                            z = true;
                        } else {
                            i4 = 1;
                            z = true;
                        }
                    } else if (cCharAt != '+') {
                        i4 = 0;
                    }
                    if (z2) {
                    }
                }
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i4++;
            }
            if (i4 == 0) {
                return ~i;
            }
            if (z || i4 != 2) {
                if (i4 >= 9) {
                    i2 = i4 + i;
                    i3 = Integer.parseInt(charSequence.subSequence(i, i2).toString());
                } else {
                    try {
                        int iCharAt = charSequence.charAt(z2 ? i + 1 : i) - '0';
                        i2 = i4 + i;
                        for (int i5 = r0 + 1; i5 < i2; i5++) {
                            iCharAt = (((iCharAt << 3) + (iCharAt + iCharAt)) + charSequence.charAt(i5)) - 48;
                        }
                        i3 = z2 ? -iCharAt : iCharAt;
                    } catch (StringIndexOutOfBoundsException unused) {
                        return ~i;
                    }
                }
                fgpzVar.d(this.a, i3);
                return i2;
            }
        } else if (Math.min(2, length) < 2) {
            return ~i;
        }
        char cCharAt2 = charSequence.charAt(i);
        if (cCharAt2 < '0' || cCharAt2 > '9') {
            return ~i;
        }
        int i6 = cCharAt2 - '0';
        char cCharAt3 = charSequence.charAt(i + 1);
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            return ~i;
        }
        int i7 = (((i6 << 3) + (i6 + i6)) + cCharAt3) - 48;
        int i8 = this.b;
        int i9 = i8 - 50;
        int i10 = i9 >= 0 ? i9 % 100 : ((i8 - 49) % 100) + 99;
        fgpzVar.d(this.a, i7 + ((i9 + (i7 < i10 ? 100 : 0)) - i10));
        return i + 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final void d(Appendable appendable, long j, fgmq fgmqVar, int i, fgmz fgmzVar, Locale locale) throws IOException {
        int i2;
        try {
            int iA = this.a.a(fgmqVar).a(j);
            if (iA < 0) {
                iA = -iA;
            }
            i2 = iA % 100;
        } catch (RuntimeException unused) {
            i2 = -1;
        }
        if (i2 >= 0) {
            fgqb.b(appendable, i2, 2);
        } else {
            appendable.append((char) 65533);
            appendable.append((char) 65533);
        }
    }
}
