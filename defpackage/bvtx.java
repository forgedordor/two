package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvtx extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvtx() {
        super(bvty.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Iterable iterable) {
        copyOnWrite();
        bvty bvtyVar = (bvty) this.instance;
        bvty bvtyVar2 = bvty.a;
        bvtyVar.a();
        evpz.addAll(iterable, bvtyVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        copyOnWrite();
        bvty bvtyVar = (bvty) this.instance;
        bvty bvtyVar2 = bvty.a;
        str.getClass();
        bvtyVar.a();
        bvtyVar.b.add(str);
    }
}
