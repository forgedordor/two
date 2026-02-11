package defpackage;

import j$.util.Optional;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjyq extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ cjzf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjyq(cjzf cjzfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = cjzfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjyq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
    
        if (r11 != r0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0073 -> B:31:0x00e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00a5 -> B:24:0x00a9). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        Iterator it2;
        dggn dggnVar;
        cmmh cmmhVar;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            cmlb cmlbVar = (cmlb) this.e.f.b();
            this.d = 1;
            obj = cmlbVar.t();
        } else if (i == 1) {
            fctl.b(obj);
        } else if (i != 2) {
            Object obj2 = this.c;
            Object obj3 = this.b;
            Object obj4 = this.a;
            fctl.b(obj);
            dggn dggnVar2 = obj3;
            Iterator it3 = obj4;
            Iterator it4 = it3;
            if (((Boolean) obj).booleanValue()) {
                it4 = it3;
                if (this.e.k(dggnVar2) == 2) {
                    ((ekrd) cjzf.a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getFirstUnseenTermsAndConditionsSimId$1", "invokeSuspend", 391, "CarrierTosDataServiceImpl.kt")).t("Requesting terms and conditions for simId: %s", dhiz.SIM_ID.c(dggo.a(dggnVar2).a));
                    return Optional.of(((cmmh) obj2).c);
                }
            }
            it = it4;
            if (!it.hasNext()) {
                dggn dggnVar3 = (dggn) it.next();
                cmlb cmlbVar2 = (cmlb) this.e.f.b();
                this.a = it;
                this.b = dggnVar3;
                this.c = null;
                this.d = 2;
                Object objW = cmlbVar2.w(dggnVar3);
                if (objW != fcylVar) {
                    it2 = it;
                    obj = objW;
                    dggnVar = dggnVar3;
                    cmmhVar = (cmmh) obj;
                    if (cmmhVar != null) {
                        ((ekrd) cjzf.a.j().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getFirstUnseenTermsAndConditionsSimId$1", "invokeSuspend", 377, "CarrierTosDataServiceImpl.kt")).t("Failed to get SimSubscriptionInfo for simId: %s", dhiz.SIM_ID.c(dggo.a(dggnVar).a));
                        it4 = it2;
                        it = it4;
                        if (!it.hasNext()) {
                            ((ekrd) cjzf.a.e().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getFirstUnseenTermsAndConditionsSimId$1", "invokeSuspend", 398, "CarrierTosDataServiceImpl.kt")).q("No sims eligible to show terms and conditions");
                            return Optional.empty();
                        }
                    } else {
                        cjzf cjzfVar = this.e;
                        this.a = it2;
                        this.b = dggnVar;
                        this.c = cmmhVar;
                        this.d = 3;
                        Object objN = cjzfVar.n(dggnVar, this);
                        if (objN != fcylVar) {
                            dggn dggnVar4 = dggnVar;
                            obj2 = cmmhVar;
                            obj = objN;
                            dggnVar2 = dggnVar4;
                            it3 = it2;
                            Iterator it42 = it3;
                            if (((Boolean) obj).booleanValue()) {
                            }
                            it = it42;
                            if (!it.hasNext()) {
                            }
                        }
                    }
                }
                return fcylVar;
            }
        } else {
            Object obj5 = this.b;
            Object obj6 = this.a;
            fctl.b(obj);
            dggnVar = obj5;
            it2 = obj6;
            cmmhVar = (cmmh) obj;
            if (cmmhVar != null) {
            }
        }
        it = ((Set) obj).iterator();
        if (!it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cjyq(this.e, fcxyVar);
    }
}
