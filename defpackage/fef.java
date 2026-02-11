/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
public final class fef {
    /*
     * Unable to fully structure code
     */
    public static final Object a(ire var0, fcxy var1_1) {
        block5: {
            block6: {
                if (!(var1_1 instanceof fed)) ** GOTO lbl-1000
                var4_2 = (fed)var1_1;
                var2_3 = var4_2.c;
                if ((var2_3 & -2147483648) != 0) {
                    var4_2.c = var2_3 + -2147483648;
                    var1_1 = var4_2;
                } else lbl-1000:
                // 2 sources

                {
                    var1_1 = new fed((fcxy)var1_1);
                }
                var4_2 = var1_1.b;
                var7_4 = fcyl.a;
                var2_3 = var1_1.c;
                if (var2_3 == 0) break block5;
                if (var2_3 != 1) break block6;
                var0 = var1_1.a;
                fctl.b(var4_2);
                ** GOTO lbl32
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(var4_2);
        var4_2 = var0;
        var5_5 = var1_1;
        block0: while (true) {
            var5_5.a = var4_2;
            var5_5.c = 1;
            var6_7 = ird.a((ire)var4_2, (fcxy)var5_5);
            var1_1 = var5_5;
            var0 = var4_2;
            var4_2 = var6_7;
            if (var6_7 == var7_4) {
                return var7_4;
            }
lbl32:
            // 3 sources

            var6_7 = (irs)var4_2;
            var5_5 = var1_1;
            var4_2 = var0;
            if ((var6_7.d & 66) == 0) continue;
            var4_2 = var6_7.a;
            var3_6 = var4_2.size();
            for (var2_3 = 0; var2_3 < var3_6; ++var2_3) {
                if (irt.c((ise)var4_2.get(var2_3))) continue;
                var5_5 = var1_1;
                var4_2 = var0;
                continue block0;
            }
            break;
        }
        return var4_2.get(0);
    }
}
