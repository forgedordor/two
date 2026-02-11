package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wzr extends fcyz implements fdat {
    int a;
    final /* synthetic */ xac b;
    final /* synthetic */ vvw c;
    final /* synthetic */ ekgp d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wzr(xac xacVar, vvw vvwVar, ekgp ekgpVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = xacVar;
        this.c = vvwVar;
        this.d = ekgpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wzr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        if (r6.h.a(r5) == r0) goto L16;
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
        Object objA = this.b.n.a();
        objA.getClass();
        vvw vvwVar = this.c;
        vto vtoVar = new vto(this.d);
        this.a = 1;
        obj = ((vwj) objA).b(vvwVar, vtoVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            xac xacVar = this.b;
            this.a = 2;
        } else {
            ekrw ekrwVarI = xac.a.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/SendButtonUiAdapterImpl$onSend$1$2$1", "invokeSuspend", 173, "SendButtonUiAdapterImpl.kt")).t("Failed to send %s", this.c);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wzr(this.b, this.c, this.d, fcxyVar);
    }
}
