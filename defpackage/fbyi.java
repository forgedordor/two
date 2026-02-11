package defpackage;

import io.grpc.Status;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbyi implements Runnable {
    final /* synthetic */ Status a;
    final /* synthetic */ fbzb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbyi(fbzb fbzbVar, Status status) {
        this.a = status;
        this.b = fbzbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fbzb fbzbVar = this.b;
        synchronized (fbzbVar) {
            fbzbVar.g(this.a);
            fbzbVar.h();
        }
    }
}
