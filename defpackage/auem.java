package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auem extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auem() {
        super(auen.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(auay auayVar) {
        copyOnWrite();
        auen auenVar = (auen) this.instance;
        auaz auazVar = (auaz) auayVar.build();
        auen auenVar2 = auen.a;
        auazVar.getClass();
        evtg evtgVar = auenVar.b;
        if (!evtgVar.c()) {
            auenVar.b = evsn.mutableCopy(evtgVar);
        }
        auenVar.b.add(auazVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(augd augdVar) {
        copyOnWrite();
        auen auenVar = (auen) this.instance;
        auge augeVar = (auge) augdVar.build();
        auen auenVar2 = auen.a;
        augeVar.getClass();
        auenVar.a();
        auenVar.c.add(augeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(auge augeVar) {
        copyOnWrite();
        auen auenVar = (auen) this.instance;
        auen auenVar2 = auen.a;
        augeVar.getClass();
        auenVar.a();
        auenVar.c.add(augeVar);
    }
}
