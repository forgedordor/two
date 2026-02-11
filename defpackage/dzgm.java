package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzgm extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzgm() {
        super(dzgp.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(fejh fejhVar) {
        copyOnWrite();
        dzgp dzgpVar = (dzgp) this.instance;
        feji fejiVar = (feji) fejhVar.build();
        dzgp dzgpVar2 = dzgp.a;
        fejiVar.getClass();
        evtg evtgVar = dzgpVar.c;
        if (!evtgVar.c()) {
            dzgpVar.c = evsn.mutableCopy(evtgVar);
        }
        dzgpVar.c.add(fejiVar);
    }
}
