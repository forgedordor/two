package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class canf extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public canf() {
        super(cang.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(cank cankVar) {
        copyOnWrite();
        cang cangVar = (cang) this.instance;
        evsy evsyVar = cang.a;
        cankVar.getClass();
        evsx evsxVar = cangVar.k;
        if (!evsxVar.c()) {
            cangVar.k = evsn.mutableCopy(evsxVar);
        }
        cangVar.k.h(cankVar.g);
    }
}
