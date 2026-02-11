package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvdg {
    public String a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvdg(int i) {
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof bvdg)) {
            return false;
        }
        String str = this.a;
        return str != null ? fdbq.f(str, ((bvdg) obj).a) : this.b == ((bvdg) obj).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        return str != null ? str.hashCode() : this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str = this.a;
        return str == null ? String.valueOf(this.b) : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public bvdg(String str) {
        this.b = -1;
        this.a = str;
    }
}
