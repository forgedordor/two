package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnhi implements dnhb {
    public final dngc a;
    public final eg b;
    private final Set c;
    private final dnhj d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnhi(Activity activity, Optional optional, dngc dngcVar) {
        activity.getClass();
        dngcVar.getClass();
        this.a = dngcVar;
        this.c = new LinkedHashSet();
        this.d = (dnhj) fdct.b(optional);
        if (!(activity instanceof eg)) {
            throw new IllegalStateException("Check failed.");
        }
        this.b = (eg) activity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhb
    public final /* synthetic */ Object a(List list, boolean z, fcxy fcxyVar) {
        return dngz.b(this, list, z, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x0131 */
    /* JADX DEBUG: Type inference failed for r11v2. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v0, types: [dnhb, dnhi] */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    @Override // defpackage.dnhb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        dnhd dnhdVar;
        List list2;
        boolean zIsEmpty;
        List list3;
        ?? r2;
        boolean zBooleanValue;
        if (fcxyVar instanceof dnhd) {
            dnhdVar = (dnhd) fcxyVar;
            int i = dnhdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnhdVar.e = i - Integer.MIN_VALUE;
            } else {
                dnhdVar = new dnhd(this, fcxyVar);
            }
        }
        Object objA = dnhdVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dnhdVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            dnhdVar.a = list;
            dnhdVar.e = 1;
            objA = a(list, true, dnhdVar);
            list2 = list;
            if (objA != fcylVar) {
            }
        }
        if (i2 == 1) {
            ?? r14 = dnhdVar.a;
            fctl.b(objA);
            list2 = r14;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objA);
                    return objA;
                }
                zBooleanValue = dnhdVar.b;
                r2 = dnhdVar.a;
                fctl.b(objA);
                if (!zBooleanValue) {
                    zIsEmpty = false;
                    return Boolean.valueOf(zIsEmpty);
                }
                dnhdVar.a = null;
                dnhdVar.e = 4;
                Object objB = b(r2, dnhdVar);
                return objB == fcylVar ? fcylVar : objB;
            }
            ?? r142 = dnhdVar.a;
            fctl.b(objA);
            list3 = r142;
            r2 = list3;
            zBooleanValue = ((Boolean) objA).booleanValue();
            if (zBooleanValue) {
                dnhdVar.a = r2;
                dnhdVar.b = true;
                dnhdVar.e = 3;
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                eg egVar = this.b;
                intent.setData(Uri.fromParts("package", egVar.getApplicationContext().getPackageName(), null));
                Bundle bundle = new Bundle();
                bundle.putString(":settings:fragment_args_key", "permission_settings");
                intent.putExtra(":settings:show_fragment_args", bundle);
                intent.addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                Object objB2 = dpgw.b(egVar, intent, dnhdVar);
                if (objB2 != fcylVar) {
                    objB2 = fctx.a;
                }
                if (objB2 != fcylVar) {
                }
            }
            if (!zBooleanValue) {
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((Map) objA).entrySet()) {
            if (!((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            ekgb ekgbVar = ((dngy) obj).k;
            if (!(ekgbVar instanceof Collection) || !ekgbVar.isEmpty()) {
                ekqh it = ekgbVar.iterator();
                while (it.hasNext()) {
                    if (kul.b(this.b, (String) it.next())) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        if (arrayList.isEmpty()) {
            zIsEmpty = setKeySet.isEmpty();
            return Boolean.valueOf(zIsEmpty);
        }
        dnhdVar.a = list2;
        dnhdVar.e = 2;
        objA = g(arrayList, dnhdVar);
        list3 = list2;
        if (objA != fcylVar) {
            r2 = list3;
            zBooleanValue = ((Boolean) objA).booleanValue();
            if (zBooleanValue) {
            }
            if (!zBooleanValue) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhb
    public final /* synthetic */ boolean c(List list) {
        return dngz.c(this, list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dnhb
    public final boolean d(dngy dngyVar) {
        dngyVar.getClass();
        ekgb ekgbVar = dngyVar.k;
        if ((ekgbVar instanceof Collection) && ekgbVar.isEmpty()) {
            return false;
        }
        ekqh it = ekgbVar.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            eg egVar = this.b;
            if (kxj.c(egVar, str) == 0) {
                ekgb ekgbVar2 = dngyVar.m;
                if ((ekgbVar2 instanceof Collection) && ekgbVar2.isEmpty()) {
                    return true;
                }
                ekqh it2 = ekgbVar2.iterator();
                while (it2.hasNext()) {
                    if (kxj.c(egVar, (String) it2.next()) != -1) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhb
    public final /* synthetic */ Object e(dngy dngyVar, fcxy fcxyVar) {
        return dngz.a(this, dngyVar, true, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, int i, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        dnhe dnheVar;
        String str2;
        if (fcxyVar instanceof dnhe) {
            dnheVar = (dnhe) fcxyVar;
            int i2 = dnheVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dnheVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dnheVar = new dnhe(this, fcxyVar);
            }
        }
        Object obj = dnheVar.a;
        Object obj2 = fcyl.a;
        int i3 = dnheVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            String strF = i > 0 ? a.f(i, str, "_") : str;
            Set set = this.c;
            if (set.contains(strF)) {
                dnheVar.c = 1;
                Object objF = f(str, i + 1, fdatVar, dnheVar);
                if (objF != obj2) {
                    return objF;
                }
            } else {
                set.add(strF);
                dnheVar.d = strF;
                dnheVar.c = 2;
                Object objA = fdatVar.a(strF, dnheVar);
                if (objA != obj2) {
                    String str3 = strF;
                    obj = objA;
                    str2 = str3;
                }
            }
            return obj2;
        }
        if (i3 == 1) {
            fctl.b(obj);
            return obj;
        }
        if (i3 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str2 = dnheVar.d;
        fctl.b(obj);
        this.c.remove(str2);
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, fcxy fcxyVar) throws Throwable {
        dnhf dnhfVar;
        if (fcxyVar instanceof dnhf) {
            dnhfVar = (dnhf) fcxyVar;
            int i = dnhfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnhfVar.d = i - Integer.MIN_VALUE;
            } else {
                dnhfVar = new dnhf(this, fcxyVar);
            }
        }
        dnhf dnhfVar2 = dnhfVar;
        Object objA = dnhfVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dnhfVar2.d;
        if (i2 == 0) {
            fctl.b(objA);
            dnhj dnhjVar = this.d;
            if (dnhjVar != null) {
                dnhjVar.c();
            }
            StringBuilder sb = new StringBuilder();
            eg egVar = this.b;
            sb.append(egVar.getString(R.string.enable_permissions_app_settings_prompt_subtitle));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dngy dngyVar = (dngy) it.next();
                sb.append("\n");
                sb.append(egVar.getString(dngyVar.l));
            }
            String string = sb.toString();
            String string2 = egVar.getString(R.string.open_settings);
            string2.getClass();
            fdap fdapVar = new fdap() { // from class: dnhc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    eeji eejiVar = (eeji) obj;
                    eejiVar.getClass();
                    eejiVar.u(R.string.enable_permissions_app_settings_prompt_title);
                    return fctx.a;
                }
            };
            dnhfVar2.a = list;
            dnhfVar2.d = 1;
            objA = dphc.a(egVar, string, string2, fdapVar, dnhfVar2, 12);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = dnhfVar2.a;
            fctl.b(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            dnhj dnhjVar2 = this.d;
            if (dnhjVar2 != null) {
                dnhjVar2.a();
                return objA;
            }
        } else {
            dnhj dnhjVar3 = this.d;
            if (dnhjVar3 != null) {
                dnhjVar3.b();
            }
        }
        return objA;
    }
}
