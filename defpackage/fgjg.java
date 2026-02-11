/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import j$.util.Objects;

public final class fgjg
extends fgmg {
    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final fgmk a(fgml var1_1, fgil var2_2) {
        block30: {
            block32: {
                block31: {
                    block29: {
                        block28: {
                            block27: {
                                block26: {
                                    block25: {
                                        var11_3 = (fgin)var1_1;
                                        var7_4 = var11_3.g;
                                        if (var7_4 >= 4) return null;
                                        var6_5 = var11_3.f;
                                        var8_6 = var11_3.e;
                                        var10_7 = var2_2.a().e();
                                        var12_8 = var11_3.c.a;
                                        var3_9 = var12_8.charAt(var6_5);
                                        if (var3_9 != '*' && var3_9 != '+' && var3_9 != '-') {
                                            block24: {
                                                var9_10 = var12_8.length();
                                                var4_11 = var6_5;
                                                var5_12 = 0;
                                                while (var4_11 < var9_10) {
                                                    var3_9 = var12_8.charAt(var4_11);
                                                    if (var3_9 == ')' || var3_9 == '.') break block24;
                                                    switch (var3_9) {
                                                        default: {
                                                            return null;
                                                        }
                                                        case '0': 
                                                        case '1': 
                                                        case '2': 
                                                        case '3': 
                                                        case '4': 
                                                        case '5': 
                                                        case '6': 
                                                        case '7': 
                                                        case '8': 
                                                        case '9': {
                                                            if (++var5_12 > 9) return null;
                                                            ++var4_11;
                                                            break;
                                                        }
                                                    }
                                                }
                                                return null;
                                            }
                                            if (var5_12 <= 0) return null;
                                            var5_12 = var4_11 + 1;
                                            if (fgjj.i((CharSequence)var12_8, var5_12) == false) return null;
                                            var13_13 = var12_8.subSequence(var6_5, var4_11).toString();
                                            var1_1 = new fgli();
                                            var1_1.b = Integer.parseInt(var13_13);
                                            var1_1.a = String.valueOf(var3_9);
                                            var1_1 = new fgji((fglc)var1_1, var5_12);
                                        } else {
                                            var4_11 = var6_5 + 1;
                                            if (fgjj.i((CharSequence)var12_8, var4_11) == false) return null;
                                            var1_1 = new fgkm();
                                            var1_1.a = String.valueOf(var3_9);
                                            var1_1 = new fgji((fglc)var1_1, var4_11);
                                        }
                                        if (var1_1 == null) {
                                            return null;
                                        }
                                        var6_5 = var8_6 + var7_4 + (var5_12 - var6_5);
                                        var7_4 = var12_8.length();
                                        var4_11 = var6_5;
                                        for (var5_12 = var1_1.b; var5_12 < var7_4; ++var5_12) {
                                            var8_6 = var12_8.charAt(var5_12);
                                            if (var8_6 == 9) {
                                                var4_11 += fgki.a(var4_11);
                                                continue;
                                            }
                                            if (var8_6 == 32) {
                                                ++var4_11;
                                                continue;
                                            }
                                            var5_12 = 1;
                                            break block25;
                                        }
                                        var5_12 = 0;
                                    }
                                    var1_1 = var1_1.a;
                                    if (var10_7) break block26;
                                    if (var1_1 instanceof fgli && ((fgli)var1_1).b != 1 || var5_12 == 0) {
                                        return null;
                                    }
                                    break block27;
                                }
                                if (var5_12 == 0) break block28;
                            }
                            var5_12 = var4_11;
                            if (var4_11 - var6_5 <= 4) break block29;
                        }
                        var5_12 = var6_5 + 1;
                    }
                    var1_1 = new fgjh((fglc)var1_1, var5_12);
                    if (var1_1 == null) return null;
                    var12_8 = var2_2.a;
                    var4_11 = var11_3.e;
                    var5_12 = var1_1.b;
                    var2_2 = new fgjk(var5_12 - var4_11);
                    if (!(var12_8 instanceof fgjj)) break block30;
                    var12_8 = (fglc)var12_8.b();
                    var11_3 = var1_1.a;
                    if (!(var12_8 instanceof fgkm) || !(var11_3 instanceof fgkm)) break block31;
                    var10_7 = Objects.equals(((fgkm)var12_8).a, ((fgkm)var11_3).a);
                    break block32;
                }
                if (!(var12_8 instanceof fgli) || !(var11_3 instanceof fgli)) break block30;
                var10_7 = Objects.equals(((fgli)var12_8).a, ((fgli)var11_3).a);
            }
            if (var10_7) {
                var1_1 = new fgig(new fgmi[]{var2_2});
lbl89:
                // 2 sources

                while (true) {
                    var1_1.c = var5_12;
                    return var1_1;
                }
            }
        }
        var1_1 = new fgig(new fgmi[]{new fgjj(var1_1.a), var2_2});
        ** while (true)
    }
}
