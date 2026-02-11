package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdyi extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdyi() {
        super(cdyj.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        copyOnWrite();
        cdyj cdyjVar = (cdyj) this.instance;
        cdyj cdyjVar2 = cdyj.a;
        str.getClass();
        evtg evtgVar = cdyjVar.b;
        if (!evtgVar.c()) {
            cdyjVar.b = evsn.mutableCopy(evtgVar);
        }
        cdyjVar.b.add(str);
    }
}
