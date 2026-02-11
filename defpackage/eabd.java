package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eabd extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eabd() {
        super(eabe.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        copyOnWrite();
        eabe eabeVar = (eabe) this.instance;
        eabe eabeVar2 = eabe.a;
        str.getClass();
        evtg evtgVar = eabeVar.c;
        if (!evtgVar.c()) {
            eabeVar.c = evsn.mutableCopy(evtgVar);
        }
        eabeVar.c.add(str);
    }
}
