package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcbi implements Runnable {
    final /* synthetic */ StringBuilder a;
    final /* synthetic */ fcbw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcbi(fcbw fcbwVar, StringBuilder sb) {
        this.a = sb;
        this.b = fcbwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.g(Status.f.withDescription(this.a.toString()), true);
    }
}
