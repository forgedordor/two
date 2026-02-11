package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gir implements fdae {
    final /* synthetic */ gss a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gir(gss gssVar) {
        this.a = gssVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    @Override // defpackage.fdae
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object invoke() {
        float fE;
        hcq hcqVarB;
        gss gssVar = this.a;
        hcn hcnVar = gssVar.k;
        if (hcnVar == null || (hcqVarB = hcnVar.b()) == null) {
            fE = 0.0f;
        } else {
            float f = hcqVarB.b;
            if (f != 0.0f) {
                fE = 1.0f - (fddu.e(f - hcqVarB.b(), hcqVarB.b, 0.0f) / hcqVarB.b);
            }
        }
        hck hckVar = gssVar.j;
        return new ije(ijg.i(hckVar.a, hckVar.b, dev.c.a(fE <= 0.01f ? 0.0f : 1.0f)));
    }
}
