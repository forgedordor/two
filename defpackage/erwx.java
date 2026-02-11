package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class erwx extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public erwx() {
        super(erwy.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        copyOnWrite();
        erwy erwyVar = (erwy) this.instance;
        erwy erwyVar2 = erwy.a;
        str.getClass();
        evtg evtgVar = erwyVar.c;
        if (!evtgVar.c()) {
            erwyVar.c = evsn.mutableCopy(evtgVar);
        }
        erwyVar.c.add(str);
    }
}
