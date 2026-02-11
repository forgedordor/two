package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zst extends fcyz implements fdap {
    int a;
    final /* synthetic */ fdap b;
    final /* synthetic */ alff c;
    final /* synthetic */ ztv d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zst(fdap fdapVar, alff alffVar, ztv ztvVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = fdapVar;
        this.c = alffVar;
        this.d = ztvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c A[Catch: ajlf -> 0x0021, TryCatch #0 {ajlf -> 0x0021, blocks: (B:6:0x0015, B:7:0x001a, B:42:0x00d3, B:44:0x00d7, B:29:0x0098, B:31:0x009c, B:33:0x00a1, B:35:0x00ab, B:38:0x00b4, B:39:0x00b8), top: B:50:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab A[Catch: ajlf -> 0x0021, TryCatch #0 {ajlf -> 0x0021, blocks: (B:6:0x0015, B:7:0x001a, B:42:0x00d3, B:44:0x00d7, B:29:0x0098, B:31:0x009c, B:33:0x00a1, B:35:0x00ab, B:38:0x00b4, B:39:0x00b8), top: B:50:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4 A[Catch: ajlf -> 0x0021, TryCatch #0 {ajlf -> 0x0021, blocks: (B:6:0x0015, B:7:0x001a, B:42:0x00d3, B:44:0x00d7, B:29:0x0098, B:31:0x009c, B:33:0x00a1, B:35:0x00ab, B:38:0x00b4, B:39:0x00b8), top: B:50:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d7 A[Catch: ajlf -> 0x0021, TRY_LEAVE, TryCatch #0 {ajlf -> 0x0021, blocks: (B:6:0x0015, B:7:0x001a, B:42:0x00d3, B:44:0x00d7, B:29:0x0098, B:31:0x009c, B:33:0x00a1, B:35:0x00ab, B:38:0x00b4, B:39:0x00b8), top: B:50:0x000f }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objInvoke;
        boolean z;
        Object objC;
        ajlx ajlxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (ajlf e) {
            ((ekrd) ztv.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl$onClickV2$primaryActionFollowedByFallbackAndSend$1", "invokeSuspend", 512, "SuggestionUiAdapterImpl.kt")).t("Failed to accept suggestion: %s", e);
        }
        if (i == 0) {
            fctl.b(obj);
            fdap fdapVar = this.b;
            this.a = 1;
            objInvoke = fdapVar.invoke(this);
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    fctl.b(obj);
                    return fctx.a;
                }
                fctl.b(obj);
                objC = obj;
                ajlxVar = (ajlx) objC;
                if (ajlxVar != null) {
                    ztv ztvVar = this.d;
                    ((ynm) ztvVar.G.b()).c();
                    eiju eijuVarB = ztvVar.j.b(ajlxVar);
                    eijuVarB.getClass();
                    this.a = 3;
                    if (fdxs.c(eijuVarB, this) == fcylVar) {
                        return fcylVar;
                    }
                }
                return fctx.a;
            }
            fctl.b(obj);
            objInvoke = obj;
        }
        boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
        alff alffVar = this.c;
        if (alffVar instanceof alfc) {
            String strJ = ((alfc) alffVar).j();
            if (zBooleanValue || strJ == null) {
                z = false;
                boolean z2 = zBooleanValue || z;
                alez alezVar = !(alffVar instanceof alez) ? (alez) alffVar : null;
                ztv ztvVar2 = this.d;
                eiju eijuVarI = ztvVar2.i.i(alffVar.b(), alezVar == null ? alezVar.h() : null, alezVar != null ? alezVar.i() : null, ((daoe) ztvVar2.B.b()).b, z2);
                this.a = 2;
                objC = fdxs.c(eijuVarI, this);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                ajlxVar = (ajlx) objC;
                if (ajlxVar != null) {
                }
            } else {
                ztv ztvVar3 = this.d;
                fcsu fcsuVar = ztvVar3.v;
                if (((cpbz) fcsuVar.b()).e(((cpbz) fcsuVar.b()).c(strJ))) {
                    z = true;
                    if (zBooleanValue) {
                        if (!(alffVar instanceof alez)) {
                        }
                        ztv ztvVar22 = this.d;
                        eiju eijuVarI2 = ztvVar22.i.i(alffVar.b(), alezVar == null ? alezVar.h() : null, alezVar != null ? alezVar.i() : null, ((daoe) ztvVar22.B.b()).b, z2);
                        this.a = 2;
                        objC = fdxs.c(eijuVarI2, this);
                        if (objC == fcylVar) {
                        }
                        ajlxVar = (ajlx) objC;
                        if (ajlxVar != null) {
                        }
                    }
                } else {
                    ((ekrd) ztv.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl$onClickV2$primaryActionFollowedByFallbackAndSend$1", "invokeSuspend", 475, "SuggestionUiAdapterImpl.kt")).t("No app on device seems able to handle this suggestonn type %s.", alffVar.a());
                    auvw.m(ztvVar3.f, null, new zss(ztvVar3, null), 3);
                    z = false;
                    if (zBooleanValue) {
                    }
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new zst(this.b, this.c, this.d, (fcxy) obj).b(fctx.a);
    }
}
