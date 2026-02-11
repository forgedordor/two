package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class czin extends dtch {
    final /* synthetic */ czip a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czin(czip czipVar) {
        this.a = czipVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtch
    public final void a(double d) {
        czip czipVar = this.a;
        czipVar.c = (float) d;
        czipVar.invalidateSelf();
    }
}
