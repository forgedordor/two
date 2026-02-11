package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eabj extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eabj() {
        super(eabk.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, eabe eabeVar) {
        str.getClass();
        eabeVar.getClass();
        copyOnWrite();
        eabk eabkVar = (eabk) this.instance;
        eabk eabkVar2 = eabk.a;
        evub evubVar = eabkVar.b;
        if (!evubVar.b) {
            eabkVar.b = evubVar.a();
        }
        eabkVar.b.put(str, eabeVar);
    }
}
