/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
public final class dqns {
    public static final int a = 0;

    /*
     * Unable to fully structure code
     */
    static {
        var4 = evze.a();
        var2_1 = 0;
        var0_3 = 0;
        for (var1_2 = 0; var1_2 < 84; ++var1_2) {
            var3_4 = var4[var1_2];
            if (var3_4 != 0) {
                var0_3 = Math.max(var0_3, var3_4 - 1);
                continue;
            }
            throw null;
        }
        var5_5 = new dqnr[var0_3 + 1];
        var4 = evze.a();
        block13: for (var0_3 = var2_1; var0_3 < 84; ++var0_3) {
            block15: {
                var2_1 = var4[var0_3];
                var1_2 = var2_1 - 1;
                if (var2_1 == 0) break block15;
                if (var1_2 == 17 || var1_2 == 27 || var1_2 == 78 || var1_2 == 82) ** GOTO lbl-1000
                switch (var1_2) {
                    default: {
                        switch (var1_2) {
                            default: {
                                switch (var1_2) {
                                    default: {
                                        switch (var1_2) {
                                            default: {
                                                continue block13;
                                            }
                                            case 56: 
                                            case 57: 
                                            case 58: 
                                            case 59: 
                                            case 60: 
                                            case 61: 
                                            case 62: 
                                            case 63: 
                                            case 64: 
                                            case 65: 
                                            case 66: 
                                            case 67: 
                                            case 68: 
                                            case 69: 
                                            case 70: 
                                            case 71: 
                                            case 72: 
                                            case 73: 
                                        }
                                    }
                                    case 31: 
                                    case 32: 
                                    case 33: 
                                    case 34: 
                                    case 35: 
                                    case 36: 
                                    case 37: 
                                    case 38: 
                                    case 39: 
                                    case 40: 
                                    case 41: 
                                    case 42: 
                                    case 43: 
                                    case 44: 
                                    case 45: 
                                    case 46: 
                                    case 47: 
                                    case 48: 
                                    case 49: 
                                }
                            }
                            case 19: 
                            case 20: 
                            case 21: 
                        }
                    }
                    case 12: 
                    case 13: 
                    case 14: 
                    case 15: lbl-1000:
                    // 2 sources

                    {
                        var5_5[var1_2] = var6_6 = new dqnr();
                        var1_2 = ekgb.d;
                        var6_6.a = ekoe.a;
                    }
                }
                continue;
            }
            throw null;
        }
    }
}
