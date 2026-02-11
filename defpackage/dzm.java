/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
public final class dzm {
    public static final fdau a = new dyl(null);

    /*
     * Unable to fully structure code
     */
    public static final Object a(ire var0, boolean var1_1, iru var2_2, fcxy var3_3) {
        block4: {
            block5: {
                if (!(var3_3 instanceof dym)) ** GOTO lbl-1000
                var5_4 = (dym)var3_3;
                var4_5 = var5_4.d;
                if ((var4_5 & -2147483648) != 0) {
                    var5_4.d = var4_5 + -2147483648;
                    var3_3 = var5_4;
                } else lbl-1000:
                // 2 sources

                {
                    var3_3 = new dym((fcxy)var3_3);
                }
                var5_4 = var3_3.c;
                var7_6 = fcyl.a;
                var4_5 = var3_3.d;
                if (var4_5 == 0) break block4;
                if (var4_5 != 1) break block5;
                var1_1 = var3_3.b;
                var2_2 = var3_3.e;
                var0 = var3_3.a;
                fctl.b(var5_4);
                ** GOTO lbl31
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(var5_4);
        do {
            var3_3.a = var0;
            var3_3.e = var2_2;
            var3_3.b = var1_1;
            var3_3.d = 1;
            var5_4 = var6_7 = var0.r(var2_2, (fcxy)var3_3);
            if (var6_7 == var7_6) {
                return var7_6;
            }
lbl31:
            // 3 sources

            var5_4 = (irs)var5_4;
        } while (!dzm.m((irs)var5_4, var1_1, false));
        return var5_4.a.get(0);
    }

    /*
     * Unable to fully structure code
     */
    public static final Object b(ire var0, fcxy var1_1) {
        block6: {
            block7: {
                if (!(var1_1 instanceof dyp)) ** GOTO lbl-1000
                var5_2 = (dyp)var1_1;
                var2_3 = var5_2.c;
                if ((var2_3 & -2147483648) != 0) {
                    var5_2.c = var2_3 + -2147483648;
                    var1_1 = var5_2;
                } else lbl-1000:
                // 2 sources

                {
                    var1_1 = new dyp((fcxy)var1_1);
                }
                var5_2 = var1_1.b;
                var7_4 = fcyl.a;
                var2_3 = var1_1.c;
                if (var2_3 == 0) break block6;
                if (var2_3 != 1) break block7;
                var0 = var1_1.a;
                fctl.b(var5_2);
                ** GOTO lbl27
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(var5_2);
        block0: while (true) {
            var1_1.a = var0;
            var1_1.c = 1;
            var5_2 = var6_7 = ird.a((ire)var0, (fcxy)var1_1);
            if (var6_7 == var7_4) {
                return var7_4;
            }
lbl27:
            // 3 sources

            var5_2 = ((irs)var5_2).a;
            var4_6 = var5_2.size();
            var3_5 = 0;
            for (var2_3 = 0; var2_3 < var4_6; ++var2_3) {
                ((ise)var5_2.get(var2_3)).b();
            }
            var4_6 = var5_2.size();
            for (var2_3 = var3_5; var2_3 < var4_6; ++var2_3) {
                if (((ise)var5_2.get((int)var2_3)).d) continue block0;
            }
            break;
        }
        return fctx.a;
    }

    public static final Object c(isn object, fdau fdau2, fdap fdap2, fcxy fcxy2) {
        if ((object = fdjy.a(new dyv((isn)object, fdau2, fdap2, new dwr((kio)object), null), fcxy2)) == fcyl.a) {
            return object;
        }
        return fctx.a;
    }

    public static final Object d(isn object, fdap fdap2, fdap fdap3, fdau fdau2, fdap fdap4, fcxy fcxy2) {
        if ((object = fdjy.a(new dzh((isn)object, fdau2, fdap3, fdap2, fdap4, null), fcxy2)) == fcyl.a) {
            return object;
        }
        return fctx.a;
    }

    /*
     * Unable to fully structure code
     */
    public static final Object e(ire var0, iru var1_2, fcxy var2_3) {
        block8: {
            block7: {
                if (!(var2_3 instanceof dzj)) ** GOTO lbl-1000
                var6_4 = (dzj)var2_3;
                var3_5 = var6_4.b;
                if ((var3_5 & -2147483648) != 0) {
                    var6_4.b = var3_5 + -2147483648;
                    var2_3 = var6_4;
                } else lbl-1000:
                // 2 sources

                {
                    var2_3 = new dzj((fcxy)var2_3);
                }
                var6_4 = var2_3.a;
                var7_6 = fcyl.a;
                var3_5 = var2_3.b;
                if (var3_5 != 0) {
                    if (var3_5 == 1) {
                        var0 = var2_3.c;
                        fctl.b(var6_4);
                        break block7;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(var6_4);
                var6_4 = new fdci();
                var6_4.a = dvp.a;
                try {
                    var4_7 = var0.q().f();
                    var8_8 = new dzk(var1_2, (fdci)var6_4, null);
                    var2_3.c = var6_4;
                    var2_3.b = 1;
                    var0 = var0.s(var4_7, var8_8, (fcxy)var2_3);
                    if (var0 == var7_6) break block8;
                    var0 = var6_4;
                }
                catch (irv var0_1) {
                    return dvr.a;
                }
            }
            return var0.a;
        }
        return var7_6;
    }

    /*
     * Unable to fully structure code
     */
    public static final Object f(ire var0, iru var1_1, fcxy var2_2) {
        block12: {
            block11: {
                block10: {
                    block13: {
                        if (!(var2_2 instanceof dzl)) ** GOTO lbl-1000
                        var5_3 = (dzl)var2_2;
                        var3_4 = var5_3.c;
                        if ((var3_4 & -2147483648) != 0) {
                            var5_3.c = var3_4 + -2147483648;
                            var2_2 = var5_3;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var2_2 = new dzl((fcxy)var2_2);
                        }
                        var5_3 = var2_2.b;
                        var7_5 = fcyl.a;
                        var3_4 = var2_2.c;
                        if (var3_4 == 0) break block13;
                        if (var3_4 != 1) {
                            if (var3_4 == 2) {
                                var1_1 = var2_2.d;
                                var0 = var2_2.a;
                                fctl.b(var5_3);
lbl18:
                                // 2 sources

                                while (true) {
                                    continue;
                                    break;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        var1_1 = var2_2.d;
                        var0 = var2_2.a;
                        fctl.b(var5_3);
                        ** GOTO lbl39
                    }
                    fctl.b(var5_3);
                    var5_3 = var0;
                    var0 = var2_2;
                    var2_2 = var5_3;
lbl30:
                    // 2 sources

                    while (true) {
                        var0.a = var2_2;
                        var0.d = var1_1;
                        var0.c = 1;
                        var5_3 = var2_2.r(var1_1, (fcxy)var0);
                        if (var5_3 == var7_5) break block10;
                        var6_7 = var0;
                        var0 = var2_2;
                        var2_2 = var6_7;
lbl39:
                        // 2 sources

                        var6_7 = ((irs)var5_3).a;
                        var4_6 = var6_7.size();
                        var3_4 = 0;
lbl42:
                        // 2 sources

                        while (var3_4 < var4_6) {
                            if (irt.e((ise)var6_7.get(var3_4))) break block11;
                            var4_6 = var6_7.size();
                            for (var3_4 = 0; var3_4 < var4_6; ++var3_4) {
                                var5_3 = (ise)var6_7.get(var3_4);
                                if (!var5_3.c() && !irt.g((ise)var5_3, var0.b(), var0.a())) {
                                    continue;
                                }
                                return null;
                            }
                            var5_3 = iru.c;
                            var2_2.a = var0;
                            var2_2.d = var1_1;
                            var2_2.c = 2;
                            if ((var5_3 = var0.r((iru)var5_3, (fcxy)var2_2)) == var7_5) break block10;
                            ** continue;
lbl56:
                            // 1 sources

                            ** GOTO lbl18
                        }
                        break block12;
                        break;
                    }
                    var6_7 = var2_2;
                    var2_2 = ((irs)var5_3).a;
                    var4_6 = var2_2.size();
                    for (var3_4 = 0; var3_4 < var4_6; ++var3_4) {
                        if (!((ise)var2_2.get(var3_4)).c()) continue;
                        return null;
                    }
                    var2_2 = var0;
                    var0 = var6_7;
                    ** while (true)
                }
                return var7_5;
            }
            ++var3_4;
            ** GOTO lbl42
        }
        return var6_7.get(0);
    }

    public static /* synthetic */ Object g(ire ire2, iru iru2, fcxy fcxy2, int n) {
        if ((n & 2) != 0) {
            iru2 = iru.b;
        }
        boolean bl = true;
        if (1 != (n & 1)) {
            bl = false;
        }
        return dzm.a(ire2, bl, iru2, fcxy2);
    }

    /*
     * Unable to fully structure code
     */
    public static final Object h(ire var0, iru var1_1, fcxy var2_2) {
        block4: {
            block5: {
                if (!(var2_2 instanceof dyn)) ** GOTO lbl-1000
                var4_3 = (dyn)var2_2;
                var3_4 = var4_3.c;
                if ((var3_4 & -2147483648) != 0) {
                    var4_3.c = var3_4 + -2147483648;
                    var2_2 = var4_3;
                } else lbl-1000:
                // 2 sources

                {
                    var2_2 = new dyn((fcxy)var2_2);
                }
                var4_3 = var2_2.b;
                var6_5 = fcyl.a;
                var3_4 = var2_2.c;
                if (var3_4 == 0) break block4;
                if (var3_4 != 1) break block5;
                var1_1 = var2_2.d;
                var0 = var2_2.a;
                fctl.b(var4_3);
                ** GOTO lbl29
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(var4_3);
        do {
            var2_2.a = var0;
            var2_2.d = var1_1;
            var2_2.c = 1;
            var4_3 = var5_6 = var0.r(var1_1, (fcxy)var2_2);
            if (var5_6 == var6_5) {
                return var6_5;
            }
lbl29:
            // 3 sources

            var4_3 = (irs)var4_3;
        } while (!dzm.m((irs)var4_3, false, true));
        return var4_3.a.get(0);
    }

    public static /* synthetic */ Object i(isn isn2, fdap fdap2, fdap fdap3, fdau fdau2, fdap fdap4, fcxy fcxy2, int n) {
        block2: {
            if ((n & 4) != 0) {
                fdau2 = a;
            }
            Object var7_7 = null;
            if ((n & 2) != 0) {
                fdap3 = null;
            }
            if (1 != (n & 1)) break block2;
            fdap2 = var7_7;
        }
        return dzm.d(isn2, fdap2, fdap3, fdau2, fdap4, fcxy2);
    }

    static /* synthetic */ fdlr j(fdjx fdjx2, fdlr fdlr2, fdat fdat2) {
        return fdil.d(fdjx2, null, fdjz.d, new dzi(fdlr2, fdat2, null), 1);
    }

    public static /* synthetic */ Object k(ire ire2, fcxy fcxy2) {
        return dzm.e(ire2, iru.b, fcxy2);
    }

    public static /* synthetic */ Object l(ire ire2, fcxy fcxy2) {
        return dzm.f(ire2, iru.b, fcxy2);
    }

    private static final boolean m(irs object, boolean bl, boolean bl2) {
        int n;
        int n2;
        Object object2;
        block5: {
            if (bl2) {
                object2 = ((irs)object).a;
                n2 = object2.size();
                for (n = 0; n < n2; ++n) {
                    if (ita.b(((ise)object2.get((int)n)).i, 2)) {
                        continue;
                    }
                    break block5;
                }
                if (!irx.a(((irs)object).d)) {
                    return false;
                }
            }
        }
        object = ((irs)object).a;
        n2 = object.size();
        for (n = 0; n < n2; ++n) {
            object2 = (ise)object.get(n);
            bl2 = bl ? irt.c((ise)object2) : irt.d((ise)object2);
            if (bl2) continue;
            return false;
        }
        return true;
    }
}
