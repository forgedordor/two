package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpbs {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str) {
        return b(true, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(boolean z, String str) {
        if (!z || str == null || str.length() <= 4) {
            return str;
        }
        cqce cqceVar = cmvy.a;
        return alwh.i(str) ? str.substring(0, 4) : str.substring(str.length() - 4);
    }
}
