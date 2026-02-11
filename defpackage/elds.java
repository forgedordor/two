package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class elds {
    public static final elds a = new elds("about:invalid#zGuavaz");
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public elds(String str) {
        str.getClass();
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof elds) {
            return this.b.equals(((elds) obj).b);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode() ^ 18288376;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SafeUrl{" + this.b + "}";
    }
}
