package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yap implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ajlt b;
    final /* synthetic */ ybd c;
    final /* synthetic */ fdae d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yap(fdpm fdpmVar, ajlt ajltVar, ybd ybdVar, fdae fdaeVar) {
        this.a = fdpmVar;
        this.b = ajltVar;
        this.c = ybdVar;
        this.d = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yao yaoVar;
        xzk xzjVar;
        if (fcxyVar instanceof yao) {
            yaoVar = (yao) fcxyVar;
            int i = yaoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yaoVar.b = i - Integer.MIN_VALUE;
            } else {
                yaoVar = new yao(this, fcxyVar);
            }
        }
        Object obj2 = yaoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yaoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            xzl xzlVar = (xzl) obj;
            ekrd ekrdVar = (ekrd) ybd.a.e().h("com/google/android/apps/messaging/conversation2/mediaviewer2/replyoverlay/ReplyOverlayUiAdapterImpl$convertMessageToReplyFlow$$inlined$map$1$2", "emit", 125, "ReplyOverlayUiAdapterImpl.kt");
            ajlt ajltVar = this.b;
            ekrdVar.t("Compute Reply for messageId: %s", ajltVar.b().a());
            amvr amvrVarG = ajltVar.g();
            boolean zJ = ykm.j(ajltVar);
            String strA = ajltVar.b().a();
            strA.getClass();
            ybd ybdVar = this.c;
            boolean z = amvrVarG instanceof amwf;
            String strA2 = ybdVar.d.a(ajltVar);
            if (z) {
                String strC = ((amwf) amvrVarG).c();
                strC.getClass();
                xzjVar = new xzj(strC);
            } else {
                boolean z2 = amvrVarG instanceof amvy;
                if (z2 || (amvrVarG instanceof amwm)) {
                    amwm amwmVar = (amwm) amvrVarG;
                    xzjVar = le.n(amwmVar.b(), false) ? xzf.a : (z2 && le.z(amwmVar.b())) ? xzh.a : ((amvrVarG instanceof amsy) || (amvrVarG instanceof uhw)) ? xzc.a : amvrVarG instanceof amvp ? xze.a : amvrVarG instanceof uin ? xzd.a : amvrVarG instanceof amwa ? new xzj(((amwa) amvrVarG).m()) : xzg.a;
                }
            }
            xza xzaVar = new xza(strA, xzlVar, zJ, strA2, xzjVar, new yas(ybdVar, ajltVar, this.d));
            yaoVar.b = 1;
            if (fdpmVar.fO(xzaVar, yaoVar) == fcylVar) {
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
