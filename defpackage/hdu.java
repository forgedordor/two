/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public final class hdu
implements esa {
    private final fdat a;
    private final float b;
    private final float c;
    private final hox d;

    public hdu(fdat fdat2, float f, float f2) {
        this.a = fdat2;
        this.b = f;
        this.c = f2;
        this.d = new hpl(heq.a, hsi.a);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final int a(kio var1_1, int var2_2, int var3_3) {
        block21: {
            block26: {
                block25: {
                    block24: {
                        var1_1 = this.a;
                        var8_4 = var2_2;
                        var9_5 = var3_3;
                        var18_6 = (heg)var1_1.a(Float.valueOf(var8_4), Float.valueOf(var9_5));
                        var14_7 = var18_6.isEmpty();
                        var4_8 = this.b;
                        var6_9 = 2.0f;
                        var5_10 = 0.0f;
                        if (var14_7) {
                            var15_11 = fcvo.a;
lbl11:
                            // 2 sources

                            while (true) {
                                var6_9 = 2.0f;
                                var7_12 = 0.0f;
                                var5_10 = var4_8;
                                var5_10 = var7_12;
                                break block21;
                                break;
                            }
                        }
                        var15_11 = new ArrayList<E>();
                        var15_11.add(var18_6);
                        if (!(var18_6.c().b - var18_6.c().a / 2.0f >= 0.0f) || !fdbq.f(var18_6.c(), var18_6.b(var18_6.c))) break block24;
                        ** while (var4_8 == 0.0f)
lbl22:
                        // 1 sources

                        var15_11.add(het.c(var18_6, var8_4, var9_5, var4_8, var18_6.c(), var18_6.e));
                        break block25;
                    }
                    var11_13 = var18_6.c;
                    var12_14 = var18_6.e - var11_13;
                    if (var12_14 > 0 || !(var18_6.c().g > 0.0f)) break block26;
                    var15_11.add(het.d(var18_6, 0, 0, var8_4, var9_5));
                }
                var6_9 = 2.0f;
                var5_10 = 0.0f;
lbl34:
                // 2 sources

                while (true) {
                    var7_12 = var4_8;
                    break block21;
                    break;
                }
            }
            for (var3_3 = 0; var3_3 < var12_14; ++var3_3) {
                var17_18 = (heg)fcva.S(var15_11);
                var13_16 = var11_13 + var3_3;
                var10_15 = fcva.e(var18_6);
                if (var13_16 > 0) {
                    block22: {
                        var7_12 = var18_6.b((int)(var13_16 - 1)).a;
                        var19_19 = new fddq(var17_18.f, fcva.e(var17_18)).d();
                        while (((fddp)var19_19).a) {
                            var16_17 = var19_19.next();
                            if (var17_18.b((int)((Number)var16_17).intValue()).a != var7_12) continue;
                            break block22;
                        }
                        var16_17 = null;
                    }
                    var16_17 = (Integer)var16_17;
                    var10_15 = var16_17 != null ? var16_17.intValue() : fcva.e(var17_18);
                    --var10_15;
                }
                var15_11.add(het.d(var17_18, var11_13, var10_15, var8_4, var9_5));
            }
            ** while (var4_8 == var5_10)
lbl58:
            // 1 sources

            var3_3 = fcva.e(var15_11);
            var16_17 = het.c((heg)fcva.S(var15_11), var8_4, var9_5, var4_8, ((heg)fcva.S(var15_11)).c(), ((heg)fcva.S((List)var15_11)).e);
            var7_12 = var4_8;
            var15_11.set(var3_3, var16_17);
        }
        var3_3 = -1;
        var7_12 = this.c;
        if (var18_6.isEmpty()) {
            var16_17 = fcvo.a;
        } else {
            var17_18 = new ArrayList<heg>();
            var17_18.add(var18_6);
            if (var18_6.d().b + var18_6.d().a / var6_9 <= var8_4 && fdbq.f(var18_6.d(), var18_6.b(var18_6.d))) {
                if (var7_12 != var5_10) {
                    var17_18.add(het.c(var18_6, var8_4, var9_5, -var7_12, var18_6.d(), var18_6.f));
                }
            } else {
                var10_15 = var18_6.f;
                var13_16 = var18_6.d;
                if ((var10_15 = var13_16 - var10_15) <= 0 && var18_6.d().g > var5_10) {
                    var17_18.add(het.d(var18_6, 0, 0, var8_4, var9_5));
                } else {
                    for (var11_13 = 0; var11_13 < var10_15; ++var11_13) {
                        var19_19 = (heg)fcva.S(var17_18);
                        var12_14 = var13_16 - var11_13;
                        if (var12_14 < fcva.e(var18_6)) {
                            block23: {
                                var6_9 = var18_6.b((int)(var12_14 + 1)).a;
                                var20_20 = new fddo(var19_19.e - 1, 0, var3_3).d();
                                while (((fddp)var20_20).a) {
                                    var16_17 = var20_20.next();
                                    if (var19_19.b((int)((Number)var16_17).intValue()).a != var6_9) continue;
                                    break block23;
                                }
                                var16_17 = null;
                            }
                            var16_17 = (Integer)var16_17;
                            var12_14 = var16_17 != null ? var16_17.intValue() : 0;
                            ++var12_14;
                        } else {
                            var12_14 = 0;
                        }
                        var17_18.add(het.d((heg)var19_19, var13_16, var12_14, var8_4, var9_5));
                    }
                    if (var7_12 != var5_10) {
                        var5_10 = -var7_12;
                        var17_18.set(fcva.e(var17_18), het.c((heg)fcva.S(var17_18), var8_4, var9_5, var5_10, ((heg)fcva.S(var17_18)).d(), ((heg)fcva.S(var17_18)).f));
                    }
                }
            }
            var16_17 = var17_18;
        }
        var1_1 = new heq(var18_6, var15_11, (List)var16_17, var8_4, var9_5, var4_8, var7_12);
        this.d.b(var1_1);
        if (this.b().g) {
            return fdcu.b(this.b().a());
        }
        return var2_2;
    }

    public final heq b() {
        return (heq)this.d.a();
    }
}
