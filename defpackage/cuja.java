/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.widget.Toast
 */
import android.content.Context;
import android.widget.Toast;

final class cuja
implements fdpm {
    final cujc a;
    final fdjx b;

    public cuja(cujc cujc2, fdjx fdjx2) {
        this.a = cujc2;
        this.b = fdjx2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object b(cuje var1_1, fcxy var2_2) {
        block9: {
            block8: {
                block6: {
                    block7: {
                        if (!(var2_2 instanceof cuiz)) ** GOTO lbl-1000
                        var4_3 /* !! */  = (cuiz)var2_2;
                        var3_4 = var4_3 /* !! */ .c;
                        if ((var3_4 & -2147483648) != 0) {
                            var4_3 /* !! */ .c = var3_4 + -2147483648;
                            var2_2 = var4_3 /* !! */ ;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var2_2 = new cuiz(this, (fcxy)var2_2);
                        }
                        var5_5 /* !! */  = var2_2.a;
                        var4_3 /* !! */  = fcyl.a;
                        var3_4 = var2_2.c;
                        if (var3_4 == 0) break block6;
                        if (var3_4 != 1) break block7;
                        var1_1 = var2_2.d;
                        fctl.b(var5_5 /* !! */ );
                        break block8;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(var5_5 /* !! */ );
                var6_6 = this.a;
                var5_5 /* !! */  = lva.ON_RESUME;
                var2_2.d = var1_1;
                var2_2.c = 1;
                if (dphg.b(var6_6.c, (lva)var5_5 /* !! */ , (fcxy)var2_2) == var4_3 /* !! */ ) break block9;
            }
            ((ekrd)cujc.a.f().h("com/google/android/apps/messaging/toast/ToastsControllerImpl$initialize$1$1", "emit", 41, "ToastsControllerImpl.kt")).t("Collected toast: %s", var1_1);
            if (fdjy.g(this.b)) {
                var2_2 = this.a;
                var1_1 = var1_1.a;
                Toast.makeText((Context)var2_2.b, (CharSequence)var1_1, (int)0).show();
            }
            return fctx.a;
        }
        return var4_3 /* !! */ ;
    }
}
