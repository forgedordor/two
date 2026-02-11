package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyki implements cazx {
    final /* synthetic */ cykk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyki(cykk cykkVar) {
        this.a = cykkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazx
    public final void a() {
        final cykk cykkVar = this.a;
        cqdq.e(new Runnable() { // from class: cykh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                cykkVar.k.a("Wear sync deduped to existing queue", true);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazx
    public final void b() {
        final cykk cykkVar = this.a;
        cqdq.e(new Runnable() { // from class: cykg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                cykkVar.k.a("Wear sync queued", true);
            }
        });
    }
}
