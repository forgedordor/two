package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class espk extends fbur {
    final /* synthetic */ dcer a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public espk(dcer dcerVar) {
        this.a = dcerVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbur
    public final Status a(int i) {
        return this.a.d(i) ? Status.b : Status.i.withDescription("Rejected by (1st-party only) security policy");
    }
}
