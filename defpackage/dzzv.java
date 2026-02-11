package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzzv extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzzv() {
        super(dzzw.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(evqs evqsVar) {
        copyOnWrite();
        dzzw dzzwVar = (dzzw) this.instance;
        dzzw dzzwVar2 = dzzw.a;
        evtg evtgVar = dzzwVar.d;
        if (!evtgVar.c()) {
            dzzwVar.d = evsn.mutableCopy(evtgVar);
        }
        dzzwVar.d.add(evqsVar);
    }
}
