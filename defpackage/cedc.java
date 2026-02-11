/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  eoqg
 */
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Executor;

public final class cedc {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/net/AccountLinker");
    public final fdjx a;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    public cedc(fcsu fcsu2, fcsu fcsu3, fcsu fcsu4, fdjx fdjx2) {
        fcsu2.getClass();
        fcsu3.getClass();
        fcsu4.getClass();
        fdjx2.getClass();
        this.c = fcsu2;
        this.d = fcsu3;
        this.e = fcsu4;
        this.a = fdjx2;
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(efwo var1_1, fcxy var2_2) {
        block10: {
            block8: {
                block9: {
                    block5: {
                        block6: {
                            block7: {
                                if (!(var2_2 instanceof cecu)) ** GOTO lbl-1000
                                var4_3 = (cecu)var2_2;
                                var3_4 = var4_3.c;
                                if ((var3_4 & -2147483648) != 0) {
                                    var4_3.c = var3_4 + -2147483648;
                                    var2_2 = var4_3;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var2_2 = new cecu(this, (fcxy)var2_2);
                                }
                                var4_3 = var2_2.a;
                                var5_5 = fcyl.a;
                                var3_4 = var2_2.c;
                                if (var3_4 == 0) break block5;
                                if (var3_4 == 1) break block6;
                                if (var3_4 != 2) break block7;
                                fctl.b(var4_3);
                                break block8;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        fctl.b(var4_3);
                        var1_1 = var4_3;
                        break block9;
                    }
                    fctl.b(var4_3);
                    var1_1 = ((egbf)this.e.b()).c((efwo)var1_1);
                    var2_2.c = 1;
                    var1_1 = fdxs.c((ListenableFuture)var1_1, (fcxy)var2_2);
                    if (var1_1 == var5_5) break block10;
                }
                var1_1 = ((egbe)var1_1).b().g;
                var1_1.getClass();
                var2_2.c = 2;
                if (this.b((String)var1_1, (fcxy)var2_2) == var5_5) break block10;
            }
            return fctx.a;
        }
        return var5_5;
    }

    /*
     * Unable to fully structure code
     */
    public final Object b(String var1_1, fcxy var2_2) {
        block12: {
            block15: {
                block13: {
                    block14: {
                        if (!(var2_2 instanceof cecv)) ** GOTO lbl-1000
                        var4_4 = (cecv)var2_2;
                        var3_5 = var4_4.d;
                        if ((var3_5 & -2147483648) != 0) {
                            var4_4.d = var3_5 + -2147483648;
                            var2_2 = var4_4;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var2_2 = new cecv(this, (fcxy)var2_2);
                        }
                        var8_6 = var2_2.b;
                        var9_7 = fcyl.a;
                        var3_5 = var2_2.d;
                        if (var3_5 == 0) break block13;
                        if (var3_5 == 1) break block14;
                        if (var3_5 != 2) {
                            if (var3_5 == 3) {
                                var6_8 = var2_2.a;
                                var7_9 = var2_2.e;
                                var5_10 = var2_2;
                                var1_1 = var7_9;
                                var4_4 = var6_8;
                                fctl.b(var8_6);
                                var1_1 = var7_9;
                                var4_4 = var6_8;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        var6_8 = var2_2.a;
                        var7_9 = var2_2.e;
                        fctl.b(var8_6);
                        ** GOTO lbl59
                    }
                    var1_1 = var2_2.e;
                    fctl.b(var8_6);
                    break block15;
                }
                fctl.b(var8_6);
                var4_4 = (dghj)this.c.b();
                var2_2.e = var1_1;
                var2_2.d = 1;
                var8_6 = var4_4.j((fcxy)var2_2);
                if (var8_6 == var9_7) break block12;
            }
            var4_4 = ((Set)var8_6).iterator();
            while (var4_4.hasNext()) {
                var5_10 = (dggk)var4_4.next();
                var6_8 = cedc.b.h();
                var6_8.X(eksq.a, "BugleAlphaverse");
                ((ekrd)var6_8.h("com/google/android/apps/messaging/shared/net/AccountLinker", "link", 41, "AccountLinker.kt")).q("Linking one phone number.");
                var5_10 = ((cejj)this.d.b()).b(var5_10.a);
                var5_10.getClass();
                var2_2.e = var1_1;
                var2_2.a = var4_4;
                var2_2.d = 2;
                var8_6 = fdxs.c((ListenableFuture)var5_10, (fcxy)var2_2);
                if (var8_6 == var9_7) break block12;
                var6_8 = var4_4;
                var7_9 = var1_1;
lbl59:
                // 2 sources

                var8_6 = (cejg)var8_6;
                var5_10 = var2_2;
                var1_1 = var7_9;
                var4_4 = var6_8;
                var8_6 = var8_6.r(var7_9);
                var5_10 = var2_2;
                var1_1 = var7_9;
                var4_4 = var6_8;
                var2_2.e = var7_9;
                var5_10 = var2_2;
                var1_1 = var7_9;
                var4_4 = var6_8;
                var2_2.a = var6_8;
                var5_10 = var2_2;
                var1_1 = var7_9;
                var4_4 = var6_8;
                var2_2.d = 3;
                var5_10 = var2_2;
                var1_1 = var7_9;
                var4_4 = var6_8;
                try {
                    var8_6 = fdxs.c((ListenableFuture)var8_6, (fcxy)var2_2);
                    var1_1 = var7_9;
                    var4_4 = var6_8;
                    if (var8_6 != var9_7) continue;
                    break block12;
                }
                catch (cekv var2_3) {
                    var2_2 = cedc.b.h();
                    var2_2.X(eksq.a, "BugleAlphaverse");
                    ((ekrd)var2_2.h("com/google/android/apps/messaging/shared/net/AccountLinker", "link", 47, "AccountLinker.kt")).q("Cannot link the phone number because the registration is not ready.");
                    var2_2 = var5_10;
                }
            }
            return fctx.a;
        }
        return var9_7;
    }

    /*
     * Unable to fully structure code
     */
    public final Object c(efwo var1_1, fcxy var2_2) {
        block10: {
            block9: {
                block8: {
                    if (!(var2_2 instanceof cecy)) ** GOTO lbl-1000
                    var4_3 = (cecy)var2_2;
                    var3_4 = var4_3.c;
                    if ((var3_4 & -2147483648) != 0) {
                        var4_3.c = var3_4 + -2147483648;
                        var2_2 = var4_3;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var2_2 = new cecy(this, (fcxy)var2_2);
                    }
                    var4_3 = var2_2.a;
                    var5_5 = fcyl.a;
                    var3_4 = var2_2.c;
                    if (var3_4 == 0) break block8;
                    if (var3_4 != 1) {
                        if (var3_4 == 2) {
                            fctl.b(var4_3);
                            return var4_3;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(var4_3);
                    var1_1 = var4_3;
                    break block9;
                }
                fctl.b(var4_3);
                var1_1 = ((egbf)this.e.b()).c((efwo)var1_1);
                var2_2.c = 1;
                var1_1 = fdxs.c((ListenableFuture)var1_1, (fcxy)var2_2);
                if (var1_1 == var5_5) break block10;
            }
            var1_1 = ((egbe)var1_1).b().g;
            var1_1.getClass();
            var2_2.c = 2;
            var1_1 = this.d((String)var1_1, (fcxy)var2_2);
            if (var1_1 != var5_5) {
                return var1_1;
            }
        }
        return var5_5;
    }

    /*
     * Unable to fully structure code
     */
    public final Object d(String var1_1, fcxy var2_2) {
        block14: {
            block19: {
                block15: {
                    block16: {
                        block17: {
                            block18: {
                                if (!(var2_2 instanceof cecz)) ** GOTO lbl-1000
                                var4_4 = (cecz)var2_2;
                                var3_5 = var4_4.e;
                                if ((var3_5 & -2147483648) != 0) {
                                    var4_4.e = var3_5 + -2147483648;
                                    var2_2 = var4_4;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var2_2 = new cecz(this, (fcxy)var2_2);
                                }
                                var11_6 = var2_2.c;
                                var12_7 = fcyl.a;
                                var3_5 = var2_2.e;
                                if (var3_5 == 0) break block15;
                                if (var3_5 == 1) break block16;
                                if (var3_5 == 2) break block17;
                                if (var3_5 != 3) break block18;
                                var10_8 = var2_2.g;
                                var7_9 = var2_2.b;
                                var8_10 = var2_2.a;
                                var9_11 = var2_2.f;
                                var1_1 = var2_2;
                                var4_4 = var7_9;
                                var5_12 = var8_10;
                                var6_13 = var9_11;
                                fctl.b(var11_6);
                                ** GOTO lbl113
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        var10_8 = var2_2.g;
                        var7_9 = var2_2.b;
                        var8_10 = var2_2.a;
                        var9_11 = var2_2.f;
                        fctl.b(var11_6);
                        ** GOTO lbl70
                    }
                    var5_12 = var2_2.f;
                    fctl.b(var11_6);
                    break block19;
                }
                fctl.b(var11_6);
                var4_4 = (dghj)this.c.b();
                var2_2.f = var1_1;
                var2_2.e = 1;
                var11_6 = var4_4.j((fcxy)var2_2);
                if (var11_6 == var12_7) break block14;
                var5_12 = var1_1;
            }
            var1_1 = (Iterable)var11_6;
            var4_4 = new ArrayList<E>();
            var1_1 = var1_1.iterator();
            while (var1_1.hasNext()) {
                var10_8 = (dggk)var1_1.next();
                var6_13 = cedc.b.h();
                var6_13.X(eksq.a, "BugleAlphaverse");
                ((ekrd)var6_13.h("com/google/android/apps/messaging/shared/net/AccountLinker", "linkPhoneNumbers", 60, "AccountLinker.kt")).q("Linking one phone number.");
                var6_13 = ((cejj)this.d.b()).b(var10_8.a);
                var6_13.getClass();
                var2_2.f = var5_12;
                var2_2.a = var4_4;
                var2_2.b = var1_1;
                var2_2.g = var10_8;
                var2_2.e = 2;
                var11_6 = fdxs.c((ListenableFuture)var6_13, (fcxy)var2_2);
                if (var11_6 == var12_7) break block14;
                var9_11 = var5_12;
                var8_10 = var4_4;
                var7_9 = var1_1;
lbl70:
                // 2 sources

                var11_6 = (cejg)var11_6;
                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                var11_6 = var11_6.r((String)var9_11);
                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                var2_2.f = var9_11;
                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                var2_2.a = var8_10;
                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                var2_2.b = var7_9;
                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                var2_2.g = var10_8;
                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                var2_2.e = 3;
                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                if (fdxs.c((ListenableFuture)var11_6, (fcxy)var2_2) == var12_7) break block14;
lbl113:
                // 2 sources

                var1_1 = var2_2;
                var4_4 = var7_9;
                var5_12 = var8_10;
                var6_13 = var9_11;
                try {
                    var10_8 = var10_8.a;
                    var1_1 = var2_2;
                    var4_4 = var7_9;
                    var5_12 = var8_10;
                    var6_13 = var9_11;
                    var2_2 = var10_8;
                }
                catch (cekv var2_3) {
                    var2_2 = cedc.b.h();
                    var2_2.X(eksq.a, "BugleAlphaverse");
                    ((ekrd)var2_2.h("com/google/android/apps/messaging/shared/net/AccountLinker", "linkPhoneNumbers", 67, "AccountLinker.kt")).q("Cannot link the phone number because the registration is not ready.");
                    var2_2 = null;
                }
                var7_9 = var4_4;
                var4_4 = var5_12;
                if (var2_2 != null) {
                    var4_4.add(var2_2);
                }
                var5_12 = var6_13;
                var2_2 = var1_1;
                var1_1 = var7_9;
            }
            return var4_4;
        }
        return var12_7;
    }

    /*
     * Unable to fully structure code
     */
    public final Object e(efwo var1_1, fcxy var2_2) {
        block10: {
            block9: {
                block8: {
                    if (!(var2_2 instanceof ceda)) ** GOTO lbl-1000
                    var4_3 = (ceda)var2_2;
                    var3_4 = var4_3.c;
                    if ((var3_4 & -2147483648) != 0) {
                        var4_3.c = var3_4 + -2147483648;
                        var2_2 = var4_3;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var2_2 = new ceda(this, (fcxy)var2_2);
                    }
                    var4_3 = var2_2.a;
                    var5_5 = fcyl.a;
                    var3_4 = var2_2.c;
                    if (var3_4 == 0) break block8;
                    if (var3_4 != 1) {
                        if (var3_4 == 2) {
                            fctl.b(var4_3);
                            return var4_3;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(var4_3);
                    var1_1 = var4_3;
                    break block9;
                }
                fctl.b(var4_3);
                var1_1 = ((egbf)this.e.b()).c((efwo)var1_1);
                var2_2.c = 1;
                var1_1 = fdxs.c((ListenableFuture)var1_1, (fcxy)var2_2);
                if (var1_1 == var5_5) break block10;
            }
            var1_1 = ((egbe)var1_1).b().g;
            var1_1.getClass();
            var2_2.c = 2;
            var1_1 = this.f((String)var1_1, (fcxy)var2_2);
            if (var1_1 != var5_5) {
                return var1_1;
            }
        }
        return var5_5;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object f(String var1_1, fcxy var2_3) {
        block22: {
            block20: {
                block27: {
                    block23: {
                        block21: {
                            block26: {
                                block24: {
                                    block25: {
                                        if (!(var2_3 instanceof cedb)) ** GOTO lbl-1000
                                        var5_4 = (cedb)var2_3;
                                        var3_5 = var5_4.e;
                                        if ((var3_5 & -2147483648) != 0) {
                                            var5_4.e = var3_5 + -2147483648;
                                            var2_3 = var5_4;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var2_3 = new cedb(this, (fcxy)var2_3);
                                        }
                                        var5_4 = var2_3.c;
                                        var14_6 = fcyl.a;
                                        var4_7 = var2_3.e;
                                        var3_5 = 3;
                                        if (var4_7 == 0) break block24;
                                        if (var4_7 == 1) break block25;
                                        if (var4_7 != 2) {
                                            if (var4_7 != 3) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            var12_8 = var2_3.g;
                                            var13_9 = var2_3.b;
                                            var7_10 = var2_3.a;
                                            var6_12 = var2_3.f;
                                            var11_13 = var2_3;
                                            var4_7 = var3_5;
                                            var10_14 = var13_9;
                                            var9_15 = var7_10;
                                            var8_16 = var6_12;
                                            try {
                                                fctl.b(var5_4);
                                                var1_1 = var2_3;
                                                var2_3 = var13_9;
                                                var5_4 = var7_10;
                                                break block20;
                                            }
                                            catch (cekv var1_2) {
                                                var3_5 = var4_7;
                                                var1_1 = var11_13;
                                                var2_3 = var10_14;
                                                var5_4 = var9_15;
                                                var6_12 = var8_16;
                                                break block21;
                                            }
                                        }
                                        var7_10 = var2_3.g;
                                        var10_14 = var2_3.b;
                                        var9_15 = var2_3.a;
                                        var6_12 = var2_3.f;
                                        fctl.b(var5_4);
                                        var8_16 = var5_4;
                                        var1_1 = var2_3;
                                        var2_3 = var10_14;
                                        var5_4 = var9_15;
                                        ** GOTO lbl-1000
                                    }
                                    var6_12 = var2_3.f;
                                    fctl.b(var5_4);
                                    break block26;
                                }
                                fctl.b(var5_4);
                                var5_4 = (dghj)this.c.b();
                                var2_3.f = var1_1;
                                var2_3.e = 1;
                                var5_4 = var5_4.j((fcxy)var2_3);
                                if (var5_4 == var14_6) break block22;
                                var6_12 = var1_1;
                            }
                            var1_1 = (Iterable)var5_4;
                            var5_4 = new ArrayList<E>();
                            var7_10 = var1_1.iterator();
                            var1_1 = var2_3;
                            var2_3 = var7_10;
lbl68:
                            // 3 sources

                            while (true) {
                                if (!var2_3.hasNext()) {
                                    return var5_4;
                                }
                                var7_10 = (dggk)var2_3.next();
                                var8_16 = cedc.b.h();
                                var8_16.X(eksq.a, "BugleAlphaverse");
                                ((ekrd)var8_16.h("com/google/android/apps/messaging/shared/net/AccountLinker", "unlinkPhoneNumbers", 81, "AccountLinker.kt")).q("Unlinking one phone number.");
                                var8_16 = ((cejj)this.d.b()).b(var7_10.a);
                                var8_16.getClass();
                                var1_1.f = var6_12;
                                var1_1.a = var5_4;
                                var1_1.b = var2_3;
                                var1_1.g = var7_10;
                                var1_1.e = 2;
                                var8_16 = fdxs.c((ListenableFuture)var8_16, var1_1);
                                if (var8_16 == var14_6) break block22;
                                break;
                            }
lbl-1000:
                            // 2 sources

                            {
                                var13_9 = (cejg)var8_16;
                                var11_13 = var1_1;
                                var4_7 = var3_5;
                                var10_14 = var2_3;
                                var9_15 = var5_4;
                                var8_16 = var6_12;
                                {
                                    var11_13 = var1_1;
                                    var4_7 = var3_5;
                                    var10_14 = var2_3;
                                    var9_15 = var5_4;
                                    var8_16 = var6_12;
                                    var15_17 = new cfgt(var13_9.h, var13_9.j, (String)var6_12);
                                    var11_13 = var1_1;
                                    var4_7 = var3_5;
                                    var10_14 = var2_3;
                                    var9_15 = var5_4;
                                    var8_16 = var6_12;
                                    var12_8 = var13_9.o();
                                    var11_13 = var1_1;
                                    var4_7 = var3_5;
                                    var10_14 = var2_3;
                                    var9_15 = var5_4;
                                    var8_16 = var6_12;
                                    var16_18 = eiju.g(var12_8.c());
                                }
                                var9_15 = new cehh((cejg)var13_9, var15_17);
                                var8_16 = var13_9.l;
                                var10_14 = var16_18.i((eooz)var9_15, (Executor)var8_16);
                                var9_15 = new cehs((cejg)var13_9, var15_17);
                                var9_15 = var10_14.i((eooz)var9_15, var13_9.q);
                                var10_14 = new ceid();
                                var9_15 = var9_15.i((eooz)var10_14, (Executor)var8_16);
                                var10_14 = new ceio((cexm)var12_8);
                                var9_15 = var9_15.i((eooz)var10_14, (Executor)var8_16);
                                var8_16 = new ceiy();
                                var12_8 = var9_15.h((ejvr)var8_16, (Executor)eoqg.a);
                                var1_1.f = var6_12;
                                var1_1.a = var5_4;
                                var1_1.b = var2_3;
                                var1_1.g = var7_10;
                                var11_13 = var1_1;
                                var10_14 = var2_3;
                                var9_15 = var5_4;
                                var8_16 = var6_12;
                                break block23;
                            }
                        }
lbl132:
                        // 3 sources

                        while (true) {
                            var7_10 = cedc.b.h();
                            var7_10.X(eksq.a, "BugleAlphaverse");
                            ((ekrd)var7_10.h("com/google/android/apps/messaging/shared/net/AccountLinker", "unlinkPhoneNumbers", 88, "AccountLinker.kt")).q("Cannot unlink the phone number because the registration is not ready.");
                            var7_10 = null;
lbl137:
                            // 2 sources

                            while (true) {
                                if (var7_10 == null) ** GOTO lbl68
                                var5_4.add(var7_10);
                                ** continue;
                                break;
                            }
                            break;
                        }
                    }
                    try {}
                    catch (cekv v0) {
                        var3_5 = 3;
                        var1_1 = v0;
                        var1_1 = var11_13;
                        var2_3 = var10_14;
                        var5_4 = var9_15;
                        var6_12 = var8_16;
                        ** GOTO lbl132
                    }
                    break block27;
                    catch (cekv var7_11) {
                        var3_5 = 3;
                        ** continue;
                    }
                }
                var1_1.e = 3;
                var11_13 = var1_1;
                var10_14 = var2_3;
                var9_15 = var5_4;
                var8_16 = var6_12;
                if (fdxs.c((ListenableFuture)var12_8, var1_1) == var14_6) break block22;
                var12_8 = var7_10;
            }
            var3_5 = 3;
            var11_13 = var1_1;
            var10_14 = var2_3;
            var9_15 = var5_4;
            var8_16 = var6_12;
            var7_10 = var12_8.a;
            ** while (true)
        }
        return var14_6;
    }
}
