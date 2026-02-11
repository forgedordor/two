package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erai {
    public static final erai a = new erai("COMPRESSED");
    public static final erai b = new erai("UNCOMPRESSED");
    public static final erai c = new erai("LEGACY_UNCOMPRESSED");
    private final String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private erai(String str) {
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.d;
    }
}
