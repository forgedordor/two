package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class exdb extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public exdb() {
        super(exdc.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        exdc exdcVar = (exdc) this.instance;
        exdc exdcVar2 = exdc.a;
        evsx evsxVar = exdcVar.i;
        if (!evsxVar.c()) {
            exdcVar.i = evsn.mutableCopy(evsxVar);
        }
        evpz.addAll(iterable, exdcVar.i);
    }
}
