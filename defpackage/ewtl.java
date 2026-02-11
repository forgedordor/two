package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ewtl extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ewtl() {
        super(ewtm.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i) {
        copyOnWrite();
        ewtm ewtmVar = (ewtm) this.instance;
        ewtm ewtmVar2 = ewtm.a;
        evsx evsxVar = ewtmVar.b;
        if (!evsxVar.c()) {
            ewtmVar.b = evsn.mutableCopy(evsxVar);
        }
        ewtmVar.b.h(i);
    }
}
