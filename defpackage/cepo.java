package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cepo implements eora {
    final /* synthetic */ ainv a;
    final /* synthetic */ cepp b;
    final /* synthetic */ cepq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cepo(cepq cepqVar, ainv ainvVar, cepp ceppVar) {
        this.a = ainvVar;
        this.b = ceppVar;
        this.c = cepqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void b(Object obj) {
        this.a.c();
        String str = ((ceob) this.b).b;
        if (str == null) {
            return;
        }
        cepq cepqVar = this.c;
        cepqVar.a.e(str, Status.b.getCode().value());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        this.a.c();
        String str = ((ceob) this.b).b;
        if (str == null) {
            return;
        }
        cepq cepqVar = this.c;
        cepqVar.a.e(str, Status.c(th).getCode().value());
    }
}
