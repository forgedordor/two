package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwyb implements ehay {
    final /* synthetic */ cwyf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwyb(cwyf cwyfVar) {
        this.a = cwyfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehay
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        cjro cjroVar = (cjro) obj;
        Optional optionalOf = Optional.of(cjroVar);
        cwyf cwyfVar = this.a;
        cwyfVar.f.set(optionalOf);
        cwye cwyeVar = cwyfVar.a;
        if (cwyeVar != null) {
            cwyeVar.k(Optional.of(cjroVar));
        }
    }

    @Override // defpackage.ehay
    public final void a(Throwable th) {
    }
}
