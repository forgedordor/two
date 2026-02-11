package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebaz extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebaz() {
        super(ebba.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        ebba ebbaVar = (ebba) this.instance;
        ebba ebbaVar2 = ebba.a;
        ebbaVar.a();
        evpz.addAll(iterable, ebbaVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ebay ebayVar) {
        copyOnWrite();
        ebba ebbaVar = (ebba) this.instance;
        ebba ebbaVar2 = ebba.a;
        ebayVar.getClass();
        ebbaVar.a();
        ebbaVar.d.add(ebayVar);
    }
}
