package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dybu extends dyay {
    final /* synthetic */ dybw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dybu(dybw dybwVar) {
        this.a = dybwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyay
    public final void b(final Object obj) {
        dyrf.a(new Runnable() { // from class: dybt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dybw dybwVar = this.a.a;
                dybwVar.e = obj;
                dybwVar.F();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyay
    public final void c(final ekgb ekgbVar) {
        dyrf.a(new Runnable() { // from class: dybs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dybw dybwVar = this.a.a;
                dybwVar.g = ekgbVar;
                dybwVar.F();
            }
        });
    }
}
