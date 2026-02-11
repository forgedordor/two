package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epvw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ epvv a(epvu epvuVar) {
        evsn evsnVarBuild = epvuVar.build();
        evsnVarBuild.getClass();
        return (epvv) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void b(evqs evqsVar, epvu epvuVar) {
        epvuVar.copyOnWrite();
        epvv epvvVar = (epvv) epvuVar.instance;
        epvv epvvVar2 = epvv.a;
        evtg evtgVar = epvvVar.b;
        if (!evtgVar.c()) {
            epvvVar.b = evsn.mutableCopy(evtgVar);
        }
        epvvVar.b.add(evqsVar);
    }
}
