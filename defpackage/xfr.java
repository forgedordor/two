package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xfr implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ xfx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xfr(fdpm fdpmVar, xfx xfxVar) {
        this.a = fdpmVar;
        this.b = xfxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xfq xfqVar;
        if (fcxyVar instanceof xfq) {
            xfqVar = (xfq) fcxyVar;
            int i = xfqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xfqVar.b = i - Integer.MIN_VALUE;
            } else {
                xfqVar = new xfq(this, fcxyVar);
            }
        }
        Object obj2 = xfqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xfqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean bool = (Boolean) obj;
            boolean zBooleanValue = bool.booleanValue();
            ekrw ekrwVarH = xfx.a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/cameragallery/CameraGalleryInputUiAdapter$createUiData$lambda$6$$inlined$map$1$2", "emit", 124, "CameraGalleryInputUiAdapter.kt")).t("CameraGalleryInputUiAdapter isEnabled %s", bool);
            xfx xfxVar = this.b;
            djaj djajVar = new djaj(zBooleanValue, (fdae) xfxVar.j.a(), new xfp(xfxVar));
            xfqVar.b = 1;
            if (fdpmVar.fO(djajVar, xfqVar) == fcylVar) {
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
