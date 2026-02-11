package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etnu extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etnu() {
        super(etnx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(etnq etnqVar) {
        copyOnWrite();
        etnx etnxVar = (etnx) this.instance;
        etnt etntVar = (etnt) etnqVar.build();
        etnx etnxVar2 = etnx.a;
        etntVar.getClass();
        evtg evtgVar = etnxVar.m;
        if (!evtgVar.c()) {
            etnxVar.m = evsn.mutableCopy(evtgVar);
        }
        etnxVar.m.add(etntVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(etnq etnqVar) {
        copyOnWrite();
        etnx etnxVar = (etnx) this.instance;
        etnt etntVar = (etnt) etnqVar.build();
        etnx etnxVar2 = etnx.a;
        etntVar.getClass();
        evtg evtgVar = etnxVar.l;
        if (!evtgVar.c()) {
            etnxVar.l = evsn.mutableCopy(evtgVar);
        }
        etnxVar.l.add(etntVar);
    }
}
