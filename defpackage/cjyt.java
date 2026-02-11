package defpackage;

import android.text.Html;
import android.text.SpannableString;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjyt extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ String d;
    final /* synthetic */ cjzf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjyt(String str, cjzf cjzfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = str;
        this.e = cjzfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjyt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dggp dggpVar;
        Object obj2;
        dggp dggpVar2;
        Object obj3;
        cjzf cjzfVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            dggpVar = new dggp(this.d);
            cmlb cmlbVar = (cmlb) this.e.f.b();
            this.a = dggpVar;
            this.c = 1;
            obj = cmlbVar.w(dggpVar);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj3 = this.b;
                cjzfVar = (cjzf) this.a;
                fctl.b(obj);
                dfir dfirVar = (dfir) obj;
                int iA = ((crny) cjzfVar.h.b()).a();
                cmmh cmmhVar = (cmmh) obj3;
                int i2 = cmmhVar.e + 1;
                String str = cmmhVar.u;
                str.getClass();
                return Optional.of(new cjzg(iA, i2, str, new SpannableString(Html.fromHtml(dfirVar.d, 63)), new SpannableString(Html.fromHtml(dfirVar.c, 63))));
            }
            obj2 = this.b;
            dggpVar2 = (dggp) this.a;
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                ((ekrd) cjzf.a.j().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getTermsAndConditionsDataFuture$1", "invokeSuspend", 426, "CarrierTosDataServiceImpl.kt")).t("Terms and conditions is empty for simId: %s", dhiz.SIM_ID.c(this.d));
                return Optional.empty();
            }
            cjzf cjzfVar2 = this.e;
            this.a = cjzfVar2;
            this.b = obj2;
            this.c = 3;
            Object objA = fdin.a(eicg.a(cjzfVar2.e), new cjyv(null, cjzfVar2, dggpVar2), this);
            if (objA != fcylVar) {
                obj3 = obj2;
                cjzfVar = cjzfVar2;
                obj = objA;
                dfir dfirVar2 = (dfir) obj;
                int iA2 = ((crny) cjzfVar.h.b()).a();
                cmmh cmmhVar2 = (cmmh) obj3;
                int i22 = cmmhVar2.e + 1;
                String str2 = cmmhVar2.u;
                str2.getClass();
                return Optional.of(new cjzg(iA2, i22, str2, new SpannableString(Html.fromHtml(dfirVar2.d, 63)), new SpannableString(Html.fromHtml(dfirVar2.c, 63))));
            }
            return fcylVar;
        }
        dggpVar = (dggp) this.a;
        fctl.b(obj);
        cmmh cmmhVar3 = (cmmh) obj;
        if (cmmhVar3 == null) {
            ((ekrd) cjzf.a.j().h("com/google/android/apps/messaging/shared/rcsdata/carriertos/CarrierTosDataServiceImpl$getTermsAndConditionsDataFuture$1", "invokeSuspend", 420, "CarrierTosDataServiceImpl.kt")).t("Failed to get SimSubscriptionInfo for simId: %s", dhiz.SIM_ID);
            return Optional.empty();
        }
        cjzf cjzfVar3 = this.e;
        this.a = dggpVar;
        this.b = cmmhVar3;
        this.c = 2;
        Object objN = cjzfVar3.n(dggpVar, this);
        if (objN != fcylVar) {
            dggp dggpVar3 = dggpVar;
            obj2 = cmmhVar3;
            obj = objN;
            dggpVar2 = dggpVar3;
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cjyt(this.d, this.e, fcxyVar);
    }
}
