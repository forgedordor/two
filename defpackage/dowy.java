package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dowy {
    public final dpxd a;
    public final dpxd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dowy(dpxd dpxdVar, dpxd dpxdVar2) {
        this.a = dpxdVar;
        this.b = dpxdVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dowy)) {
            return false;
        }
        dowy dowyVar = (dowy) obj;
        return fdbq.f(this.a, dowyVar.a) && fdbq.f(this.b, dowyVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + ((dpxb) this.b).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Tint(background=" + this.a + ", icon=" + this.b + ")";
    }
}
