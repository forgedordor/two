package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eowo extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eowo() {
        super(eowp.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        eowp eowpVar = (eowp) this.instance;
        eowp eowpVar2 = eowp.a;
        evtg evtgVar = eowpVar.c;
        if (!evtgVar.c()) {
            eowpVar.c = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, eowpVar.c);
    }
}
