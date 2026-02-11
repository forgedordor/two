package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epat extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public epat() {
        super(epau.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(epbl epblVar) {
        copyOnWrite();
        epau epauVar = (epau) this.instance;
        epau epauVar2 = epau.a;
        epblVar.getClass();
        evtg evtgVar = epauVar.c;
        if (!evtgVar.c()) {
            epauVar.c = evsn.mutableCopy(evtgVar);
        }
        epauVar.c.add(epblVar);
    }
}
