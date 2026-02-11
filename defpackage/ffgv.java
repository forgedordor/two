package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffgv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("--") ? str.substring(2) : str.startsWith("-") ? str.substring(1) : str;
    }
}
