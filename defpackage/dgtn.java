package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgtn implements eora {
    final /* synthetic */ dgto a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgtn(dgto dgtoVar) {
        this.a = dgtoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.a((ewqd) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        dgto dgtoVar = this.a;
        dgsy dgsyVar = dgtoVar.c;
        dgsyVar.g(dgtoVar.b.l());
        eork.r(dgsyVar.a(), new dgtm(this), eoqg.a);
    }
}
