package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eozh extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eozh() {
        super(eozi.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        eozi eoziVar = (eozi) this.instance;
        eozi eoziVar2 = eozi.a;
        evtg evtgVar = eoziVar.b;
        if (!evtgVar.c()) {
            eoziVar.b = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, eoziVar.b);
    }
}
