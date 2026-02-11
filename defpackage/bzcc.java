package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzcc implements bzca {
    public final String a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzcc(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzca
    public final String a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bzcc)) {
            return false;
        }
        bzcc bzccVar = (bzcc) obj;
        return fdbq.f(this.a, bzccVar.a) && this.b == bzccVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "InsertionResult(cmsId=" + this.a + ", didAlreadyExist=" + this.b + ")";
    }
}
