package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eprx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ eprw a(eprv eprvVar) {
        evsn evsnVarBuild = eprvVar.build();
        evsnVarBuild.getClass();
        return (eprw) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(evqs evqsVar, eprv eprvVar) {
        eprvVar.copyOnWrite();
        eprw eprwVar = (eprw) eprvVar.instance;
        eprw eprwVar2 = eprw.a;
        eprwVar.b |= 4;
        eprwVar.g = evqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(int i, eprv eprvVar) {
        eprvVar.copyOnWrite();
        eprw eprwVar = (eprw) eprvVar.instance;
        eprw eprwVar2 = eprw.a;
        eprwVar.f = eprs.a(i);
        eprwVar.b |= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(eprv eprvVar) {
        eprvVar.copyOnWrite();
        eprw eprwVar = (eprw) eprvVar.instance;
        eprw eprwVar2 = eprw.a;
        eprwVar.e = 1;
        eprwVar.b = 1 | eprwVar.b;
    }
}
