package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class exoo extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public exoo() {
        super(exop.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(exow exowVar) {
        copyOnWrite();
        exop exopVar = (exop) this.instance;
        exop exopVar2 = exop.a;
        exowVar.getClass();
        evtg evtgVar = exopVar.b;
        if (!evtgVar.c()) {
            exopVar.b = evsn.mutableCopy(evtgVar);
        }
        exopVar.b.add(exowVar);
    }
}
