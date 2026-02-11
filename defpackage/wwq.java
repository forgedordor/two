package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wwq implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ www b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wwq(fdpm fdpmVar, www wwwVar) {
        this.a = fdpmVar;
        this.b = wwwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wwp wwpVar;
        if (fcxyVar instanceof wwp) {
            wwpVar = (wwp) fcxyVar;
            int i = wwpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wwpVar.b = i - Integer.MIN_VALUE;
            } else {
                wwpVar = new wwp(this, fcxyVar);
            }
        }
        Object obj2 = wwpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wwpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlt ajltVar = (ajlt) obj;
            ekrw ekrwVarE = www.a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/replies/DraftReplyUiAdapterImpl$createUiData$lambda$3$lambda$2$$inlined$map$1$2", "emit", 72, "DraftReplyUiAdapterImpl.kt")).t("DraftReplyUiAdapterImpl observed new message %s", ajltVar);
            if (ajltVar == null) {
                www wwwVar = this.b;
                wwwVar.c();
                zwf zwfVar = wwwVar.f;
                aisq aisqVar = zwfVar.b;
                if (aisqVar != null) {
                    aisz.a(aisqVar, null, 3);
                }
                zwfVar.b = null;
            }
            wwpVar.b = 1;
            if (fdpmVar.fO(ajltVar, wwpVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
