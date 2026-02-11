package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ezjk extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ezjk() {
        super(ezjl.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(evqs evqsVar) {
        copyOnWrite();
        ezjl ezjlVar = (ezjl) this.instance;
        ezjl ezjlVar2 = ezjl.a;
        evqsVar.getClass();
        evtg evtgVar = ezjlVar.d;
        if (!evtgVar.c()) {
            ezjlVar.d = evsn.mutableCopy(evtgVar);
        }
        ezjlVar.d.add(evqsVar);
    }
}
