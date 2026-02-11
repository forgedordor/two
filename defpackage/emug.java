package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class emug extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public emug() {
        super(emuh.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(emut emutVar) {
        copyOnWrite();
        emuh emuhVar = (emuh) this.instance;
        emuu emuuVar = (emuu) emutVar.build();
        emuh emuhVar2 = emuh.a;
        emuuVar.getClass();
        evtg evtgVar = emuhVar.g;
        if (!evtgVar.c()) {
            emuhVar.g = evsn.mutableCopy(evtgVar);
        }
        emuhVar.g.add(emuuVar);
    }
}
