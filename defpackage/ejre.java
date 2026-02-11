package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejre extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejre() {
        super(ejrf.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        ejrf ejrfVar = (ejrf) this.instance;
        ejrf ejrfVar2 = ejrf.a;
        evsx evsxVar = ejrfVar.b;
        if (!evsxVar.c()) {
            ejrfVar.b = evsn.mutableCopy(evsxVar);
        }
        evpz.addAll(iterable, ejrfVar.b);
    }
}
