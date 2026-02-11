package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evgc {
    public final evfw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evgc(evfw evfwVar) {
        this.a = evfwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ evfx a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (evfx) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evhs b() {
        evhs evhsVar = ((evfx) this.a.instance).d;
        if (evhsVar == null) {
            evhsVar = evhs.a;
        }
        evhsVar.getClass();
        return evhsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(evhs evhsVar) {
        evfw evfwVar = this.a;
        evfwVar.copyOnWrite();
        evfx evfxVar = (evfx) evfwVar.instance;
        evfx evfxVar2 = evfx.a;
        evfxVar.d = evhsVar;
        evfxVar.b |= 2;
    }
}
