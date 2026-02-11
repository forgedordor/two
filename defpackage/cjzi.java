package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjzi extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjzi() {
        super(cjzm.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, dfir dfirVar) {
        copyOnWrite();
        cjzm cjzmVar = (cjzm) this.instance;
        cjzm cjzmVar2 = cjzm.a;
        evub evubVar = cjzmVar.b;
        if (!evubVar.b) {
            cjzmVar.b = evubVar.a();
        }
        cjzmVar.b.put(str, dfirVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str, boolean z) {
        copyOnWrite();
        cjzm cjzmVar = (cjzm) this.instance;
        cjzm cjzmVar2 = cjzm.a;
        evub evubVar = cjzmVar.c;
        if (!evubVar.b) {
            cjzmVar.c = evubVar.a();
        }
        cjzmVar.c.put(str, Boolean.valueOf(z));
    }
}
