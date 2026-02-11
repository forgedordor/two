package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvgj implements eora {
    final /* synthetic */ bvgl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvgj(bvgl bvglVar) {
        this.a = bvglVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        bvgl.a.m("Settings update processed.");
        bvgl bvglVar = this.a;
        synchronized (bvglVar) {
            if (bvglVar.j) {
                bvglVar.e();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        bvgl.a.o("Settings update failed to process.", th);
    }
}
