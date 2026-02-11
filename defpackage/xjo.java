package defpackage;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.widget.Toast;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.conversation2.bottomcontent.composerow.draft.attachment.RichLocation;
import j$.time.Duration;
import j$.util.Optional;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xjo implements xjc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl");
    public final fdjx b;
    public final Context c;
    public final afzc d;
    public final dnhq e;
    public final lwn f;
    public final ahax g;
    public final cliy h;
    public final fcsu i;
    public final arjv j;
    private final Optional k;
    private final fduj l;
    private final fcsu m;
    private final Duration n;
    private final fduj o;
    private final aaft p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xjo(fdjx fdjxVar, Context context, Optional optional, fduj fdujVar, afzc afzcVar, dnhq dnhqVar, aaft aaftVar, lwn lwnVar, ahax ahaxVar, cliy cliyVar, fcsu fcsuVar, Duration duration, fcsu fcsuVar2, fduj fdujVar2, arjv arjvVar) {
        fdjxVar.getClass();
        context.getClass();
        optional.getClass();
        fdujVar.getClass();
        afzcVar.getClass();
        dnhqVar.getClass();
        aaftVar.getClass();
        ahaxVar.getClass();
        cliyVar.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.c = context;
        this.k = optional;
        this.l = fdujVar;
        this.d = afzcVar;
        this.e = dnhqVar;
        this.p = aaftVar;
        this.f = lwnVar;
        this.g = ahaxVar;
        this.h = cliyVar;
        this.m = fcsuVar;
        this.n = duration;
        this.i = fcsuVar2;
        this.o = fdujVar2;
        this.j = arjvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        xjm xjmVar;
        if (fcxyVar instanceof xjm) {
            xjmVar = (xjm) fcxyVar;
            int i = xjmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xjmVar.c = i - Integer.MIN_VALUE;
            } else {
                xjmVar = new xjm(this, fcxyVar);
            }
        }
        Object objA = xjmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xjmVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.o;
            xjmVar.c = 1;
            objA = fdtc.a(fdujVar, xjmVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        aoff aoffVar = (aoff) objA;
        if (aoffVar != aoff.d && aoffVar != aoff.e) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if (r5 == r3) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x014f, code lost:
    
        if (r0 != r3) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, kun kunVar, fcxy fcxyVar) throws Throwable {
        xjn xjnVar;
        RuntimeException runtimeException;
        String str2;
        kun kunVar2;
        Object objA;
        boolean z;
        Object objA2;
        String str3;
        kun kunVar3;
        aeo aeoVar;
        Object obj;
        Object obj2;
        wab wabVar;
        if (fcxyVar instanceof xjn) {
            xjnVar = (xjn) fcxyVar;
            int i = xjnVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xjnVar.f = i - Integer.MIN_VALUE;
            } else {
                xjnVar = new xjn(this, fcxyVar);
            }
        }
        Object objF = xjnVar.d;
        Object obj3 = fcyl.a;
        int i2 = xjnVar.f;
        try {
        } catch (RuntimeException e) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "launchLocationActivity", 157, "LocationHandlerImpl.kt")).q("Unable to launch location picker");
            aaft aaftVar = this.p;
            String string = this.c.getString(R.string.location_shortcut_navigation_error);
            string.getClass();
            aafw aafwVar = new aafw(string, null, true, 0, null, 117);
            xjnVar.a = e;
            xjnVar.b = null;
            xjnVar.c = null;
            xjnVar.g = null;
            xjnVar.h = null;
            xjnVar.f = 4;
            if (aaftVar.a(aafwVar, xjnVar) != obj3) {
                runtimeException = e;
            }
        }
        if (i2 == 0) {
            fctl.b(objF);
            if (!((aqtu) this.i.b()).a()) {
                str2 = str;
                kunVar2 = kunVar;
                aeo aeoVar2 = new aeo();
                z = true;
                Intent intent = new Intent(this.c, (Class<?>) this.k.get());
                fduj fdujVar = this.l;
                xjnVar.a = kunVar2;
                xjnVar.b = intent;
                xjnVar.c = intent;
                xjnVar.g = str2;
                xjnVar.h = aeoVar2;
                xjnVar.f = 2;
                objA2 = fdtc.a(fdujVar, xjnVar);
                if (objA2 != obj3) {
                    str3 = str2;
                    objF = objA2;
                    kunVar3 = kunVar2;
                    aeoVar = aeoVar2;
                    obj = intent;
                    obj2 = obj;
                    if (!(objF instanceof wab)) {
                    }
                    if (wabVar != null) {
                    }
                }
                return obj3;
            }
            str2 = str;
            xjnVar.a = str2;
            kunVar2 = kunVar;
            xjnVar.b = kunVar2;
            xjnVar.f = 1;
            objA = a(xjnVar);
        } else if (i2 == 1) {
            kunVar2 = (kun) xjnVar.b;
            String str4 = (String) xjnVar.a;
            fctl.b(objF);
            objA = objF;
            str2 = str4;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    fctl.b(objF);
                    e((adh) objF);
                    return xiz.a;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                runtimeException = (RuntimeException) xjnVar.a;
                fctl.b(objF);
                return new xiy(runtimeException);
            }
            aeoVar = xjnVar.h;
            str3 = xjnVar.g;
            obj = xjnVar.c;
            obj2 = (Intent) xjnVar.b;
            kunVar3 = (kun) xjnVar.a;
            fctl.b(objF);
            z = true;
            wabVar = !(objF instanceof wab) ? (wab) objF : null;
            if (wabVar != null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "launchLocationActivity", 140, "LocationHandlerImpl.kt")).q("Not launching location picker because transport is not enabled");
                return new xja(null);
            }
            ((Intent) obj).putExtra("message_type", wabVar.f().a);
            agau agauVar = new agau(str3, aeoVar, obj2, kunVar3);
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "launchLocationActivity", 153, "LocationHandlerImpl.kt")).q("Launching location picker.");
            this.f.d("location_saved_state_pending_result", Boolean.valueOf(z));
            afzc afzcVar = this.d;
            xjnVar.a = null;
            xjnVar.b = null;
            xjnVar.c = null;
            xjnVar.g = null;
            xjnVar.h = null;
            xjnVar.f = 3;
            objF = afzcVar.f(agauVar, xjnVar);
        }
        if (((Boolean) objA).booleanValue()) {
            c();
            return xix.a;
        }
        aeo aeoVar22 = new aeo();
        z = true;
        Intent intent2 = new Intent(this.c, (Class<?>) this.k.get());
        fduj fdujVar2 = this.l;
        xjnVar.a = kunVar2;
        xjnVar.b = intent2;
        xjnVar.c = intent2;
        xjnVar.g = str2;
        xjnVar.h = aeoVar22;
        xjnVar.f = 2;
        objA2 = fdtc.a(fdujVar2, xjnVar);
        if (objA2 != obj3) {
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        deep deepVar = new deep();
        ddnn ddnnVar = (ddnn) this.m.b();
        ddnh ddnhVar = new ddnh();
        ddnhVar.c(100);
        ddnhVar.b(this.n.toMillis());
        dclh.b(true, "maxUpdateAgeMillis must be greater than or equal to 0");
        ddnhVar.a = 10000L;
        ddnp.b(2);
        ddnhVar.b = 2;
        defn defnVarA = ddnnVar.a(ddnhVar.a(), deepVar.a);
        final fdap fdapVar = new fdap() { // from class: xjd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                xjo xjoVar = this.a;
                Location location = (Location) obj;
                if (location == null) {
                    xjoVar.d(new IllegalStateException("Location is null"));
                } else {
                    String strA = bbgx.a(location.getLatitude(), location.getLongitude());
                    ekrw ekrwVarE = xjo.a.e();
                    ekrwVarE.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "handleLatLngResult", 291, "LocationHandlerImpl.kt")).D("Setting location url as attachment, uri %s, location %s", strA, location);
                    strA.getClass();
                    auvw.k(xjoVar.b, null, null, new xji(xjoVar, new RichLocation(strA, location.getLatitude(), location.getLongitude()), null), 3);
                }
                return fctx.a;
            }
        };
        defnVarA.a(new defh() { // from class: xje
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.defh
            public final void e(Object obj) {
                fdapVar.invoke(obj);
            }
        });
        defnVarA.t(new defe() { // from class: xjf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.defe
            public final void d(Exception exc) {
                this.a.d(exc);
            }
        });
        if (this.j.a()) {
            Toast.makeText(this.c, R.string.location_shortcut_satellite_finding_location, 1).show();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Exception exc) {
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ((ekrd) ekrwVarJ).g(exc).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "handleLocationFailure", 275, "LocationHandlerImpl.kt")).q("Unable to attach location directly");
        auvw.k(this.b, null, null, new xjl(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(adh adhVar) {
        this.f.d("location_saved_state_pending_result", false);
        int i = adhVar.a;
        if (i != -1) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "handleLocationResult", 190, "LocationHandlerImpl.kt")).r("Location picker did not succeed. resultCode %s", i);
            return;
        }
        Intent intent = adhVar.b;
        if (intent == null) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "handleLocationResult", 195, "LocationHandlerImpl.kt")).q("Location picker succeeded with null data");
            return;
        }
        Uri data = intent.getData();
        String stringExtra = intent.getStringExtra("location_url");
        Location location = (Location) (Build.VERSION.SDK_INT > 33 ? (Parcelable) intent.getParcelableExtra("location_extra", Location.class) : intent.getParcelableExtra("location_extra"));
        if (data == null || stringExtra == null || location == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "handleLocationResult", 224, "LocationHandlerImpl.kt")).I("Missing data, not setting location, dataUri %s, locationUrl %s, location %s", data, stringExtra, location);
            return;
        }
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/shortcuts/location/LocationHandlerImpl", "handleLocationResult", 205, "LocationHandlerImpl.kt")).I("Setting location url as attachment, dataUri %s, locationUrl %s, location %s", data, stringExtra, location);
        if (fdbq.f(data, Uri.EMPTY)) {
            this.e.f(new RichLocation(stringExtra, location.getLatitude(), location.getLongitude()));
        } else {
            Objects.toString(data);
            throw new IllegalStateException("Location picker result data URI is ".concat(data.toString()));
        }
    }
}
