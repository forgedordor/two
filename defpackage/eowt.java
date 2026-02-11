package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eowt extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eowt() {
        super(eowu.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        eowu eowuVar = (eowu) this.instance;
        eowu eowuVar2 = eowu.a;
        eowuVar.a();
        evpz.addAll(iterable, eowuVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(eowm eowmVar) {
        copyOnWrite();
        eowu eowuVar = (eowu) this.instance;
        eowu eowuVar2 = eowu.a;
        eowmVar.getClass();
        eowuVar.a();
        eowuVar.b.add(eowmVar);
    }
}
