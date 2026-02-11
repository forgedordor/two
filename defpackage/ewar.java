package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ewar extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ewar() {
        super(ewas.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        ewas ewasVar = (ewas) this.instance;
        ewas ewasVar2 = ewas.a;
        evtg evtgVar = ewasVar.b;
        if (!evtgVar.c()) {
            ewasVar.b = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, ewasVar.b);
    }
}
