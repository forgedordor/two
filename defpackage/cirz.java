package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cirz extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cirz() {
        super(cisa.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        cisa cisaVar = (cisa) this.instance;
        cisa cisaVar2 = cisa.a;
        evtg evtgVar = cisaVar.f;
        if (!evtgVar.c()) {
            cisaVar.f = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, cisaVar.f);
    }
}
