package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcbq extends fcbf {
    final fbng a;
    final Status b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcbq(fcbw fcbwVar, fbng fbngVar, Status status) {
        super(fcbwVar.a);
        this.a = fbngVar;
        this.b = status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcbf
    public final void a() {
        this.a.a(this.b, new fbrg());
    }
}
