package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjgk extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjgk() {
        super(cjgl.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        cjgl cjglVar = (cjgl) this.instance;
        cjgl cjglVar2 = cjgl.a;
        evtg evtgVar = cjglVar.e;
        if (!evtgVar.c()) {
            cjglVar.e = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, cjglVar.e);
    }
}
