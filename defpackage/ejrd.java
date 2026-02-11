package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejrd extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejrd() {
        super(ejrg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ejrf ejrfVar) {
        copyOnWrite();
        ejrg ejrgVar = (ejrg) this.instance;
        ejrg ejrgVar2 = ejrg.a;
        ejrfVar.getClass();
        evtg evtgVar = ejrgVar.b;
        if (!evtgVar.c()) {
            ejrgVar.b = evsn.mutableCopy(evtgVar);
        }
        ejrgVar.b.add(ejrfVar);
    }
}
