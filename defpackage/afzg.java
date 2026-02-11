/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class afzg
implements fdpm {
    final afzi a;
    final fdjx b;

    public afzg(afzi afzi2, fdjx fdjx2) {
        this.a = afzi2;
        this.b = fdjx2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object b(afzu var1_1, fcxy var2_2) {
        block10: {
            block8: {
                block9: {
                    block5: {
                        block6: {
                            block7: {
                                if (!(var2_2 instanceof afzf)) ** GOTO lbl-1000
                                var4_3 /* !! */  = (afzf)var2_2;
                                var3_4 = var4_3 /* !! */ .d;
                                if ((var3_4 & -2147483648) != 0) {
                                    var4_3 /* !! */ .d = var3_4 + -2147483648;
                                    var2_2 = var4_3 /* !! */ ;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var2_2 = new afzf(this, var2_2);
                                }
                                var5_5 = var2_2.b;
                                var4_3 /* !! */  = fcyl.a;
                                var3_4 = var2_2.d;
                                if (var3_4 == 0) break block5;
                                if (var3_4 == 1) break block6;
                                if (var3_4 != 2) break block7;
                                fctl.b(var5_5);
                                break block8;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        var1_1 = var2_2.a;
                        fctl.b(var5_5);
                        break block9;
                    }
                    fctl.b(var5_5);
                    var6_6 = this.a;
                    var5_5 = lva.ON_RESUME;
                    var2_2.a = var1_1;
                    var2_2.d = 1;
                    if (dphg.b(var6_6.c, (lva)var5_5, var2_2) == var4_3 /* !! */ ) break block10;
                }
                ((ekrd)afzi.a.f().h("com/google/android/apps/messaging/navigation/NavigationRouterControllerImpl$initialize$1$1", "emit", 44, "NavigationRouterControllerImpl.kt")).t("Collected navigation state: %s", var1_1);
                if (!fdjy.g(this.b)) break block8;
                var5_5 = this.a;
                var2_2.a = null;
                var2_2.d = 2;
                if (var5_5.c((afzu)var1_1, var2_2) == var4_3 /* !! */ ) break block10;
            }
            return fctx.a;
        }
        return var4_3 /* !! */ ;
    }
}
