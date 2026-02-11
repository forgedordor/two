package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class emcw extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public emcw() {
        super(emcx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Iterable iterable) {
        copyOnWrite();
        emcx emcxVar = (emcx) this.instance;
        emcx emcxVar2 = emcx.a;
        evsx evsxVar = emcxVar.m;
        if (!evsxVar.c()) {
            emcxVar.m = evsn.mutableCopy(evsxVar);
        }
        ekqh it = ((ekgb) iterable).iterator();
        while (it.hasNext()) {
            emcxVar.m.h(((emcg) it.next()).e);
        }
    }
}
