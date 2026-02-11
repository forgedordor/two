package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zhv implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ zgp b;
    final /* synthetic */ zij c;
    final /* synthetic */ zih d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zhv(fdpm fdpmVar, zgp zgpVar, zij zijVar, zih zihVar) {
        this.a = fdpmVar;
        this.b = zgpVar;
        this.c = zijVar;
        this.d = zihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zhu zhuVar;
        if (fcxyVar instanceof zhu) {
            zhuVar = (zhu) fcxyVar;
            int i = zhuVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zhuVar.b = i - Integer.MIN_VALUE;
            } else {
                zhuVar = new zhu(this, fcxyVar);
            }
        }
        Object obj2 = zhuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zhuVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dknh dknhVar = (dknh) obj;
            ekrd ekrdVar = (ekrd) zih.a.e().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/video2/VideoBubbleUiAdapter$getDisplayableUiData$$inlined$map$1$2", "emit", 407, "VideoBubbleUiAdapter.kt");
            zgp zgpVar = this.b;
            String strA = zgpVar.a.b().a();
            zij zijVar = this.c;
            ekrdVar.D("Video bubble with messageId = %s is in %s state", strA, zijVar.e);
            zgr zgrVarA = this.d.a(zij.k(zijVar, dknhVar, null, null, null, null, null, 524271), zgpVar);
            zhuVar.b = 1;
            if (fdpmVar.fO(zgrVarA, zhuVar) == fcylVar) {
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
