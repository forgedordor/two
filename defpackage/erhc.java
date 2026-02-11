package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erhc {
    public static final erhc a = new erhc("SHA1");
    public static final erhc b = new erhc("SHA224");
    public static final erhc c = new erhc("SHA256");
    public static final erhc d = new erhc("SHA384");
    public static final erhc e = new erhc("SHA512");
    private final String f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private erhc(String str) {
        this.f = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.f;
    }
}
