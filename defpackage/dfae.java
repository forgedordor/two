package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes4.dex */
public enum dfae {
    FULL("full"),
    PARTIAL("partial"),
    DELETED("deleted"),
    NONE("none");

    public final String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    dfae(String str) {
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfae a(String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        for (dfae dfaeVar : values()) {
            if (dfaeVar.e.equals(lowerCase)) {
                return dfaeVar;
            }
        }
        return NONE;
    }
}
