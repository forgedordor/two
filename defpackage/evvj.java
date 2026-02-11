package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evvj extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evvj() {
        super(evvl.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, evwg evwgVar) {
        evwgVar.getClass();
        copyOnWrite();
        evvl evvlVar = (evvl) this.instance;
        evvl evvlVar2 = evvl.a;
        evub evubVar = evvlVar.b;
        if (!evubVar.b) {
            evvlVar.b = evubVar.a();
        }
        evvlVar.b.put(str, evwgVar);
    }
}
