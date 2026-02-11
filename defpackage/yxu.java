package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yxu extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ amyb c;
    final /* synthetic */ yya d;
    final /* synthetic */ yxg e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxu(fcxy fcxyVar, amyb amybVar, yya yyaVar, yxg yxgVar) {
        super(3, fcxyVar);
        this.c = amybVar;
        this.d = yyaVar;
        this.e = yxgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        yxu yxuVar = new yxu((fcxy) obj3, this.c, this.d, this.e);
        yxuVar.f = (fdpm) obj;
        yxuVar.b = obj2;
        return yxuVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d A[RETURN] */
    /* JADX WARN: Type inference failed for: r8v2, types: [fdpm, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpl fdpuVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ?? r8 = this.f;
            aoer aoerVar = (aoer) this.b;
            if (aoerVar == null || !aoerVar.v()) {
                fdpuVar = new fdpu(null);
                this.a = 1;
                if (fdpy.c(r8, fdpuVar, this) == fcylVar) {
                    return fcylVar;
                }
            } else {
                amyb amybVar = this.c;
                if (amybVar.f()) {
                    fdpuVar = this.d.a(amybVar, this.e);
                } else {
                    ekrd ekrdVar = (ekrd) yya.a.h().h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/progress/ProgressBarOverlayUiAdapter$createWithOverlayForSatellite$$inlined$flatMapLatest$1", "invokeSuspend", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "ProgressBarOverlayUiAdapter.kt");
                    yxg yxgVar = this.e;
                    ajlt ajltVar = yxgVar.a;
                    ekrdVar.t("Not transferring for messageId=%s", ajltVar.b());
                    if (ykm.q(ajltVar)) {
                        fdpuVar = new auxq(new yxv(this.d, yxgVar));
                    }
                }
                this.a = 1;
                if (fdpy.c(r8, fdpuVar, this) == fcylVar) {
                }
            }
        }
        return fctx.a;
    }
}
