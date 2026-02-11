package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajlf extends Exception {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajlf() {
        super("Compose constraint violated because: SELFIDENTITY_UNAVAILABLE.");
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof ajlf) && ((ajlf) obj).a == this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ajlf(int i, String str) {
        super(str);
        this.a = i;
    }
}
