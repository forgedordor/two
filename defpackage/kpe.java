package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kpe implements iwc {
    public final kow a;
    public final fdap b;
    private final Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kpe(kow kowVar, fdap fdapVar) {
        this.a = kowVar;
        this.b = fdapVar;
        this.c = kowVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iwc
    public final Object e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof kpe)) {
            return false;
        }
        kpe kpeVar = (kpe) obj;
        return fdbq.f(this.a.a, kpeVar.a.a) && this.b == kpeVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.a.hashCode() * 31) + this.b.hashCode();
    }
}
