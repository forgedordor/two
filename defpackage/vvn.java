package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vvn implements vvp, dlti {
    public final vvl a;
    public final dltn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vvn(vvl vvlVar, dltn dltnVar) {
        dltnVar.getClass();
        this.a = vvlVar;
        this.b = dltnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vvs
    public final vvl a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vvn)) {
            return false;
        }
        vvn vvnVar = (vvn) obj;
        return fdbq.f(this.a, vvnVar.a) && fdbq.f(this.b, vvnVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlti
    public final Object fp() {
        return this.b.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Resolved(instanceId=" + this.a + ", attachment=" + this.b.fq() + ")";
    }
}
