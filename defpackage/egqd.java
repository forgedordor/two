package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egqd implements eora {
    final /* synthetic */ egqg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egqd(egqg egqgVar) {
        this.a = egqgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void b(Object obj) {
        egqg egqgVar = this.a;
        egqgVar.e = obj;
        egqgVar.b = true;
        egqgVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        this.a.b(th);
    }
}
