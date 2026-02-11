package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fced implements Runnable {
    final /* synthetic */ fcfi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fced(fcfi fcfiVar) {
        this.a = fcfiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.a.o(Status.p.withDescription("Keepalive failed. The connection is likely gone"));
    }
}
