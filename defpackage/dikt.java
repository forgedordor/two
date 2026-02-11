package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dikt implements diky {
    public final String a;
    private final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dikt(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dilm
    public final String e() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dikt)) {
            return false;
        }
        dikt diktVar = (dikt) obj;
        return fdbq.f(this.a, diktVar.a) && fdbq.f(this.b, diktVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Downloadable(fileSizeString=" + this.a + ", contentDescription=" + this.b + ")";
    }
}
