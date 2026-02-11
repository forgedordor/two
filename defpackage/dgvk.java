package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgvk implements Runnable {
    final /* synthetic */ dgvm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgvk(dgvm dgvmVar) {
        this.a = dgvmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            dgvm dgvmVar = this.a;
            dgvmVar.f(dgvmVar.a());
        } catch (Exception e) {
            dhja.i(e, "Error while referring: %s", e.getMessage());
            this.a.c(new dgvn("Error while rejecting refer: ".concat(String.valueOf(e.getMessage())), e));
        }
    }
}
