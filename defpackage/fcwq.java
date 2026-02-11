/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

final class fcwq
extends fcyy
implements fdat {
    Object a;
    Object b;
    int c;
    int d;
    final int e;
    final int f;
    final Iterator g;
    final boolean h;
    final boolean i;
    private Object j;

    public fcwq(int n, int n2, Iterator iterator, boolean bl, boolean bl2, fcxy fcxy2) {
        this.e = n;
        this.f = n2;
        this.g = iterator;
        this.h = bl;
        this.i = bl2;
        super(fcxy2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object b(Object var1_1) {
        block25: {
            block20: {
                block26: {
                    block27: {
                        block19: {
                            block21: {
                                block22: {
                                    block23: {
                                        block24: {
                                            var8_2 = fcyl.a;
                                            var2_3 = this.d;
                                            if (var2_3 == 0) break block21;
                                            if (var2_3 == 1) break block22;
                                            if (var2_3 == 2) break block23;
                                            if (var2_3 == 3) break block24;
                                            if (var2_3 != 4) break block23;
                                            var6_4 = (fcwl)this.a;
                                            var5_6 = (fdex)this.j;
                                            fctl.b(var1_1);
                                            var1_1 = var6_4;
                                            ** GOTO lbl-1000
                                        }
                                        var6_4 = this.b;
                                        var7_8 = (Object[])this.a;
                                        var5_6 = (fdex)this.j;
                                        fctl.b(var1_1);
                                        var1_1 = var7_8;
                                        ** GOTO lbl112
                                    }
                                    fctl.b(var1_1);
                                    break block25;
                                }
                                var2_3 = this.c;
                                var6_5 = this.b;
                                var7_9 /* !! */  = (ArrayList<E>)this.a;
                                var5_7 = (fdex)this.j;
                                fctl.b(var1_1);
                                var1_1 = var7_9 /* !! */ ;
lbl30:
                                // 2 sources

                                while (true) {
                                    var3_10 = var2_3;
                                    break block19;
                                    break;
                                }
                            }
                            fctl.b(var1_1);
                            var1_1 = (fdex)this.j;
                            var3_10 = this.e;
                            var2_3 = this.f - var3_10;
                            var4_11 = fddu.g(var3_10, 1024);
                            var3_10 = 0;
                            if (var2_3 < 0) break block26;
                            var7_9 /* !! */  = new ArrayList<E>(var4_11);
                            var6_5 = this.g;
                            var5_7 = var1_1;
                            var1_1 = var7_9 /* !! */ ;
lbl45:
                            // 4 sources

                            while (var6_5.hasNext()) {
                                var7_9 /* !! */  = var6_5.next();
                                if (var3_10 > 0) {
                                    --var3_10;
                                    continue;
                                }
                                var1_1.add(var7_9 /* !! */ );
                                if (var1_1.size() != this.e) continue;
                                this.j = var5_7;
                                this.a = var1_1;
                                this.b = var6_5;
                                this.c = var2_3;
                                this.d = 1;
                                if (var5_7.a(var1_1, this) == var8_2) break block20;
                                ** continue;
lbl60:
                                // 1 sources

                                ** GOTO lbl30
                            }
                            break block27;
                        }
                        if (this.h) {
                            var1_1.clear();
                        } else {
                            var1_1 = new ArrayList<E>(this.e);
                        }
                        var2_3 = var3_10;
                        ** GOTO lbl45
                    }
                    if (var1_1.isEmpty() || !this.i && var1_1.size() != this.e) break block25;
                    this.j = null;
                    this.a = null;
                    this.b = null;
                    this.d = 2;
                    if (var5_7.a(var1_1, this) != var8_2) break block25;
                    break block20;
                }
                var7_8 = new fcwl(new Object[var4_11], 0);
                var6_4 = this.g;
                var5_6 = var1_1;
                var1_1 = var7_8;
                while (var6_4.hasNext()) {
                    block28: {
                        var9_12 = var6_4.next();
                        if (!var1_1.c()) {
                            var7_8 = var1_1.a;
                            var3_10 = var1_1.c;
                            var4_11 = var1_1.d;
                            var2_3 = var1_1.b;
                            var7_8[(var3_10 + var4_11) % var2_3] = var9_12;
                            var1_1.d = var4_11 + 1;
                            if (!var1_1.c()) continue;
                            var4_11 = var1_1.d;
                            var3_10 = this.e;
                            if (var4_11 < var3_10) {
                                var4_11 = var1_1.c;
                                var2_3 = fddu.g(var2_3 + (var2_3 >> 1) + 1, var3_10);
                                if (var4_11 == 0) {
                                    var7_8 = Arrays.copyOf(var7_8, var2_3);
                                    var7_8.getClass();
                                } else {
                                    var7_8 = var1_1.toArray((Object[])new Object[var2_3]);
                                }
                                var1_1 = new fcwl<T>((Object[])var7_8, var1_1.d);
                                continue;
                            }
                            var7_8 = this.h != false ? var1_1 : new ArrayList<Object>(var1_1);
                            this.j = var5_6;
                            this.a = var1_1;
                            this.b = var6_4;
                            this.d = 3;
                            if (var5_6.a(var7_8, this) == var8_2) break block20;
                        }
                        break block28;
lbl112:
                        // 2 sources

                        var1_1.b(this.f);
                        continue;
                    }
                    throw new IllegalStateException("ring buffer is full");
                }
                if (this.i) {
                    while (var1_1.d > this.f) {
                        var6_4 = this.h != false ? var1_1 : new ArrayList<Object>(var1_1);
                        this.j = var5_6;
                        this.a = var1_1;
                        this.b = null;
                        this.d = 4;
                        if (var5_6.a(var6_4, this) == var8_2) break block20;
                    }
                }
                break block25;
lbl-1000:
                // 2 sources

                {
                    var1_1.b(this.f);
                    continue;
                }
                if (var1_1.isEmpty()) break block25;
                this.j = null;
                this.a = null;
                this.b = null;
                this.d = 5;
                if (var5_6.a(var1_1, this) != var8_2) break block25;
            }
            return var8_2;
        }
        return fctx.a;
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new fcwq(this.e, this.f, this.g, this.h, this.i, fcxy2);
        ((fcwq)fcxy2).j = object;
        return fcxy2;
    }
}
