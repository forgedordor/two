package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctbi {
    public final ctbe a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctbi(ctbe ctbeVar) {
        this.a = ctbeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ ctbg a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (ctbg) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        ctbe ctbeVar = this.a;
        ctbeVar.copyOnWrite();
        ctbg ctbgVar = (ctbg) ctbeVar.instance;
        ctbg ctbgVar2 = ctbg.a;
        ctbgVar.d = ctbf.a(i);
    }
}
