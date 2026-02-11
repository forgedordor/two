package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fcxt implements fcyg {
    private final fdap a;
    private final fcyg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcxt(fcyg fcygVar, fdap fdapVar) {
        this.a = fdapVar;
        this.b = fcygVar instanceof fcxt ? ((fcxt) fcygVar).b : fcygVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fcyf a(fcyf fcyfVar) {
        return (fcyf) this.a.invoke(fcyfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(fcyg fcygVar) {
        fcygVar.getClass();
        return fcygVar == this || this.b == fcygVar;
    }
}
