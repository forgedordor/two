package defpackage;

import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgru {
    public static final char[] a = {',', ';'};
    public static final HashMap b = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new fgrl();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void a(Appendable appendable, String str, fgrl fgrlVar, boolean z, boolean z2, boolean z3, boolean z4) throws IOException {
        ThreadLocal threadLocal = fgrlVar.b;
        fgrt fgrtVar = fgrlVar.a;
        CharsetEncoder charsetEncoderA = (CharsetEncoder) threadLocal.get();
        if (charsetEncoderA == null) {
            charsetEncoderA = fgrlVar.a();
        }
        int i = fgrlVar.f;
        int length = str.length();
        int iCharCount = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (z2) {
                if (!fgre.i(iCodePointAt)) {
                    if (z5) {
                        appendable.append(' ');
                        z6 = true;
                        z5 = false;
                    } else {
                        z6 = true;
                    }
                    z7 = false;
                    if (iCodePointAt >= 65536) {
                    }
                } else if ((!z3 || z6) && !z7) {
                    if (z4) {
                        z5 = true;
                    } else {
                        appendable.append(' ');
                        z7 = true;
                    }
                }
            } else if (iCodePointAt >= 65536) {
                char c = (char) iCodePointAt;
                if (c == '\t' || c == '\n' || c == '\r') {
                    appendable.append(c);
                } else if (c != '\"') {
                    if (c == '&') {
                        appendable.append("&amp;");
                    } else if (c != '<') {
                        if (c != '>') {
                            if (c != 160) {
                                if (c >= ' ') {
                                    int i2 = i - 1;
                                    if (i == 0) {
                                        throw null;
                                    }
                                    if (i2 == 0 ? c >= 128 : !(i2 == 1 || charsetEncoderA.canEncode(c))) {
                                        b(appendable, fgrtVar, iCodePointAt);
                                    } else {
                                        appendable.append(c);
                                    }
                                }
                            } else if (fgrtVar != fgrt.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (z) {
                            appendable.append(c);
                        } else {
                            appendable.append("&gt;");
                        }
                    } else if (!z || fgrtVar == fgrt.xhtml) {
                        appendable.append("&lt;");
                    } else {
                        int i3 = fgrlVar.g;
                        appendable.append(c);
                    }
                } else if (z) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c);
                }
            } else {
                String str2 = new String(Character.toChars(iCodePointAt));
                if (charsetEncoderA.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    b(appendable, fgrtVar, iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void b(Appendable appendable, fgrt fgrtVar, int i) throws IOException {
        String str;
        int iBinarySearch = Arrays.binarySearch(fgrtVar.f, i);
        if (iBinarySearch >= 0) {
            String[] strArr = fgrtVar.g;
            if (iBinarySearch < strArr.length - 1) {
                int i2 = iBinarySearch + 1;
                str = fgrtVar.f[i2] == i ? strArr[i2] : strArr[iBinarySearch];
            }
        } else {
            str = "";
        }
        if ("".equals(str)) {
            appendable.append("&#x").append(Integer.toHexString(i)).append(';');
        } else {
            appendable.append('&').append(str).append(';');
        }
    }
}
