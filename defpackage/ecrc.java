package defpackage;

import android.util.Log;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ecrc implements eora {
    final /* synthetic */ exna a;
    final /* synthetic */ ecsc b;
    final /* synthetic */ ecrh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecrc(ecrh ecrhVar, exna exnaVar, ecsc ecscVar) {
        this.a = exnaVar;
        this.b = ecscVar;
        this.c = ecrhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        ecrh ecrhVar = this.c;
        ecrhVar.d();
        ecrhVar.f(this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        Log.e("NetworkCallerGrpc", "Failed to record event.", th);
        this.c.d();
    }
}
