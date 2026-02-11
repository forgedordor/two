package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class culr {
    private final culo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public culr(culo culoVar) {
        this.a = culoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ culp a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (culp) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        culo culoVar = this.a;
        culoVar.copyOnWrite();
        culp culpVar = (culp) culoVar.instance;
        culp culpVar2 = culp.a;
        culpVar.b |= 1;
        culpVar.c = z;
    }
}
