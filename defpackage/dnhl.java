package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnhl {
    public final dnih a;
    public final dnhq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnhl(dnih dnihVar, dnhq dnhqVar) {
        dnihVar.getClass();
        dnhqVar.getClass();
        this.a = dnihVar;
        this.b = dnhqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnhl)) {
            return false;
        }
        dnhl dnhlVar = (dnhl) obj;
        return fdbq.f(this.a, dnhlVar.a) && fdbq.f(this.b, dnhlVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DraftController(textController=" + this.a + ", attachmentsController=" + this.b + ")";
    }
}
