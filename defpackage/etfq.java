package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etfq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        int length;
        int length2 = str.length();
        int iCharCount = 0;
        int i = 0;
        while (i != length2) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt <= '~') {
                if (cCharAt < ' ') {
                    if (cCharAt >= 55296) {
                        if (cCharAt <= 57343) {
                            int iCodePointAt = Character.codePointAt(str, i);
                            if (iCodePointAt >= 65536 && (iCodePointAt & 65534) != 65534) {
                                i += 2;
                            }
                        } else if (cCharAt >= 64976 && (cCharAt <= 65007 || cCharAt >= 65534)) {
                        }
                        length = str.length();
                        StringBuilder sb = new StringBuilder(length);
                        while (iCharCount < length) {
                        }
                        return sb.toString();
                    }
                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t' && cCharAt != '\f') {
                        length = str.length();
                        StringBuilder sb2 = new StringBuilder(length);
                        while (iCharCount < length) {
                            char cCharAt2 = str.charAt(iCharCount);
                            if (b(cCharAt2)) {
                                sb2.append(cCharAt2);
                                iCharCount++;
                            } else {
                                int iCodePointAt2 = Character.codePointAt(str, iCharCount);
                                sb2.appendCodePoint(true != b(iCodePointAt2) ? 65533 : iCodePointAt2);
                                iCharCount += Character.charCount(iCodePointAt2);
                            }
                        }
                        return sb2.toString();
                    }
                }
                i = i2;
            } else {
                if (cCharAt >= 55296 || cCharAt < 160) {
                }
                i = i2;
            }
        }
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(int i) {
        return i <= 126 ? i >= 32 || i == 10 || i == 13 || i == 9 || i == 12 : i < 55296 ? i >= 160 : i < 64976 ? i > 57343 : i > 65007 && (i & 65534) != 65534 && i <= 1114111;
    }
}
