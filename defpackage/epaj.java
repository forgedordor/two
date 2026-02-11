package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epaj extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public epaj() {
        super(epak.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(eowm eowmVar) {
        copyOnWrite();
        epak epakVar = (epak) this.instance;
        epak epakVar2 = epak.a;
        eowmVar.getClass();
        evtg evtgVar = epakVar.c;
        if (!evtgVar.c()) {
            epakVar.c = evsn.mutableCopy(evtgVar);
        }
        epakVar.c.add(eowmVar);
    }
}
