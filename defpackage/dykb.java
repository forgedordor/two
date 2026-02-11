package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dykb extends dyay {
    final /* synthetic */ dykc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dykb(dykc dykcVar) {
        this.a = dykcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyay
    public final void c(ekgb ekgbVar) {
        final dykh dykhVar = this.a.a;
        dykhVar.d = ekgbVar;
        ecem.e(new Runnable() { // from class: dykf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                dykh dykhVar2 = dykhVar;
                dykhVar2.a(dykhVar2.c);
            }
        });
    }
}
