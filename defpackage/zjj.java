package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zjj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/cardstone/EmergencyQuestionnaireCardstoneUiAdapter");
    public final Context b;
    public final fdjx c;
    public final vwg d;
    public final fdat e;
    public final fdat f;
    public final ccxe g;
    private final fdjx h;
    private final ajlu i;
    private final ajlw j;
    private final ynm k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zjj(Context context, fdjx fdjxVar, fdjx fdjxVar2, ajlu ajluVar, ajlw ajlwVar, vwg vwgVar, ccxe ccxeVar, ynm ynmVar, aquq aquqVar) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        ajluVar.getClass();
        ajlwVar.getClass();
        vwgVar.getClass();
        ynmVar.getClass();
        aquqVar.getClass();
        this.b = context;
        this.h = fdjxVar;
        this.c = fdjxVar2;
        this.i = ajluVar;
        this.j = ajlwVar;
        this.d = vwgVar;
        this.g = ccxeVar;
        this.k = ynmVar;
        this.e = auxh.d(new zjf(this), fdjxVar);
        this.f = auxh.d(new zje(this), fdjxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ziu a(String str, final MessageId messageId) {
        Context context = this.b;
        String string = context.getString(R.string.emergency_questionnaire_card_title);
        string.getClass();
        String string2 = context.getString(R.string.emergency_questionnaire_card_subtitle);
        string2.getClass();
        Set setB = str != null ? fcwm.b(str) : fcvq.a;
        List list = zjk.g;
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        fcue fcueVar = new fcue((fcuh) list);
        while (fcueVar.hasNext()) {
            zjk zjkVar = (zjk) fcueVar.next();
            String strName = zjkVar.name();
            String string3 = context.getString(zjkVar.i);
            string3.getClass();
            arrayList.add(new dkbm(strName, zjkVar.h, string3));
        }
        return new ziu(null, new diyr(string, string2, fcva.b(new dkbn(setB, arrayList, new fdap() { // from class: zix
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str2 = (String) obj;
                str2.getClass();
                this.a.e.a(zjk.a(str2), messageId);
                return fctx.a;
            }
        }))), messageId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (defpackage.fdxs.c(r1, r2) == r3) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final String str, fcxy fcxyVar) throws Throwable {
        zji zjiVar;
        if (fcxyVar instanceof zji) {
            zjiVar = (zji) fcxyVar;
            int i = zjiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zjiVar.c = i - Integer.MIN_VALUE;
            } else {
                zjiVar = new zji(this, fcxyVar);
            }
        }
        Object objC = zjiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zjiVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ajlu ajluVar = this.i;
            ajna ajnaVar = ajna.BEST_AVAILABLE;
            amwf amwfVar = new amwf() { // from class: ziz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.amwf
                public final /* synthetic */ ekgb a() {
                    int i3 = ekgb.d;
                    return ekoe.a;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.amwf, defpackage.amvr
                public final /* synthetic */ String b() {
                    return "text/plain";
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.amwf
                public final String c() {
                    return str;
                }
            };
            int i3 = ekgb.d;
            eiju eijuVarK = ajluVar.k(ajnaVar, amwfVar, ekoe.a, null, null, null, elny.EMERGENCY_QUESTIONNAIRE, null, null);
            eijuVarK.getClass();
            zjiVar.c = 1;
            objC = fdxs.c(eijuVarK, zjiVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        ajlx ajlxVar = (ajlx) objC;
        if (ajlxVar == null) {
            ((ekrd) a.j().h("com/google/android/apps/messaging/conversation2/messagelist/message/cardstone/EmergencyQuestionnaireCardstoneUiAdapter", "sendMessage", 233, "EmergencyQuestionnaireCardstoneUiAdapter.kt")).q("Failed to prepare content for sending emergency conversation option");
            return fctx.a;
        }
        this.k.c();
        eiju eijuVarB = this.j.b(ajlxVar);
        eijuVarB.getClass();
        zjiVar.c = 2;
    }
}
