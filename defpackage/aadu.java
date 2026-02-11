package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aadu implements fdpm {
    final /* synthetic */ aady a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aadu(aady aadyVar) {
        this.a = aadyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        cvua cvuaVar = (cvua) obj;
        boolean z = cvuaVar.d;
        aady aadyVar = this.a;
        aadyVar.b = z;
        float f = cvuaVar.c;
        if (z) {
            aadyVar.d.f(new Float(f));
        }
        return fctx.a;
    }
}
