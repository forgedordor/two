package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vac extends fcyz implements fdap {
    final /* synthetic */ ellg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vac(ellg ellgVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.a = ellgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new vac(this.a, (fcxy) obj).b(fctx.a);
    }
}
