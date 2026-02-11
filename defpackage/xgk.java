package defpackage;

import android.content.Context;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class xgk extends fcyz implements fdat {
    int a;
    final /* synthetic */ xgm b;
    final /* synthetic */ int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgk(xgm xgmVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = xgmVar;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xgk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (r9 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        if (r9.c(r1, com.google.android.apps.messaging.R.string.selfie_gif_multi_window_alert_text, r8) != r0) goto L23;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = false;
        fctl.b(obj);
        if (i == 0) {
            xgm xgmVar = this.b;
            if (xgmVar.k.a) {
                Context context = xgmVar.c;
                this.a = 1;
            } else {
                ekrw ekrwVarE = xgm.a.e();
                ekrwVarE.X(eksq.a, "BugleSelfieGif");
                ekrd ekrdVar = (ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/cameragallery/SelfieGifUiAdapterImpl$showPopup$2", "invokeSuspend", 58, "SelfieGifUiAdapterImpl.kt");
                int i2 = this.c;
                ekrdVar.t("Selfie GIF popup opened from OpeningSource: %s", i2 != 1 ? i2 != 2 ? "SMART_SUGGESTION" : "SHORTCUTS_SCREEN" : "CAMERA_GALLERY_BUTTON");
                this.a = 2;
                obj = xgmVar.b(this);
            }
            return fcylVar;
        }
        if (i != 1) {
            if (((Boolean) obj).booleanValue()) {
                final xgm xgmVar2 = this.b;
                final int i3 = this.c;
                xgmVar2.e.e(new fdap() { // from class: xge
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        xgm xgmVar3 = xgmVar2;
                        xgmVar3.h = (ahat) obj2;
                        if (!xgmVar3.i) {
                            auvw.k(xgmVar3.b, null, null, new xgg(xgmVar3, null), 3);
                            xgmVar3.i = true;
                        }
                        int i4 = i3;
                        xgmVar3.j = i4 == 3;
                        dmdo dmdoVar = xgmVar3.d;
                        dmdoVar.l(i4);
                        xgh xghVar = new xgh(dmdoVar);
                        xgi xgiVar = new xgi(xgmVar3, null);
                        xgj xgjVar = new xgj(dmdoVar);
                        Duration duration = xgmVar3.f.a;
                        return new dmhc(xghVar, xgiVar, xgjVar, dmdoVar, null, duration != null ? Integer.valueOf((int) duration.getSeconds()) : null, 48);
                    }
                });
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new xgk(this.b, this.c, fcxyVar);
    }
}
