package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aucd extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aucd() {
        super(auce.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        auce auceVar = (auce) this.instance;
        auce auceVar2 = auce.a;
        evtg evtgVar = auceVar.g;
        if (!evtgVar.c()) {
            auceVar.g = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, auceVar.g);
    }
}
