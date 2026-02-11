package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzmq implements bzmx {
    private final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzmq(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzmx
    public final void a(embz embzVar) {
        embzVar.copyOnWrite();
        emca emcaVar = (emca) embzVar.instance;
        emca emcaVar2 = emca.a;
        emcaVar.b |= 64;
        String str = this.a;
        if (str == null) {
            str = "";
        }
        emcaVar.i = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzmx
    public final void c(bmoy bmoyVar) {
        bmoyVar.g(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bzmq) && fdbq.f(this.a, ((bzmq) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BugleId(bugleId=" + this.a + ")";
    }

    @Override // defpackage.bzmx
    public final /* synthetic */ void b(emcw emcwVar) {
    }
}
