package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epiy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ epix a(epiw epiwVar) {
        evsn evsnVarBuild = epiwVar.build();
        evsnVarBuild.getClass();
        return (epix) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void b(Iterable iterable, epiw epiwVar) {
        epiwVar.copyOnWrite();
        epix epixVar = (epix) epiwVar.instance;
        epix epixVar2 = epix.a;
        evtg evtgVar = epixVar.b;
        if (!evtgVar.c()) {
            epixVar.b = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, epixVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(int i, epiw epiwVar) {
        epiwVar.copyOnWrite();
        epix epixVar = (epix) epiwVar.instance;
        epix epixVar2 = epix.a;
        epixVar.c = eqqv.b(i);
    }
}
