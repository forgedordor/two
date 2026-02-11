package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fgth extends fguu {
    String a;
    String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgth(String str, String str2) {
        this(str, str2, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fgth(String str, String str2, boolean z) {
        boolean z2;
        fgqz.e(str);
        fgqz.e(str2);
        this.a = fgrb.b(str);
        if (!str2.startsWith("'") || !str2.endsWith("'")) {
            z2 = false;
            if (str2.startsWith("\"") && str2.endsWith("\"")) {
                z2 = true;
            }
        }
        str2 = z2 ? str2.substring(1, str2.length() - 1) : str2;
        String strA = (!z && z2) ? fgrb.a(str2) : fgrb.b(str2);
        this.b = strA;
    }
}
