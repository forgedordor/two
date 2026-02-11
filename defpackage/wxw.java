package defpackage;

import com.google.android.apps.messaging.R;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wxw implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wyf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wxw(fdpm fdpmVar, wyf wyfVar) {
        this.a = fdpmVar;
        this.b = wyfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wxv wxvVar;
        djdh djdhVar;
        if (fcxyVar instanceof wxv) {
            wxvVar = (wxv) fcxyVar;
            int i = wxvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wxvVar.b = i - Integer.MIN_VALUE;
            } else {
                wxvVar = new wxv(this, fcxyVar);
            }
        }
        Object obj2 = wxvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wxvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Instant instant = (Instant) obj;
            if (instant != null) {
                ekrw ekrwVarF = wyf.a.f();
                ekrwVarF.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl$createUiData$$inlined$map$2$2", "emit", 71, "ScheduledSendUiAdapterImpl.kt")).t("Showing scheduled row: %s", instant);
                final wyf wyfVar = this.b;
                String strA = wyfVar.e.a(instant);
                strA.getClass();
                djdhVar = new djdh(strA, wyfVar.b.getString(R.string.scheduled_send_dismiss_content_description), new fdae() { // from class: wxq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        wyfVar.a();
                        return fctx.a;
                    }
                }, new fdae() { // from class: wxr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        wyfVar.d.c(new fdap() { // from class: wxp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                vvw vvwVar = (vvw) obj3;
                                vvwVar.getClass();
                                return vvw.c(vvwVar, null, null, null, false, null, null, false, 0, null, 1983);
                            }
                        });
                        return fctx.a;
                    }
                });
            } else {
                ekrw ekrwVarF2 = wyf.a.f();
                ekrwVarF2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/scheduledsend/ScheduledSendUiAdapterImpl$createUiData$$inlined$map$2$2", "emit", 74, "ScheduledSendUiAdapterImpl.kt")).q("Hiding scheduled row");
                djdhVar = null;
            }
            wxvVar.b = 1;
            if (fdpmVar.fO(djdhVar, wxvVar) == fcylVar) {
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
