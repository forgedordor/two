package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etsd extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etsd() {
        super(etse.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(etsa etsaVar) {
        copyOnWrite();
        etse etseVar = (etse) this.instance;
        etse etseVar2 = etse.a;
        etsaVar.getClass();
        evtg evtgVar = etseVar.g;
        if (!evtgVar.c()) {
            etseVar.g = evsn.mutableCopy(evtgVar);
        }
        etseVar.g.add(etsaVar);
    }
}
