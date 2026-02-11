package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejiq extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejiq() {
        super(ejir.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        ejir ejirVar = (ejir) this.instance;
        ejir ejirVar2 = ejir.a;
        ejirVar.a();
        evpz.addAll(iterable, ejirVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ejip ejipVar) {
        copyOnWrite();
        ejir ejirVar = (ejir) this.instance;
        ejir ejirVar2 = ejir.a;
        ejipVar.getClass();
        ejirVar.a();
        ejirVar.b.add(ejipVar);
    }
}
