package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejgo extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejgo() {
        super(ejgp.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ejgq ejgqVar) {
        copyOnWrite();
        ejgp ejgpVar = (ejgp) this.instance;
        ejgr ejgrVar = (ejgr) ejgqVar.build();
        ejgp ejgpVar2 = ejgp.a;
        ejgrVar.getClass();
        evtg evtgVar = ejgpVar.b;
        if (!evtgVar.c()) {
            ejgpVar.b = evsn.mutableCopy(evtgVar);
        }
        ejgpVar.b.add(ejgrVar);
    }
}
