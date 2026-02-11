package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnle extends fcyz implements fdat {
    int a;
    final /* synthetic */ cmzw b;
    final /* synthetic */ cnlh c;
    final /* synthetic */ aubq d;
    final /* synthetic */ eqfw e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnle(cmzw cmzwVar, cnlh cnlhVar, aubq aubqVar, eqfw eqfwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cmzwVar;
        this.c = cnlhVar;
        this.d = aubqVar;
        this.e = eqfwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cnle) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b7, code lost:
    
        if (r12 != r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fbrg fbrgVar;
        cmzw cmzwVar;
        cnle cnleVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ejxr ejxrVar = crbf.ak;
            fbrgVar = null;
            if (!((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue() || (cmzwVar = this.b) == null) {
                cnlh cnlhVar = this.c;
                aubq aubqVar = this.d;
                eqfw eqfwVar = this.e;
                this.a = 2;
                cnleVar = this;
                obj = cnlh.i(cnlhVar, aubqVar, null, fbrgVar, eqfwVar, cnleVar, 2);
            } else {
                this.a = 1;
                if (((Boolean) ((cczi) ejxrVar.get()).e()).booleanValue()) {
                    cnih cnihVar = (cnih) cmzwVar;
                    fcsu fcsuVar = cnihVar.b;
                    if (((Optional) fcsuVar.b()).isPresent() && (fdbq.f(cnihVar.d.d, ((cgsa) ((Optional) fcsuVar.b()).get()).r()) || ((Boolean) crbf.au.e()).booleanValue())) {
                        ((ekrd) cnih.a.e().h("com/google/android/apps/messaging/shared/tachygram/chat/penpal/PenpalAdditionalMetadataProvider", "getPenpalConversationType", 82, "PenpalAdditionalMetadataProvider.kt")).q("Adding metadata for 1:Gemini message");
                        obj = fdin.a(eicg.a(cnihVar.c), new cnif(null, cnihVar), this);
                    }
                    if (obj == fcylVar) {
                    }
                }
                obj = null;
                if (obj == fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i != 1) {
            cnleVar = this;
            return new cnkx((eqfo) obj, cnleVar.c.a);
        }
        fbrgVar = (fbrg) obj;
        cnlh cnlhVar2 = this.c;
        aubq aubqVar2 = this.d;
        eqfw eqfwVar2 = this.e;
        this.a = 2;
        cnleVar = this;
        obj = cnlh.i(cnlhVar2, aubqVar2, null, fbrgVar, eqfwVar2, cnleVar, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cnle(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
