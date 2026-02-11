package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcco implements Runnable {
    final /* synthetic */ Status a;
    final /* synthetic */ fccv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcco(fccv fccvVar, Status status) {
        this.a = status;
        this.b = fccvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.c(this.a);
    }
}
