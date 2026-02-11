package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class evzv extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evzv() {
        super(evzw.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(evzu evzuVar) {
        copyOnWrite();
        evzw evzwVar = (evzw) this.instance;
        evzw evzwVar2 = evzw.a;
        evzuVar.getClass();
        evtg evtgVar = evzwVar.c;
        if (!evtgVar.c()) {
            evzwVar.c = evsn.mutableCopy(evtgVar);
        }
        evzwVar.c.add(evzuVar);
    }
}
