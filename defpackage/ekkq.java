package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekkq implements ekkk {
    public static final ekkq a = new ekkq();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ekks g(Object obj, int i, ekks ekksVar) {
        return ekksVar == null ? new ekks(obj, i) : new ekkr(obj, i, ekksVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkk
    public final /* bridge */ /* synthetic */ ekkj a(ekkn ekknVar, ekkj ekkjVar, ekkj ekkjVar2) {
        ekks ekksVar = (ekks) ekkjVar;
        ekks ekksVarG = g(ekksVar.a, ekksVar.b, (ekks) ekkjVar2);
        ekksVarG.c = ekksVar.c;
        return ekksVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkk
    public final /* bridge */ /* synthetic */ ekkj b(ekkn ekknVar, Object obj, int i, ekkj ekkjVar) {
        return g(obj, i, (ekks) ekkjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkk
    public final /* synthetic */ ekkn c(eklm eklmVar, int i) {
        return new ekkt(eklmVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkk
    public final ekkp d() {
        return ekkp.STRONG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkk
    public final ekkp e() {
        return ekkp.STRONG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkk
    public final /* synthetic */ void f(ekkn ekknVar, ekkj ekkjVar, Object obj) {
        ((ekks) ekkjVar).c = obj;
    }
}
