package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xuy {
    public final evxw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xuy(evxw evxwVar) {
        this.a = evxwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xuy) && fdbq.f(this.a, ((xuy) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        evxw evxwVar = this.a;
        if (evxwVar == null) {
            return 0;
        }
        return evxwVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EffectUiData(effect=" + this.a + ")";
    }
}
