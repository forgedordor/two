package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caqa {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ capz a(capy capyVar) {
        evsn evsnVarBuild = capyVar.build();
        evsnVarBuild.getClass();
        return (capz) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(int i, capy capyVar) {
        capyVar.copyOnWrite();
        capz capzVar = (capz) capyVar.instance;
        capz capzVar2 = capz.a;
        capzVar.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(String str, capy capyVar) {
        capyVar.copyOnWrite();
        capz capzVar = (capz) capyVar.instance;
        capz capzVar2 = capz.a;
        capzVar.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(long j, capy capyVar) {
        capyVar.copyOnWrite();
        capz capzVar = (capz) capyVar.instance;
        capz capzVar2 = capz.a;
        capzVar.d = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ void e(Iterable iterable, capy capyVar) {
        capyVar.copyOnWrite();
        capz capzVar = (capz) capyVar.instance;
        capz capzVar2 = capz.a;
        evtg evtgVar = capzVar.e;
        if (!evtgVar.c()) {
            capzVar.e = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, capzVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(capy capyVar) {
        DesugarCollections.unmodifiableList(((capz) capyVar.instance).e).getClass();
    }
}
