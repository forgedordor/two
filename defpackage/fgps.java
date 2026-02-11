package defpackage;

import java.io.IOException;
import java.util.Locale;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgps implements fgqf, fgqd {
    private final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgps(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int a() {
        return this.a == 1 ? 4 : 20;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqf
    public final int b() {
        return this.a == 1 ? 4 : 20;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgqd
    public final int c(fgpz fgpzVar, CharSequence charSequence, int i) {
        Map map = fgmw.a;
        String str = null;
        for (String str2 : map.keySet()) {
            if (fgpw.c(charSequence, i, str2) && (str == null || str2.length() > str.length())) {
                str = str2;
            }
        }
        if (str == null) {
            return ~i;
        }
        fgpzVar.f((fgmz) map.get(str));
        return i + str.length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088 A[PHI: r7
      0x0088: PHI (r7v11 java.lang.String) = (r7v7 java.lang.String), (r7v16 java.lang.String) binds: [B:38:0x007d, B:21:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fgqf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Appendable appendable, long j, fgmq fgmqVar, int i, fgmz fgmzVar, Locale locale) throws IOException {
        String str;
        String strH;
        if (fgmzVar == null) {
            strH = "";
        } else {
            long j2 = j - i;
            if (this.a != 0) {
                if (locale == null) {
                    locale = Locale.getDefault();
                }
                String strG = fgmzVar.g(j2);
                if (strG == null) {
                    strH = fgmzVar.c;
                } else {
                    fgqn fgqnVar = fgmz.d;
                    if (fgqnVar instanceof fgqn) {
                        String[] strArrB = fgqnVar.b(locale, fgmzVar.c, fgmzVar.l(j2));
                        str = strArrB == null ? null : strArrB[0];
                        strH = str != null ? fgmz.h(fgmzVar.a(j2)) : str;
                    } else {
                        String[] strArrA = fgqnVar.a(locale, fgmzVar.c, strG);
                        if (strArrA != null) {
                            str = strArrA[0];
                        }
                        if (str != null) {
                        }
                    }
                }
            } else {
                if (locale == null) {
                    locale = Locale.getDefault();
                }
                String strG2 = fgmzVar.g(j2);
                if (strG2 == null) {
                    strH = fgmzVar.c;
                } else {
                    fgqn fgqnVar2 = fgmz.d;
                    if (fgqnVar2 instanceof fgqn) {
                        String[] strArrB2 = fgqnVar2.b(locale, fgmzVar.c, fgmzVar.l(j2));
                        str = strArrB2 == null ? null : strArrB2[1];
                        if (str != null) {
                            strH = fgmz.h(fgmzVar.a(j2));
                        }
                    } else {
                        String[] strArrA2 = fgqnVar2.a(locale, fgmzVar.c, strG2);
                        if (strArrA2 != null) {
                            str = strArrA2[1];
                        }
                        if (str != null) {
                        }
                    }
                }
            }
        }
        appendable.append(strH);
    }
}
