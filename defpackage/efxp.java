package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efxp extends evsf<efxs, efxp> implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efxp() {
        super(efxs.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        efxs efxsVar = (efxs) this.instance;
        efxs efxsVar2 = efxs.a;
        evtg evtgVar = efxsVar.f;
        if (!evtgVar.c()) {
            efxsVar.f = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, efxsVar.f);
    }
}
