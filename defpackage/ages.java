package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ages implements afyy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/targets/ProfilePhotoPickerNavigationHandler");
    public final Context b;
    public final agax c;
    public final efwo d;
    public final egej e;
    private final fcyh f;
    private final fcsu g;
    private final ecyl h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ages(Context context, agax agaxVar, efwo efwoVar, egej egejVar, ecyl ecylVar, fcyh fcyhVar, fcsu fcsuVar) {
        efwoVar.getClass();
        egejVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        this.b = context;
        this.c = agaxVar;
        this.d = efwoVar;
        this.e = egejVar;
        this.h = ecylVar;
        this.f = fcyhVar;
        this.g = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, String str, fcxy fcxyVar) throws Throwable {
        agep agepVar;
        Uri uri2;
        Intent intent;
        Uri uri3;
        if (fcxyVar instanceof agep) {
            agepVar = (agep) fcxyVar;
            int i = agepVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agepVar.d = i - Integer.MIN_VALUE;
            } else {
                agepVar = new agep(this, fcxyVar);
            }
        }
        Object objC = agepVar.b;
        Object obj = fcyl.a;
        int i2 = agepVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            uri2 = uri;
            if (str != null) {
                agepVar.a = uri;
                agepVar.e = str;
                agepVar.d = 1;
                objC = c(agepVar);
                uri3 = uri;
                if (objC == obj) {
                    return obj;
                }
            }
            Intent intentA = this.h.a(this.b, null);
            intentA.putExtra("output", uri2);
            intentA.putExtra("com.google.profile.photopicker.INTENT_SIGNED_OUT", true);
            intentA.putExtra("skip_google_photos", true);
            intent = intentA;
            intent.putExtra("com.google.profile.photopicker.SET_PHENOTYPE_CONTEXT", true);
            intent.putExtra("hide_photos_of_you", true);
            intent.putExtra("photo_accept_button_string", R.string.change_profile_picture);
            intent.putExtra("photo_picker_suggestion_tabs_title_string", R.string.change_group_icon_title);
            return intent;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = agepVar.e;
        Object obj2 = agepVar.a;
        fctl.b(objC);
        uri3 = obj2;
        uri2 = uri3;
        if (((Boolean) objC).booleanValue()) {
            ecyl ecylVar = this.h;
            Context context = this.b;
            str.getClass();
            Intent intentA2 = ecylVar.a(context, str);
            intentA2.putExtra("output", uri3);
            intent = intentA2;
        } else {
            Intent intentA3 = this.h.a(this.b, null);
            intentA3.putExtra("output", uri2);
            intentA3.putExtra("com.google.profile.photopicker.INTENT_SIGNED_OUT", true);
            intentA3.putExtra("skip_google_photos", true);
            intent = intentA3;
        }
        intent.putExtra("com.google.profile.photopicker.SET_PHENOTYPE_CONTEXT", true);
        intent.putExtra("hide_photos_of_you", true);
        intent.putExtra("photo_accept_button_string", R.string.change_profile_picture);
        intent.putExtra("photo_picker_suggestion_tabs_title_string", R.string.change_group_icon_title);
        return intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afyy
    public final /* bridge */ /* synthetic */ Object b(afzx afzxVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.f), new ager(null, this, (ageo) afzxVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        ageq ageqVar;
        cdjb cdjbVar;
        if (fcxyVar instanceof ageq) {
            ageqVar = (ageq) fcxyVar;
            int i = ageqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ageqVar.c = i - Integer.MIN_VALUE;
            } else {
                ageqVar = new ageq(this, fcxyVar);
            }
        }
        Object objC = ageqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ageqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Object objB = this.g.b();
            objB.getClass();
            cdiq cdiqVar = (cdiq) fdct.b((Optional) objB);
            if (cdiqVar == null) {
                cdjbVar = null;
                return Boolean.valueOf(cdjbVar instanceof cdiz);
            }
            eiju eijuVarA = cdiqVar.a(this.d);
            ageqVar.c = 1;
            objC = fdxs.c(eijuVarA, ageqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        cdjbVar = (cdjb) objC;
        return Boolean.valueOf(cdjbVar instanceof cdiz);
    }
}
