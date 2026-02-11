package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yza extends fcyz implements fdat {
    int a;
    final /* synthetic */ zaa b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yza(zaa zaaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zaaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((yza) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        if (r1.e(r6, (com.google.android.apps.messaging.shared.api.messaging.MessageId) r2, r3, r5) == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        zaa zaaVar = this.b;
        zaaVar.k.d("has_pending_emotify_result", false);
        afzc afzcVar = (afzc) zaaVar.h.b();
        agfi agfiVar = new agfi("emotify_result");
        this.a = 1;
        obj = afzcVar.f(agfiVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        final zaa zaaVar2 = this.b;
        adh adhVar = (adh) obj;
        Object objB = zaaVar2.k.b("emotify_result_message_id");
        if (objB == null) {
            throw new IllegalStateException("Required value was null.");
        }
        fdae fdaeVar = new fdae() { // from class: yyz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                zaaVar2.k.d("emotify_result_message_id", null);
                return fctx.a;
            }
        };
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new yza(this.b, fcxyVar);
    }
}
