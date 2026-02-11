package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erpv {
    public static final erpv a = new erpv("SHA256");
    public static final erpv b = new erpv("SHA384");
    public static final erpv c = new erpv("SHA512");
    private final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private erpv(String str) {
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.d;
    }
}
