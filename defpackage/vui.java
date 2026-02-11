package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vui {
    public final ejxm a;
    public final vvr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vui(ejxm ejxmVar, vvr vvrVar) {
        this.a = ejxmVar;
        this.b = vvrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vui)) {
            return false;
        }
        vui vuiVar = (vui) obj;
        return fdbq.f(this.a, vuiVar.a) && fdbq.f(this.b, vuiVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        ejxm ejxmVar = this.a;
        return ((ejxmVar == null ? 0 : ejxmVar.hashCode()) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AddRenderingState(addStartStopwatch=" + this.a + ", attachment=" + this.b + ")";
    }
}
