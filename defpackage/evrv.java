package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evrv extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evrv() {
        super(evrw.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str) {
        copyOnWrite();
        evrw evrwVar = (evrw) this.instance;
        evrw evrwVar2 = evrw.a;
        evtg evtgVar = evrwVar.b;
        if (!evtgVar.c()) {
            evrwVar.b = evsn.mutableCopy(evtgVar);
        }
        evrwVar.b.add(str);
    }
}
