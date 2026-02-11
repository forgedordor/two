package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ewtn extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ewtn() {
        super(ewto.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        ewto ewtoVar = (ewto) this.instance;
        ewto ewtoVar2 = ewto.a;
        ewtoVar.a();
        evpz.addAll(iterable, ewtoVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        copyOnWrite();
        ewto ewtoVar = (ewto) this.instance;
        ewto ewtoVar2 = ewto.a;
        ewtoVar.a();
        ewtoVar.b.add(str);
    }
}
