package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yin implements fdpm {
    final /* synthetic */ yip a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yin(yip yipVar) {
        this.a = yipVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        ekqh it = ((ekgb) obj).iterator();
        it.getClass();
        while (it.hasNext()) {
            anec anecVar = (anec) it.next();
            yip yipVar = this.a;
            yipVar.b.J(anecVar.a);
        }
        return fctx.a;
    }
}
