package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejqa extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejqa() {
        super(ejqb.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        copyOnWrite();
        ejqb ejqbVar = (ejqb) this.instance;
        ejqb ejqbVar2 = ejqb.a;
        evtg evtgVar = ejqbVar.f;
        if (!evtgVar.c()) {
            ejqbVar.f = evsn.mutableCopy(evtgVar);
        }
        ejqbVar.f.add(str);
    }
}
