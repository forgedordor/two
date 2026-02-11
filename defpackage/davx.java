package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.os.UserManager;
import android.util.Base64;
import com.google.android.gms.asterism.SetAsterismConsentRequest;
import com.google.android.gms.asterism.SetAsterismConsentResponse;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class davx implements davp {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/welcome/v1/consent/AsterismProfilesConsentClientProxyImpl");
    public final fcsu a;
    public final fcsu b;
    private final Context d;
    private final fcyh e;
    private final efwo f;
    private final egej g;
    private final fcsu h;
    private final fcsu i;
    private final AtomicInteger j;
    private final fctc k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public davx(Context context, fcyh fcyhVar, fcsu fcsuVar, efwo efwoVar, egej egejVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        context.getClass();
        fcyhVar.getClass();
        efwoVar.getClass();
        egejVar.getClass();
        this.d = context;
        this.e = fcyhVar;
        this.a = fcsuVar;
        this.f = efwoVar;
        this.g = egejVar;
        this.h = fcsuVar2;
        this.i = fcsuVar3;
        this.b = fcsuVar4;
        this.j = new AtomicInteger();
        this.k = fctd.a(new fdae() { // from class: davq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ethu ethuVar = (ethu) ethv.a.createBuilder();
                etie etieVar = (etie) etif.a.createBuilder();
                etih etihVarA = dblt.a();
                etieVar.copyOnWrite();
                etif etifVar = (etif) etieVar.instance;
                etihVarA.getClass();
                etifVar.c = etihVarA;
                etifVar.b |= 1;
                ethuVar.copyOnWrite();
                ethv ethvVar = (ethv) ethuVar.instance;
                etif etifVar2 = (etif) etieVar.build();
                etifVar2.getClass();
                ethvVar.c = etifVar2;
                ethvVar.b |= 1;
                return Base64.encodeToString(((ethv) ethuVar.build()).toByteArray(), 0);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Long f() {
        UserManager userManager = (UserManager) this.d.getSystemService("user");
        if (userManager != null) {
            return Long.valueOf(userManager.getSerialNumberForUser(Process.myUserHandle()));
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object g(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.e), new davt(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.davp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, davo davoVar, fcxy fcxyVar) throws Throwable {
        davw davwVar;
        Object objB;
        if (fcxyVar instanceof davw) {
            davwVar = (davw) fcxyVar;
            int i = davwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                davwVar.c = i - Integer.MIN_VALUE;
            } else {
                davwVar = new davw(this, fcxyVar);
            }
        }
        Object obj = davwVar.a;
        Object obj2 = fcyl.a;
        int i2 = davwVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            davwVar.d = str;
            davwVar.c = 1;
            fcsu fcsuVar = this.i;
            if (fdbq.f(str, ((dawd) fcsuVar.b()).a())) {
                objB = c(str, 1, davoVar, davwVar);
            } else {
                if (!fdbq.f(str, ((dawd) fcsuVar.b()).b())) {
                    throw new IllegalArgumentException("ToS Message ID is unknown: ".concat(String.valueOf(str)));
                }
                objB = b(1, davoVar, davwVar);
            }
            obj = objB;
            if (obj != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        str = davwVar.d;
        fctl.b(obj);
        SetAsterismConsentRequest setAsterismConsentRequest = (SetAsterismConsentRequest) obj;
        setAsterismConsentRequest.getClass();
        davwVar.d = null;
        davwVar.c = 2;
        Object objD = d(setAsterismConsentRequest, str, "setConsented", davwVar);
        return objD == obj2 ? obj2 : objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, davo davoVar, fcxy fcxyVar) throws Throwable {
        davr davrVar;
        Bundle bundle;
        dblj dbljVar;
        Bundle bundle2;
        if (fcxyVar instanceof davr) {
            davrVar = (davr) fcxyVar;
            int i2 = davrVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                davrVar.c = i2 - Integer.MIN_VALUE;
            } else {
                davrVar = new davr(this, fcxyVar);
            }
        }
        Object obj = davrVar.a;
        Object obj2 = fcyl.a;
        int i3 = davrVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            dblj dbljVar2 = new dblj();
            dbljVar2.a = this.j.incrementAndGet();
            dbljVar2.b = 1;
            dbljVar2.c = 2;
            dbljVar2.h = 0;
            Context context = this.d;
            dbljVar2.i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            dbljVar2.n = context.getPackageName() + "-" + davoVar.a();
            dbljVar2.e = new Long(((cogw) this.h.b()).f().toEpochMilli());
            dbljVar2.f = i;
            dbljVar2.d = new int[]{0};
            bundle = new Bundle();
            davrVar.d = bundle;
            davrVar.e = bundle;
            davrVar.f = dbljVar2;
            davrVar.c = 1;
            Object objG = g(davrVar);
            if (objG == obj2) {
                return obj2;
            }
            obj = objG;
            dbljVar = dbljVar2;
            bundle2 = bundle;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dbljVar = davrVar.f;
            bundle = davrVar.e;
            bundle2 = davrVar.d;
            fctl.b(obj);
        }
        Long l = (Long) obj;
        if (l != null) {
            bundle.putString("android_id", String.valueOf(l.longValue()));
        }
        Long lF = f();
        if (lF != null) {
            bundle.putString("device_user_id", String.valueOf(lF.longValue()));
        }
        bundle.putString("is_pnv_consent", "true");
        bundle.putString("device_pnv_consent_source", "AM_PROFILES");
        bundle.putString("device_pnv_consent_version", "PHONE_VERIFICATION_INTL_SMS_CALLS");
        dbljVar.g = bundle2;
        return dbljVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, int i, davo davoVar, fcxy fcxyVar) throws Throwable {
        davs davsVar;
        String str2;
        dblj dbljVar;
        Bundle bundle;
        Bundle bundle2;
        String str3;
        Long l;
        Long lF;
        if (fcxyVar instanceof davs) {
            davsVar = (davs) fcxyVar;
            int i2 = davsVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                davsVar.f = i2 - Integer.MIN_VALUE;
            } else {
                davsVar = new davs(this, fcxyVar);
            }
        }
        Object objG = davsVar.d;
        Object obj = fcyl.a;
        int i3 = davsVar.f;
        if (i3 == 0) {
            fctl.b(objG);
            dblj dbljVar2 = new dblj();
            dbljVar2.a = this.j.incrementAndGet();
            dbljVar2.b = 1;
            dbljVar2.c = 2;
            davsVar.g = str;
            davsVar.a = davoVar;
            davsVar.b = dbljVar2;
            davsVar.c = i;
            davsVar.f = 1;
            Object objC = fdxs.c(this.g.b(this.f), davsVar);
            if (objC != obj) {
                str2 = str;
                dbljVar = dbljVar2;
                objG = objC;
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dbljVar = davsVar.h;
            bundle = (Bundle) davsVar.b;
            bundle2 = (Bundle) davsVar.a;
            str3 = davsVar.g;
            fctl.b(objG);
            l = (Long) objG;
            if (l != null) {
                bundle.putString("android_id", String.valueOf(l.longValue()));
            }
            lF = f();
            if (lF != null) {
                bundle.putString("device_user_id", String.valueOf(lF.longValue()));
            }
            bundle.putString("message-id", str3);
            bundle.putString("audit_token", e());
            dbljVar.g = bundle2;
            dbljVar.m = "am-profiles";
            return dbljVar.a();
        }
        i = davsVar.c;
        dbljVar = (dblj) davsVar.b;
        davoVar = (davo) davsVar.a;
        str2 = davsVar.g;
        fctl.b(objG);
        dbljVar.l = (String) objG;
        dbljVar.h = 3;
        dbljVar.j = str2;
        Context context = this.d;
        dbljVar.k = craf.c(context).toString();
        dbljVar.i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        dbljVar.e = new Long(((cogw) this.h.b()).f().toEpochMilli());
        dbljVar.n = context.getPackageName() + "-" + davoVar.a();
        dbljVar.f = i;
        bundle = new Bundle();
        davsVar.g = str2;
        davsVar.a = bundle;
        davsVar.b = bundle;
        davsVar.h = dbljVar;
        davsVar.f = 2;
        objG = g(davsVar);
        if (objG != obj) {
            bundle2 = bundle;
            str3 = str2;
            l = (Long) objG;
            if (l != null) {
            }
            lF = f();
            if (lF != null) {
            }
            bundle.putString("message-id", str3);
            bundle.putString("audit_token", e());
            dbljVar.g = bundle2;
            dbljVar.m = "am-profiles";
            return dbljVar.a();
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(SetAsterismConsentRequest setAsterismConsentRequest, String str, String str2, fcxy fcxyVar) throws Throwable {
        davv davvVar;
        String str3;
        String str4;
        String str5;
        fcyh fcyhVarA;
        davu davuVar;
        String str6;
        String str7;
        SetAsterismConsentRequest setAsterismConsentRequest2 = setAsterismConsentRequest;
        if (fcxyVar instanceof davv) {
            davvVar = (davv) fcxyVar;
            int i = davvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                davvVar.d = i - Integer.MIN_VALUE;
            } else {
                davvVar = new davv(this, fcxyVar);
            }
        }
        Object objA = davvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = davvVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            try {
                fcyhVarA = eicg.a(this.e);
                davuVar = new davu(null, this, setAsterismConsentRequest2);
                davvVar.a = setAsterismConsentRequest2;
                str3 = str;
            } catch (Throwable th) {
                th = th;
                str3 = str;
            }
            try {
                davvVar.e = str3;
                str4 = str2;
                try {
                    davvVar.f = str4;
                    davvVar.d = 1;
                    objA = fdin.a(fcyhVarA, davuVar, davvVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    str6 = str3;
                    str7 = str4;
                    int i3 = ((SetAsterismConsentResponse) objA).a;
                    ekrw ekrwVarH = c.h();
                    ekrwVarH.X(eksq.a, "BugleWelcome");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/consent/AsterismProfilesConsentClientProxyImpl", "logOperationSuccess", 104, "AsterismProfilesConsentClientProxyImpl.kt")).J("Asterism %s operation for message-id: %s  succeeded with request-code: %s and audit-token: %s", str7, str6, Integer.valueOf(i3), e());
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    str5 = str3;
                    ekrw ekrwVarI = c.i();
                    ekrwVarI.X(eksq.a, "BugleWelcome");
                    ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/welcome/v1/consent/AsterismProfilesConsentClientProxyImpl", "logOperationFailure", 122, "AsterismProfilesConsentClientProxyImpl.kt")).J("Asterism %s operation for message-id: %s failed with request-code: %s and audit-token: %s", str4, str5, Integer.valueOf(setAsterismConsentRequest2.a), e());
                    return false;
                }
            } catch (Throwable th3) {
                th = th3;
                str4 = str2;
                str5 = str3;
                ekrw ekrwVarI2 = c.i();
                ekrwVarI2.X(eksq.a, "BugleWelcome");
                ((ekrd) ((ekrd) ekrwVarI2).g(th).h("com/google/android/apps/messaging/welcome/v1/consent/AsterismProfilesConsentClientProxyImpl", "logOperationFailure", 122, "AsterismProfilesConsentClientProxyImpl.kt")).J("Asterism %s operation for message-id: %s failed with request-code: %s and audit-token: %s", str4, str5, Integer.valueOf(setAsterismConsentRequest2.a), e());
                return false;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str8 = davvVar.f;
        String str9 = davvVar.e;
        Object obj = davvVar.a;
        try {
            fctl.b(objA);
            str7 = str8;
            setAsterismConsentRequest2 = obj;
            str6 = str9;
            try {
                int i32 = ((SetAsterismConsentResponse) objA).a;
                ekrw ekrwVarH2 = c.h();
                ekrwVarH2.X(eksq.a, "BugleWelcome");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/welcome/v1/consent/AsterismProfilesConsentClientProxyImpl", "logOperationSuccess", 104, "AsterismProfilesConsentClientProxyImpl.kt")).J("Asterism %s operation for message-id: %s  succeeded with request-code: %s and audit-token: %s", str7, str6, Integer.valueOf(i32), e());
                return true;
            } catch (Throwable th4) {
                th = th4;
                str4 = str7;
                str5 = str6;
            }
        } catch (Throwable th5) {
            th = th5;
            str4 = str8;
            setAsterismConsentRequest2 = obj;
            str5 = str9;
        }
        ekrw ekrwVarI22 = c.i();
        ekrwVarI22.X(eksq.a, "BugleWelcome");
        ((ekrd) ((ekrd) ekrwVarI22).g(th).h("com/google/android/apps/messaging/welcome/v1/consent/AsterismProfilesConsentClientProxyImpl", "logOperationFailure", 122, "AsterismProfilesConsentClientProxyImpl.kt")).J("Asterism %s operation for message-id: %s failed with request-code: %s and audit-token: %s", str4, str5, Integer.valueOf(setAsterismConsentRequest2.a), e());
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        return (String) this.k.a();
    }
}
