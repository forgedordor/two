package defpackage;

import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhdg extends fhdn {
    private final Method a;
    private final int b;
    private final String c;
    private final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhdg(Method method, int i, String str, boolean z) {
        this.a = method;
        this.b = i;
        str.getClass();
        this.c = str;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0090 A[LOOP:2: B:46:0x008a->B:48:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00df  */
    @Override // defpackage.fhdn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fhds fhdsVar, Object obj) {
        String strN;
        String strReplace;
        int i;
        char c;
        if (obj == null) {
            throw fhef.d(this.a, this.b, "Path parameter \"" + this.c + "\" value must not be null.", new Object[0]);
        }
        String str = this.c;
        boolean z = this.d;
        String string = obj.toString();
        if (fhdsVar.e == null) {
            throw new AssertionError();
        }
        int length = string.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = string.codePointAt(iCharCount);
            int i2 = 47;
            int i3 = -1;
            if (iCodePointAt >= 32 && iCodePointAt < 127 && " \"<>^`{}|\\?#".indexOf(iCodePointAt) == -1) {
                if (z || !(iCodePointAt == 47 || iCodePointAt == 37)) {
                    iCharCount += Character.charCount(iCodePointAt);
                } else {
                    z = false;
                }
            }
            ffez ffezVar = new ffez();
            ffezVar.V(string, 0, iCharCount);
            ffez ffezVar2 = null;
            while (iCharCount < length) {
                int iCodePointAt2 = string.codePointAt(iCharCount);
                if (z) {
                    if (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12) {
                        if (iCodePointAt2 == 13) {
                            iCodePointAt2 = 13;
                        }
                    }
                    c = '%';
                } else if (iCodePointAt2 < 32 || iCodePointAt2 >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt2) != i3) {
                    i = iCodePointAt2;
                    if (ffezVar2 == null) {
                        ffezVar2 = new ffez();
                    }
                    ffezVar2.W(iCodePointAt2);
                    while (!ffezVar2.E()) {
                        byte bD = ffezVar2.d();
                        ffezVar.P(37);
                        char[] cArr = fhds.a;
                        ffezVar.P(cArr[(bD & 255) >> 4]);
                        ffezVar.P(cArr[bD & 15]);
                    }
                    c = '%';
                    iCodePointAt2 = i;
                } else {
                    if (!z) {
                        if (iCodePointAt2 != i2) {
                            if (iCodePointAt2 == 37) {
                                i = 37;
                            }
                        }
                        if (ffezVar2 == null) {
                        }
                        ffezVar2.W(iCodePointAt2);
                        while (!ffezVar2.E()) {
                        }
                        c = '%';
                        iCodePointAt2 = i;
                    }
                    ffezVar.W(iCodePointAt2);
                    c = '%';
                }
                iCharCount += Character.charCount(iCodePointAt2);
                i2 = 47;
                i3 = -1;
            }
            strN = ffezVar.n();
            strReplace = fhdsVar.e.replace(a.a(str, "{", "}"), strN);
            if (!fhds.b.matcher(strReplace).matches()) {
                throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): ".concat(String.valueOf(string)));
            }
            fhdsVar.e = strReplace;
            return;
        }
        strN = string;
        strReplace = fhdsVar.e.replace(a.a(str, "{", "}"), strN);
        if (!fhds.b.matcher(strReplace).matches()) {
        }
    }
}
