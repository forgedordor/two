package defpackage;

import android.text.Html;
import android.text.SpannableString;
import j$.util.Optional;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjyr extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ cjzf f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjyr(cjzf cjzfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = cjzfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjyr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0174  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00b3 -> B:14:0x0077). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0104 -> B:32:0x0125). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x010a -> B:32:0x0125). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0120 -> B:31:0x0122). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objT;
        Set set;
        Iterator it;
        Object objA;
        Set set2;
        Iterator it2;
        String str;
        dggn dggnVar;
        dfir dfirVar;
        String str2;
        cjzf cjzfVar;
        Object objA2;
        Set set3;
        Iterator it3;
        dggn dggnVar2;
        String str3;
        Set set4;
        Iterator it4;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        fcxy fcxyVar = null;
        if (i == 0) {
            fctl.b(obj);
            cmlb cmlbVar = (cmlb) this.f.f.b();
            this.e = 1;
            objT = cmlbVar.t();
            if (objT == fcylVar) {
                return fcylVar;
            }
        } else if (i == 1) {
            fctl.b(obj);
            objT = obj;
        } else if (i == 2) {
            str3 = (String) this.d;
            dggnVar2 = (dggn) this.c;
            Object obj2 = this.b;
            Object obj3 = this.a;
            fctl.b(obj);
            objA2 = obj;
            it3 = obj2;
            set3 = obj3;
            if (((Boolean) objA2).booleanValue()) {
            }
        } else if (i != 3) {
            dfir dfirVar2 = (dfir) this.d;
            str = (String) this.c;
            Object obj4 = this.b;
            Object obj5 = this.a;
            fctl.b(obj);
            dfirVar = dfirVar2;
            Object objL = obj;
            Iterator it5 = obj4;
            Set set5 = obj5;
            str2 = (String) objL;
            it4 = it5;
            set4 = set5;
            if (!fdgn.H(str2)) {
                String str4 = dfirVar.c;
                str4.getClass();
                if (!fdgn.H(str4)) {
                    String str5 = dfirVar.c;
                    str5.getClass();
                    return Optional.of(new cjzh(str, new SpannableString(str2), new SpannableString(Html.fromHtml(str5, 63)), dfirVar.g));
                }
            }
            ((ekrd) cjzf.a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getFirstUnseenWelcomeMessage$1", "invokeSuspend", 186, "CarrierTosDataServiceImpl.kt")).t("Welcome message is empty for simId: %s", dhiz.SIM_ID.c(str));
            fcxyVar = null;
            it = it4;
            set = set4;
            if (it.hasNext()) {
                dggn dggnVar3 = (dggn) it.next();
                String str6 = dggo.a(dggnVar3).a;
                cjzf cjzfVar2 = this.f;
                this.a = set;
                this.b = it;
                this.c = dggnVar3;
                this.d = str6;
                this.e = 2;
                objA2 = fdin.a(eicg.a(cjzfVar2.e), new cjyy(fcxyVar, cjzfVar2, dggnVar3), this);
                if (objA2 == fcylVar) {
                    return fcylVar;
                }
                dggnVar2 = dggnVar3;
                str3 = str6;
                it3 = it;
                set3 = set;
                if (((Boolean) objA2).booleanValue()) {
                    cjzf cjzfVar3 = this.f;
                    this.a = set3;
                    this.b = it3;
                    this.c = dggnVar2;
                    this.d = str3;
                    this.e = 3;
                    objA = fdin.a(eicg.a(cjzfVar3.e), new cjyw(fcxyVar, cjzfVar3, dggnVar2), this);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    dggn dggnVar4 = dggnVar2;
                    str = str3;
                    dggnVar = dggnVar4;
                    it2 = it3;
                    set2 = set3;
                    dfirVar = (dfir) objA;
                    str2 = dfirVar.d;
                    str2.getClass();
                    cjzfVar = this.f;
                    it4 = it2;
                    set4 = set2;
                    if (((apwv) cjzfVar.g.b()).a()) {
                        int size = set2.size();
                        it4 = it2;
                        set4 = set2;
                        if (size > 1) {
                            String str7 = dfirVar.d;
                            str7.getClass();
                            this.a = set2;
                            this.b = it2;
                            this.c = str;
                            this.d = dfirVar;
                            this.e = 4;
                            objL = cjzfVar.l(dggnVar, str7, this);
                            it5 = it2;
                            set5 = set2;
                            if (objL == fcylVar) {
                                return fcylVar;
                            }
                            str2 = (String) objL;
                            it4 = it5;
                            set4 = set5;
                        }
                    }
                    if (!fdgn.H(str2)) {
                    }
                    ((ekrd) cjzf.a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getFirstUnseenWelcomeMessage$1", "invokeSuspend", 186, "CarrierTosDataServiceImpl.kt")).t("Welcome message is empty for simId: %s", dhiz.SIM_ID.c(str));
                    fcxyVar = null;
                    it = it4;
                    set = set4;
                    if (it.hasNext()) {
                    }
                } else {
                    ((ekrd) cjzf.a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getFirstUnseenWelcomeMessage$1", "invokeSuspend", 173, "CarrierTosDataServiceImpl.kt")).t("Welcome message already shown for simId: %s", dhiz.SIM_ID.c(str3));
                    it = it3;
                    set = set3;
                    if (it.hasNext()) {
                        return Optional.empty();
                    }
                }
            }
        } else {
            String str8 = (String) this.d;
            dggn dggnVar5 = (dggn) this.c;
            Object obj6 = this.b;
            Object obj7 = this.a;
            fctl.b(obj);
            str = str8;
            dggnVar = dggnVar5;
            objA = obj;
            it2 = obj6;
            set2 = obj7;
            dfirVar = (dfir) objA;
            str2 = dfirVar.d;
            str2.getClass();
            cjzfVar = this.f;
            it4 = it2;
            set4 = set2;
            if (((apwv) cjzfVar.g.b()).a()) {
            }
            if (!fdgn.H(str2)) {
            }
            ((ekrd) cjzf.a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getFirstUnseenWelcomeMessage$1", "invokeSuspend", 186, "CarrierTosDataServiceImpl.kt")).t("Welcome message is empty for simId: %s", dhiz.SIM_ID.c(str));
            fcxyVar = null;
            it = it4;
            set = set4;
            if (it.hasNext()) {
            }
        }
        Set set6 = (Set) objT;
        set = set6;
        it = set6.iterator();
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cjyr(this.f, fcxyVar);
    }
}
