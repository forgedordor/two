package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nxp implements Comparable {
    public final int a;
    public final nxk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nxp(int i, nxk nxkVar) {
        this.a = i;
        this.b = nxkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.a, ((nxp) obj).a);
    }
}
