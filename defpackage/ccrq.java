package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccrq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                Character chValueOf = sb.length() == 0 ? null : Character.valueOf(sb.charAt(sb.length() - 1));
                if (chValueOf == null || chValueOf.charValue() != '_') {
                    if (sb.length() > 0) {
                        sb.append('_');
                    }
                    sb.append(cCharAt);
                }
            } else {
                sb.append(cCharAt);
            }
        }
        String upperCase = sb.toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }
}
