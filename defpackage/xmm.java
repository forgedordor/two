package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xmm implements xmg {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/selfphonenumber/EnterSelfPhoneNumberDialogImpl");
    public final fdjx b;
    public final fdpl c;
    public final fcsu d;
    public final cuur e;
    private final Context f;
    private final fdpl g;
    private final aofc h;
    private final ahax i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xmm(Context context, fdjx fdjxVar, fdpl fdplVar, fdpl fdplVar2, aofc aofcVar, fcsu fcsuVar, cuur cuurVar, ahax ahaxVar) {
        context.getClass();
        fdjxVar.getClass();
        fdplVar2.getClass();
        aofcVar.getClass();
        fcsuVar.getClass();
        cuurVar.getClass();
        ahaxVar.getClass();
        this.f = context;
        this.b = fdjxVar;
        this.c = fdplVar;
        this.g = fdplVar2;
        this.h = aofcVar;
        this.d = fcsuVar;
        this.e = cuurVar;
        this.i = ahaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.xmg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        xmj xmjVar;
        String str;
        if (fcxyVar instanceof xmj) {
            xmjVar = (xmj) fcxyVar;
            int i = xmjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xmjVar.c = i - Integer.MIN_VALUE;
            } else {
                xmjVar = new xmj(this, fcxyVar);
            }
        }
        Object obj = xmjVar.a;
        Object obj2 = fcyl.a;
        int i2 = xmjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/selfphonenumber/EnterSelfPhoneNumberDialogImpl", "show", 52, "EnterSelfPhoneNumberDialogImpl.kt")).q("Displaying EnterSelfPhoneNumber dialog prompt.");
            String string = this.f.getString(R.string.enter_phone_number_dialog_title);
            string.getClass();
            xmjVar.d = string;
            xmjVar.c = 1;
            Object objB = b(xmjVar);
            if (objB == obj2) {
                return obj2;
            }
            str = string;
            obj = objB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = xmjVar.d;
            fctl.b(obj);
            str = str2;
        }
        Context context = this.f;
        String string2 = context.getString(android.R.string.ok);
        string2.getClass();
        String string3 = context.getString(android.R.string.cancel);
        string3.getClass();
        String string4 = context.getString(R.string.enter_phone_number_hint);
        string4.getClass();
        final xms xmsVar = new xms(str, (String) obj, string2, string3, string4);
        ahax ahaxVar = this.i;
        final xmk xmkVar = new xmk(this);
        String str3 = xmsVar.a;
        String str4 = xmsVar.b;
        dkep dkepVar = xmsVar.h;
        String str5 = xmsVar.d;
        xmsVar.f = new djmn(str3, fcva.b(dkepVar), null, str4, null, null, new dktq(xmsVar.c, new fdae() { // from class: xmq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fdap fdapVar = xmkVar;
                xms xmsVar2 = xmsVar;
                fdapVar.invoke(xmsVar2.e);
                ahat ahatVar = xmsVar2.g;
                if (ahatVar == null) {
                    fdbq.c("popupController");
                    ahatVar = null;
                }
                ahatVar.a();
                return fctx.a;
            }
        }), new dktq(str5, new fdae() { // from class: xmp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ahat ahatVar = xmsVar.g;
                if (ahatVar == null) {
                    fdbq.c("popupController");
                    ahatVar = null;
                }
                ahatVar.a();
                return fctx.a;
            }
        }), null, 308);
        ahaxVar.d(true, new fdap() { // from class: xmr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj3) {
                ahat ahatVar = (ahat) obj3;
                ahatVar.getClass();
                xms xmsVar2 = xmsVar;
                xmsVar2.g = ahatVar;
                djmn djmnVar = xmsVar2.f;
                djmnVar.getClass();
                return djmnVar;
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        xmh xmhVar;
        aoer aoerVar;
        if (fcxyVar instanceof xmh) {
            xmhVar = (xmh) fcxyVar;
            int i = xmhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xmhVar.d = i - Integer.MIN_VALUE;
            } else {
                xmhVar = new xmh(this, fcxyVar);
            }
        }
        Object objC = xmhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = xmhVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            fdpl fdplVar = this.c;
            xmhVar.d = 1;
            objC = fdtc.c(fdplVar, xmhVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = xmhVar.a;
            fctl.b(objC);
            aoerVar = obj;
            ekgb ekgbVar = (ekgb) objC;
            if (aoerVar != null) {
                return "";
            }
            String strQ = aoerVar.q();
            if (ekgbVar.size() > 1) {
                String string = this.f.getString(R.string.enter_phone_number_dialog_body_for_sim, strQ);
                string.getClass();
                return string;
            }
            String string2 = this.f.getString(R.string.enter_phone_number_dialog_body);
            string2.getClass();
            return string2;
        }
        fctl.b(objC);
        fdpl fdplVar2 = this.g;
        aoer aoerVar2 = (aoer) objC;
        xmhVar.a = aoerVar2;
        xmhVar.d = 2;
        Object objA = fdtc.a(fdplVar2, xmhVar);
        if (objA != fcylVar) {
            aoerVar = aoerVar2;
            objC = objA;
            ekgb ekgbVar2 = (ekgb) objC;
            if (aoerVar != null) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(SelfIdentityId selfIdentityId, alqm alqmVar, fcxy fcxyVar) throws Throwable {
        xml xmlVar;
        if (fcxyVar instanceof xml) {
            xmlVar = (xml) fcxyVar;
            int i = xmlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xmlVar.c = i - Integer.MIN_VALUE;
            } else {
                xmlVar = new xml(this, fcxyVar);
            }
        }
        Object objC = xmlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xmlVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarG = this.h.g(selfIdentityId, alqmVar);
            eijuVarG.getClass();
            xmlVar.c = 1;
            objC = fdxs.c(eijuVarG, xmlVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return fctx.a;
    }
}
