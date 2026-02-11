package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vuj {
    public final ejxm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vuj(ejxm ejxmVar) {
        this.a = ejxmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vuj) && fdbq.f(this.a, ((vuj) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        ejxm ejxmVar = this.a;
        if (ejxmVar == null) {
            return 0;
        }
        return ejxmVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AddingState(addStartStopwatch=" + this.a + ")";
    }
}
