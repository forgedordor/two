package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckbx extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckbx() {
        super(ckce.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, ckcc ckccVar) {
        ckccVar.getClass();
        copyOnWrite();
        ckce ckceVar = (ckce) this.instance;
        ckce ckceVar2 = ckce.a;
        evub evubVar = ckceVar.c;
        if (!evubVar.b) {
            ckceVar.c = evubVar.a();
        }
        new evtf(ckceVar.c, ckce.f).put(str, ckccVar);
    }
}
