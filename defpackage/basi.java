package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class basi extends basf {
    public static final basi a = new basi(null);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private basi(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static basi a(String str) {
        return str == null ? a : new basi(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FeatureNameType: ".concat(String.valueOf(this.b));
    }
}
