package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eped extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eped() {
        super(epee.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        epee epeeVar = (epee) this.instance;
        epee epeeVar2 = epee.a;
        evtg evtgVar = epeeVar.d;
        if (!evtgVar.c()) {
            epeeVar.d = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, epeeVar.d);
    }
}
