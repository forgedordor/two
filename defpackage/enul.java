package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class enul {
    public final emzm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public enul(emzm emzmVar) {
        this.a = emzmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ emzn a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (emzn) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(emvw emvwVar) {
        emzm emzmVar = this.a;
        emzmVar.copyOnWrite();
        emzn emznVar = (emzn) emzmVar.instance;
        emzn emznVar2 = emzn.a;
        emznVar.i = emvwVar;
        emznVar.b |= 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(long j) {
        emzm emzmVar = this.a;
        emzmVar.copyOnWrite();
        emzn emznVar = (emzn) emzmVar.instance;
        emzn emznVar2 = emzn.a;
        emznVar.b |= 1;
        emznVar.c = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void d(Iterable iterable) {
        iterable.getClass();
        emzm emzmVar = this.a;
        emzmVar.copyOnWrite();
        emzn emznVar = (emzn) emzmVar.instance;
        emzn emznVar2 = emzn.a;
        evtg evtgVar = emznVar.d;
        if (!evtgVar.c()) {
            emznVar.d = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, emznVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void e() {
        DesugarCollections.unmodifiableList(((emzn) this.a.instance).d).getClass();
    }
}
