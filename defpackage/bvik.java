package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvik implements eora {
    final /* synthetic */ bvil a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvik(bvil bvilVar) {
        this.a = bvilVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        bvil.a.m("Settings update processed.");
        bvil bvilVar = this.a;
        synchronized (bvilVar) {
            if (bvilVar.r) {
                bvilVar.a();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        bvil.a.o("Settings update failed to process.", th);
    }
}
