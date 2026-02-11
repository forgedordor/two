package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eohh extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eohh() {
        super(eohi.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        eohi eohiVar = (eohi) this.instance;
        eohi eohiVar2 = eohi.a;
        evtg evtgVar = eohiVar.b;
        if (!evtgVar.c()) {
            eohiVar.b = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, eohiVar.b);
    }
}
