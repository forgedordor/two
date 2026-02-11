package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evjl extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evjl() {
        super(evjm.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        evjm evjmVar = (evjm) this.instance;
        evjm evjmVar2 = evjm.a;
        evjmVar.a();
        evpz.addAll(iterable, evjmVar.b);
    }
}
