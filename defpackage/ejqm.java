package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ejqm {
    private final Map a = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(String str, String str2, String str3) {
        Map map = this.a;
        Map map2 = (Map) map.get(str);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(str, map2);
        }
        map2.put(str2, str3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0130 A[EDGE_INSN: B:97:0x0130->B:59:0x0130 BREAK  A[LOOP:4: B:48:0x00fe->B:58:0x0121], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ejql a(CharSequence charSequence, CharSequence charSequence2) {
        int i;
        ejql ejqlVar = new ejql();
        ejqlVar.a = charSequence.length() - 1;
        while (true) {
            int i2 = ejqlVar.a;
            if (i2 < 0 || !Character.isWhitespace(charSequence.charAt(i2))) {
                break;
            }
            ejqlVar.a--;
        }
        ejqlVar.b = 0;
        while (ejqlVar.b < charSequence2.length() && Character.isWhitespace(charSequence2.charAt(ejqlVar.b))) {
            ejqlVar.b++;
        }
        if (ejqlVar.a < 0 || ejqlVar.b == charSequence2.length()) {
            return null;
        }
        int length = charSequence.length();
        int i3 = ejqlVar.a;
        String str = String.format("%c%s%c", Integer.valueOf(Character.codePointBefore(charSequence, i3 + 1)), ((length - i3) + ejqlVar.b) + (-1) > 0 ? " " : "", Integer.valueOf(Character.codePointAt(charSequence2, ejqlVar.b)));
        Map map = (Map) this.a.get(str);
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            int iIndexOf = str2.indexOf(str) - 1;
            int length2 = str.length() + iIndexOf;
            ejqlVar.c = ejqlVar.a - 1;
            while (iIndexOf >= 0 && ejqlVar.c >= 0) {
                int iCodePointBefore = str2.codePointBefore(iIndexOf + 1);
                int iCodePointBefore2 = Character.codePointBefore(charSequence, ejqlVar.c + 1);
                if (iCodePointBefore == 124) {
                    if (Character.isLetterOrDigit(iCodePointBefore2)) {
                        iCodePointBefore = 124;
                    } else {
                        continue;
                        iIndexOf -= Character.charCount(iCodePointBefore2);
                        ejqlVar.c -= Character.charCount(iCodePointBefore2);
                    }
                }
                if (iCodePointBefore != iCodePointBefore2) {
                    break;
                }
                iIndexOf -= Character.charCount(iCodePointBefore2);
                ejqlVar.c -= Character.charCount(iCodePointBefore2);
            }
            if (ejqlVar.c < 0 && iIndexOf >= 0 && str2.charAt(iIndexOf) == '|') {
                iIndexOf--;
            }
            if (iIndexOf < 0) {
                int iCharCount = length2 + 1;
                ejqlVar.d = ejqlVar.b + 1;
                while (iCharCount < str2.length() && ejqlVar.d < charSequence2.length()) {
                    int iCodePointAt = str2.codePointAt(iCharCount);
                    int iCodePointAt2 = Character.codePointAt(charSequence2, ejqlVar.d);
                    if (iCodePointAt != 124) {
                        if (iCodePointAt == iCodePointAt2) {
                            break;
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        ejqlVar.d += Character.charCount(iCodePointAt2);
                    } else if (Character.isLetterOrDigit(iCodePointAt2)) {
                        iCodePointAt = 124;
                        if (iCodePointAt == iCodePointAt2) {
                        }
                    } else {
                        continue;
                        iCharCount += Character.charCount(iCodePointAt2);
                        ejqlVar.d += Character.charCount(iCodePointAt2);
                    }
                }
                if (ejqlVar.d == charSequence2.length() && iCharCount < str2.length() && str2.charAt(iCharCount) == '|') {
                    ejqlVar.d++;
                    iCharCount++;
                }
                if (iCharCount >= str2.length()) {
                    if (str2.charAt(0) == '|' && (i = ejqlVar.c) >= 0) {
                        ejqlVar.c = i + 1;
                    }
                    if (str2.charAt(str2.length() - 1) == '|') {
                        ejqlVar.d--;
                    }
                    ejqlVar.a++;
                    ejqlVar.e = (String) entry.getValue();
                    return ejqlVar;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(String str, String str2) {
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0 && iIndexOf < str.length() - 1) {
            c(str.substring(str.offsetByCodePoints(iIndexOf, -1), str.offsetByCodePoints(iIndexOf, 2)), str, str2);
            return;
        }
        int iOffsetByCodePoints = str.offsetByCodePoints(str.length(), -1);
        int iOffsetByCodePoints2 = 0;
        while (iOffsetByCodePoints2 < iOffsetByCodePoints) {
            c(str.substring(iOffsetByCodePoints2, str.offsetByCodePoints(iOffsetByCodePoints2, 2)), str, str2);
            iOffsetByCodePoints2 = str.offsetByCodePoints(iOffsetByCodePoints2, 1);
        }
    }
}
