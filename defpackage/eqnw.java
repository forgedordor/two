package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqnw extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqnw() {
        super(eqny.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(eqkm eqkmVar) {
        copyOnWrite();
        eqny eqnyVar = (eqny) this.instance;
        eqny eqnyVar2 = eqny.a;
        eqkmVar.getClass();
        evsx evsxVar = eqnyVar.g;
        if (!evsxVar.c()) {
            eqnyVar.g = evsn.mutableCopy(evsxVar);
        }
        eqnyVar.g.h(eqkmVar.a());
    }
}
