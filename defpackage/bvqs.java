package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvqs {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final bvqm a(bvqp bvqpVar) {
        bvqm bvqmVar = ((bvqr) bvqpVar.instance).h;
        if (bvqmVar == null) {
            bvqmVar = bvqm.a;
        }
        bvqmVar.getClass();
        return bvqmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ bvqr b(bvqp bvqpVar) {
        evsn evsnVarBuild = bvqpVar.build();
        evsnVarBuild.getClass();
        return (bvqr) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(bvqm bvqmVar, bvqp bvqpVar) {
        bvqpVar.copyOnWrite();
        bvqr bvqrVar = (bvqr) bvqpVar.instance;
        bvqr bvqrVar2 = bvqr.a;
        bvqrVar.h = bvqmVar;
        bvqrVar.b |= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(boolean z, bvqp bvqpVar) {
        bvqpVar.copyOnWrite();
        bvqr bvqrVar = (bvqr) bvqpVar.instance;
        bvqr bvqrVar2 = bvqr.a;
        bvqrVar.j = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(bvqj bvqjVar, bvqp bvqpVar) {
        bvqpVar.copyOnWrite();
        bvqr bvqrVar = (bvqr) bvqpVar.instance;
        bvqr bvqrVar2 = bvqr.a;
        bvqrVar.e = bvqjVar;
        bvqrVar.b |= 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(bvqq bvqqVar, bvqp bvqpVar) {
        bvqqVar.getClass();
        bvqpVar.copyOnWrite();
        bvqr bvqrVar = (bvqr) bvqpVar.instance;
        bvqr bvqrVar2 = bvqr.a;
        bvqrVar.c = bvqqVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void g(Iterable iterable, bvqp bvqpVar) {
        bvqpVar.copyOnWrite();
        bvqr bvqrVar = (bvqr) bvqpVar.instance;
        bvqr bvqrVar2 = bvqr.a;
        evtg evtgVar = bvqrVar.f;
        if (!evtgVar.c()) {
            bvqrVar.f = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, bvqrVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void h(Iterable iterable, bvqp bvqpVar) {
        bvqpVar.copyOnWrite();
        bvqr bvqrVar = (bvqr) bvqpVar.instance;
        bvqr bvqrVar2 = bvqr.a;
        evtg evtgVar = bvqrVar.d;
        if (!evtgVar.c()) {
            bvqrVar.d = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, bvqrVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(bvqp bvqpVar) {
        DesugarCollections.unmodifiableList(((bvqr) bvqpVar.instance).d).getClass();
    }
}
