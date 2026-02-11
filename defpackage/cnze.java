package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnze {
    public final cnyl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnze(cnyl cnylVar) {
        this.a = cnylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ cnza a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (cnza) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(cnyk cnykVar) {
        cnyl cnylVar = this.a;
        cnylVar.copyOnWrite();
        cnza cnzaVar = (cnza) cnylVar.instance;
        cnza cnzaVar2 = cnza.a;
        cnzaVar.d = cnykVar;
        cnzaVar.b |= 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void c(Iterable iterable) {
        iterable.getClass();
        cnyl cnylVar = this.a;
        cnylVar.copyOnWrite();
        cnza cnzaVar = (cnza) cnylVar.instance;
        cnza cnzaVar2 = cnza.a;
        cnzaVar.a();
        evpz.addAll(iterable, cnzaVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void d() {
        cnyl cnylVar = this.a;
        cnylVar.copyOnWrite();
        cnza cnzaVar = (cnza) cnylVar.instance;
        cnza cnzaVar2 = cnza.a;
        cnzaVar.c = cnza.emptyProtobufList();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void e() {
        DesugarCollections.unmodifiableList(((cnza) this.a.instance).c).getClass();
    }
}
