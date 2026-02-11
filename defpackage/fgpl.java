package defpackage;

import java.io.IOException;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgpl implements fgqf, fgqd {
    protected final int a;
    protected final int b;
    private final fgmu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgpl(fgmu fgmuVar, int i, int i2) {
        this.c = fgmuVar;
        this.a = i;
        this.b = i2 > 18 ? 18 : i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int c(fgpz fgpzVar, CharSequence charSequence, int i) {
        fgms fgmsVarA = this.c.a(fgpzVar.a);
        int iMin = Math.min(this.b, charSequence.length() - i);
        long jC = fgmsVarA.q().c() * 10;
        int i2 = 0;
        long j = 0;
        while (i2 < iMin) {
            char cCharAt = charSequence.charAt(i + i2);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            jC /= 10;
            j += (cCharAt - '0') * jC;
            i2++;
        }
        long j2 = j / 10;
        if (i2 == 0 || j2 > 2147483647L) {
            return ~i;
        }
        int i3 = i + i2;
        fgpzVar.c().c(new fgoy(fgmu.x, fgow.a, fgmsVarA.q()), (int) j2);
        return i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0 A[ADDED_TO_REGION, LOOP:4: B:48:0x00d0->B:49:0x00d2, LOOP_START, PHI: r12
      0x00d0: PHI (r12v5 int) = (r12v4 int), (r12v6 int) binds: [B:47:0x00ce, B:49:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fgqf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Appendable appendable, long j, fgmq fgmqVar, int i, fgmz fgmzVar, Locale locale) throws IOException {
        long j2;
        fgms fgmsVarA = this.c.a(fgmqVar);
        int i2 = this.a;
        try {
            long jF = fgmsVarA.f(j);
            if (jF == 0) {
                while (true) {
                    i2--;
                    if (i2 < 0) {
                        return;
                    } else {
                        appendable.append('0');
                    }
                }
            } else {
                long jC = fgmsVarA.q().c();
                int i3 = this.b;
                while (true) {
                    switch (i3) {
                        case 1:
                            j2 = 10;
                            break;
                        case 2:
                            j2 = 100;
                            break;
                        case 3:
                            j2 = 1000;
                            break;
                        case 4:
                            j2 = 10000;
                            break;
                        case 5:
                            j2 = 100000;
                            break;
                        case 6:
                            j2 = 1000000;
                            break;
                        case 7:
                            j2 = 10000000;
                            break;
                        case 8:
                            j2 = 100000000;
                            break;
                        case 9:
                            j2 = 1000000000;
                            break;
                        case 10:
                            j2 = 10000000000L;
                            break;
                        case 11:
                            j2 = 100000000000L;
                            break;
                        case 12:
                            j2 = 1000000000000L;
                            break;
                        case 13:
                            j2 = 10000000000000L;
                            break;
                        case 14:
                            j2 = 100000000000000L;
                            break;
                        case 15:
                            j2 = 1000000000000000L;
                            break;
                        case 16:
                            j2 = 10000000000000000L;
                            break;
                        case 17:
                            j2 = 100000000000000000L;
                            break;
                        case 18:
                            j2 = 1000000000000000000L;
                            break;
                        default:
                            j2 = 1;
                            break;
                    }
                    if ((jC * j2) / j2 == jC) {
                        long j3 = (jF * j2) / jC;
                        long j4 = i3;
                        long j5 = new long[]{j3, j4}[0];
                        String string = (2147483647L & j5) == j5 ? Integer.toString((int) j5) : Long.toString(j5);
                        int i4 = (int) j4;
                        int length = string.length();
                        while (length < i4) {
                            appendable.append('0');
                            i2--;
                            i4--;
                        }
                        if (i2 < i4) {
                            while (i2 < i4 && length > 1) {
                                int i5 = length - 1;
                                if (string.charAt(i5) == '0') {
                                    i4--;
                                    length = i5;
                                } else if (length < string.length()) {
                                    for (int i6 = 0; i6 < length; i6++) {
                                        appendable.append(string.charAt(i6));
                                    }
                                    return;
                                }
                            }
                            if (length < string.length()) {
                            }
                        }
                        appendable.append(string);
                        return;
                    }
                    i3--;
                }
            }
        } catch (RuntimeException unused) {
            fgpw.b(appendable, i2);
        }
    }
}
