package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eurj extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eurj() {
        super(eurk.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        eurk eurkVar = (eurk) this.instance;
        eurk eurkVar2 = eurk.a;
        eurkVar.a();
        evpz.addAll(iterable, eurkVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(eurd eurdVar) {
        copyOnWrite();
        eurk eurkVar = (eurk) this.instance;
        eure eureVar = (eure) eurdVar.build();
        eurk eurkVar2 = eurk.a;
        eureVar.getClass();
        eurkVar.a();
        eurkVar.c.add(eureVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(eure eureVar) {
        copyOnWrite();
        eurk eurkVar = (eurk) this.instance;
        eurk eurkVar2 = eurk.a;
        eureVar.getClass();
        eurkVar.a();
        eurkVar.c.add(eureVar);
    }
}
