package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fchj extends fbpk {
    final fchk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fchj(fchk fchkVar) {
        this.b = fchkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbpk
    public final fbpj a() {
        ejwl.m(true, "config is not set");
        return new fbpj(Status.b, this.b);
    }
}
