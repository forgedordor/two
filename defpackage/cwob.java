package defpackage;

import android.content.Intent;
import android.net.Uri;
import cwny.a;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwob extends fcyz implements fdat {
    final /* synthetic */ cwny a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwob(cwny cwnyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = cwnyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cwob) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        cwny cwnyVar = this.a;
        Intent intent = cwnyVar.b.getIntent();
        intent.getClass();
        String strC = cwnyVar.c(intent);
        String str = (String) fdct.b(((cwoo) cwnyVar.m.b()).b(intent));
        Uri data = intent.getData();
        String string = data != null ? data.toString() : null;
        fcsu fcsuVar = cwnyVar.n;
        String strB = cqcv.b(string);
        eksp ekspVar = cwny.a;
        ((eksl) ekspVar.h()).I("Deep Link '%s', bot: %s, shortCode: %s...", strB, strC, cqcv.b(str));
        if (strC != null && strC.length() != 0) {
            cqce cqceVar = cmvy.a;
            if (!alwh.i(strC)) {
            }
        } else if (str == null || str.length() == 0) {
            ((eksl) ekspVar.j()).t("Bot id or short code is not enabled/valid: %s", strB);
            aspz aspzVar = (aspz) cwnyVar.i.b();
            Uri data2 = intent.getData();
            aspzVar.m(2, strC, data2 != null ? data2.getScheme() : null, intent.getStringExtra("android.intent.extra.REFERRER"));
            cwnyVar.g();
        } else {
            if (str != null && str.length() != 0) {
                strC = str;
            }
            strC.getClass();
            ((eksl) ekspVar.h()).t("Fetching Rbm Deep Link for: %s...", cqcv.b(strC));
            ((ehac) cwnyVar.j.b()).a(new ason((asoq) cwnyVar.k.b(), strC), cwnyVar.new a());
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cwob(this.a, fcxyVar);
    }
}
