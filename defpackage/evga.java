package defpackage;

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evga {
    public final evfv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evga(evfv evfvVar) {
        this.a = evfvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ evfy a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (evfy) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ evwn b() {
        List listUnmodifiableList = DesugarCollections.unmodifiableList(((evfy) this.a.instance).f);
        listUnmodifiableList.getClass();
        return new evwn(listUnmodifiableList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void c(Iterable iterable) {
        iterable.getClass();
        evfv evfvVar = this.a;
        evfvVar.copyOnWrite();
        evfy evfyVar = (evfy) evfvVar.instance;
        evfy evfyVar2 = evfy.a;
        evfyVar.a();
        evpz.addAll(iterable, evfyVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void d() {
        evfv evfvVar = this.a;
        evfvVar.copyOnWrite();
        evfy evfyVar = (evfy) evfvVar.instance;
        evfy evfyVar2 = evfy.a;
        evfyVar.f = evfy.emptyProtobufList();
    }
}
