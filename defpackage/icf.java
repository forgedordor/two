package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class icf implements ics {
    public final ics a;
    public final ics b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public icf(ics icsVar, ics icsVar2) {
        this.a = icsVar;
        this.b = icsVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final /* synthetic */ ics a(ics icsVar) {
        return icn.a(this, icsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final Object b(Object obj, fdat fdatVar) {
        return this.b.b(this.a.b(obj, fdatVar), fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ics
    public final boolean c(fdap fdapVar) {
        return this.a.c(fdapVar) && this.b.c(fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof icf)) {
            return false;
        }
        icf icfVar = (icf) obj;
        return fdbq.f(this.a, icfVar.a) && fdbq.f(this.b, icfVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "[" + ((String) b("", ice.a)) + ']';
    }
}
