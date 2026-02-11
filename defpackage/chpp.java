package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chpp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ chpo a(chpn chpnVar) {
        evsn evsnVarBuild = chpnVar.build();
        evsnVarBuild.getClass();
        return (chpo) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(long j, chpn chpnVar) {
        chpnVar.copyOnWrite();
        chpo chpoVar = (chpo) chpnVar.instance;
        chpo chpoVar2 = chpo.a;
        chpoVar.b |= 1;
        chpoVar.d = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(String str, chpn chpnVar) {
        chpnVar.copyOnWrite();
        chpo chpoVar = (chpo) chpnVar.instance;
        chpo chpoVar2 = chpo.a;
        chpoVar.c = str;
    }
}
