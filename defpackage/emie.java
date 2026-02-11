package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class emie extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public emie() {
        super(emih.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        emih emihVar = (emih) this.instance;
        emih emihVar2 = emih.a;
        evtg evtgVar = emihVar.i;
        if (!evtgVar.c()) {
            emihVar.i = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, emihVar.i);
    }
}
