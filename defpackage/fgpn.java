package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
abstract class fgpn implements fgqf, fgqd {
    protected final fgmu a;
    protected final int b;
    protected final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgpn(fgmu fgmuVar, int i, boolean z) {
        this.a = fgmuVar;
        this.b = i;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x002e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int c(fgpz fgpzVar, CharSequence charSequence, int i) {
        int i2;
        int i3;
        char cCharAt;
        int iMin = Math.min(this.b, charSequence.length() - i);
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        boolean z2 = false;
        while (i5 < iMin) {
            char cCharAt2 = charSequence.charAt(i + i5);
            if (i5 == 0) {
                if (cCharAt2 == '-') {
                    if (this.c) {
                        i5 = 0;
                    } else {
                        z = cCharAt2 == '-';
                        z2 = cCharAt2 == '+';
                        if (iMin <= 1 || (cCharAt = charSequence.charAt(i + 1)) < '0' || cCharAt > '9') {
                            break;
                        }
                        iMin = Math.min(iMin + 1, charSequence.length() - i);
                        i5 = 1;
                    }
                } else if (cCharAt2 == '+') {
                    cCharAt2 = '+';
                    if (this.c) {
                    }
                } else {
                    i5 = 0;
                }
            }
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            i5++;
        }
        i4 = i5;
        if (i4 != 0) {
            if (i4 >= 9) {
                i2 = i4 + i;
                i3 = z2 ? Integer.parseInt(charSequence.subSequence(i + 1, i2).toString()) : Integer.parseInt(charSequence.subSequence(i, i2).toString());
            } else {
                int i6 = (z || z2) ? i + 1 : i;
                try {
                    int iCharAt = charSequence.charAt(i6) - '0';
                    i2 = i4 + i;
                    for (int i7 = i6 + 1; i7 < i2; i7++) {
                        iCharAt = (((iCharAt << 3) + (iCharAt + iCharAt)) + charSequence.charAt(i7)) - 48;
                    }
                    i3 = z ? -iCharAt : iCharAt;
                } catch (StringIndexOutOfBoundsException unused) {
                }
            }
            fgpzVar.d(this.a, i3);
            return i2;
        }
        return ~i;
    }
}
