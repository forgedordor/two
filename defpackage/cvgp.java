package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvgp implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cvgs b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvgp(fdpm fdpmVar, cvgs cvgsVar) {
        this.a = fdpmVar;
        this.b = cvgsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cvgo cvgoVar;
        boolean z;
        Iterator it;
        cvga cvgaVar;
        Iterator it2;
        ekrg ekrgVar;
        String str;
        String string;
        cvfy cvfyVar;
        cvgp cvgpVar = this;
        if (fcxyVar instanceof cvgo) {
            cvgoVar = (cvgo) fcxyVar;
            int i = cvgoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvgoVar.b = i - Integer.MIN_VALUE;
            } else {
                cvgoVar = new cvgo(cvgpVar, fcxyVar);
            }
        }
        Object obj2 = cvgoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvgoVar.b;
        int i3 = 1;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = cvgpVar.a;
            ckcl ckclVar = (ckcl) obj;
            boolean z2 = ckclVar.a == ckbz.TOGGLE_STATE_ENABLED;
            List list = ckclVar.b;
            if (list.isEmpty()) {
                z = false;
                boolean z3 = (z2 || z) ? false : true;
                ekrg ekrgVar2 = cvgs.a;
                ((ekrd) ekrgVar2.e().h("com/google/android/apps/messaging/ui/appsettings/rcssettings/RcsStatusUiAdapter$special$$inlined$map$3$2", "emit", 121, "RcsStatusUiAdapter.kt")).I("rcsEnabled: %s, rcsConsentNeededForAllSims: %s, showRcsSimStatuses: %s", Boolean.valueOf(z2), Boolean.valueOf(z), Boolean.valueOf(z3));
                ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    ckci ckciVar = (ckci) it.next();
                    ekrd ekrdVar = (ekrd) ekrgVar2.e().h("com/google/android/apps/messaging/ui/appsettings/rcssettings/RcsStatusUiAdapter$special$$inlined$map$3$2", "emit", 131, "RcsStatusUiAdapter.kt");
                    String strA = cvgb.a(ckciVar.b);
                    ckbw ckbwVar = ckciVar.f;
                    boolean z4 = ckciVar.a;
                    Boolean boolValueOf = Boolean.valueOf(z4);
                    boolean z5 = ckciVar.g;
                    ekrdVar.J("creating RcsSimStatusUiData for %s, rcsSettingsCode: %s, rcsEnabled: %s, rcsConsentNeededForSim: %s", strA, ckbwVar, boolValueOf, Boolean.valueOf(z5));
                    cvgs cvgsVar = cvgpVar.b;
                    int i4 = i3;
                    String str2 = ckciVar.d;
                    String str3 = ckciVar.e;
                    int i5 = ckciVar.c;
                    if (str2.length() <= 0 || str3.length() <= 0) {
                        it2 = it;
                        ekrgVar = ekrgVar2;
                        if (str2.length() > 0) {
                            str = str2;
                        } else if (str3.length() > 0) {
                            str = str3;
                        } else {
                            Context context = cvgsVar.b;
                            Object[] objArr = new Object[i4];
                            objArr[0] = Integer.valueOf(i5);
                            string = context.getString(R.string.rcs_status_sim_slot, objArr);
                            string.getClass();
                        }
                        if (ckbwVar.ordinal() == 1) {
                            String string2 = cvgsVar.b.getString(R.string.rcs_status_disconnected);
                            string2.getClass();
                            cvfyVar = new cvfy(string2, R.color.settings_rcs_indicator_disconnected);
                        } else {
                            String string3 = cvgsVar.b.getString(R.string.rcs_status_connected);
                            string3.getClass();
                            cvfyVar = new cvfy(string3, R.color.settings_rcs_indicator_connected);
                        }
                        cvfy cvfyVar2 = cvfyVar;
                        boolean z6 = (z4 || z5) ? false : true;
                        cvge cvgeVar = new cvge(cvgsVar, ckciVar);
                        String string4 = cvgsVar.b.getString(R.string.rcs_status_multi_sim_checkbox_content_description, new Integer(i5));
                        string4.getClass();
                        arrayList.add(new cvfz(str, cvfyVar2, z6, cvgeVar, string4));
                        cvgpVar = this;
                        i3 = 1;
                        it = it2;
                        ekrgVar2 = ekrgVar;
                    } else {
                        it2 = it;
                        Context context2 = cvgsVar.b;
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = str2;
                        objArr2[i4] = str3;
                        ekrgVar = ekrgVar2;
                        string = context2.getString(R.string.rcs_status_title_carrier_name_and_phone_number, objArr2);
                        string.getClass();
                    }
                    str = string;
                    if (ckbwVar.ordinal() == 1) {
                    }
                    cvfy cvfyVar22 = cvfyVar;
                    if (z4) {
                    }
                    cvge cvgeVar2 = new cvge(cvgsVar, ckciVar);
                    String string42 = cvgsVar.b.getString(R.string.rcs_status_multi_sim_checkbox_content_description, new Integer(i5));
                    string42.getClass();
                    arrayList.add(new cvfz(str, cvfyVar22, z6, cvgeVar2, string42));
                    cvgpVar = this;
                    i3 = 1;
                    it = it2;
                    ekrgVar2 = ekrgVar;
                }
                cvgaVar = new cvga(z3, arrayList);
                cvgoVar.b = i3;
                if (fdpmVar.fO(cvgaVar, cvgoVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (!list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (!((ckci) it3.next()).g) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                if (z2) {
                    ekrg ekrgVar22 = cvgs.a;
                    ((ekrd) ekrgVar22.e().h("com/google/android/apps/messaging/ui/appsettings/rcssettings/RcsStatusUiAdapter$special$$inlined$map$3$2", "emit", 121, "RcsStatusUiAdapter.kt")).I("rcsEnabled: %s, rcsConsentNeededForAllSims: %s, showRcsSimStatuses: %s", Boolean.valueOf(z2), Boolean.valueOf(z), Boolean.valueOf(z3));
                    ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    cvgaVar = new cvga(z3, arrayList2);
                    cvgoVar.b = i3;
                    if (fdpmVar.fO(cvgaVar, cvgoVar) == fcylVar) {
                    }
                }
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
