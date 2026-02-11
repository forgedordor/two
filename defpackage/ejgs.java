package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejgs extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejgs() {
        super(ejgt.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(ejgu ejguVar) {
        copyOnWrite();
        ejgt ejgtVar = (ejgt) this.instance;
        ejgw ejgwVar = (ejgw) ejguVar.build();
        ejgt ejgtVar2 = ejgt.a;
        ejgwVar.getClass();
        evtg evtgVar = ejgtVar.b;
        if (!evtgVar.c()) {
            ejgtVar.b = evsn.mutableCopy(evtgVar);
        }
        ejgtVar.b.add(ejgwVar);
    }
}
