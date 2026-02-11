package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqjt extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqjt() {
        super(eqjv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, evqs evqsVar) {
        copyOnWrite();
        eqjv eqjvVar = (eqjv) this.instance;
        eqjv eqjvVar2 = eqjv.a;
        evub evubVar = eqjvVar.g;
        if (!evubVar.b) {
            eqjvVar.g = evubVar.a();
        }
        eqjvVar.g.put(str, evqsVar);
    }
}
