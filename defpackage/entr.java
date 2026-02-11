package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class entr {
    public final entd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public entr(entd entdVar) {
        this.a = entdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ ente a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (ente) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        entd entdVar = this.a;
        entdVar.copyOnWrite();
        ente enteVar = (ente) entdVar.instance;
        ente enteVar2 = ente.a;
        enteVar.b |= 16;
        enteVar.g = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        entd entdVar = this.a;
        entdVar.copyOnWrite();
        ente enteVar = (ente) entdVar.instance;
        ente enteVar2 = ente.a;
        enteVar.b |= 8;
        enteVar.f = z;
    }
}
