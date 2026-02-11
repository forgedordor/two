/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 */
import android.content.Context;

final class zci
extends fcyz
implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final fduf h;
    final fduj i;
    final ajlt j;
    final zcj k;

    public zci(fduf fduf2, fduj fduj2, ajlt ajlt2, zcj zcj2, fcxy fcxy2) {
        this.h = fduf2;
        this.i = fduj2;
        this.j = ajlt2;
        this.k = zcj2;
        super(2, fcxy2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object b(Object var1_1) {
        block3: {
            var11_2 = fcyl.a;
            if (this.g == 0) break block3;
            var3_3 = this.f;
            var4_4 = this.e;
            var5_5 = this.d;
            var6_6 = this.c;
            var7_7 = this.b;
            var8_8 = this.a;
            fctl.b(var1_1);
            ** GOTO lbl31
        }
        fctl.b(var1_1);
        var8_8 = this.h;
        var7_7 = this.i;
        var6_6 = this.j;
        var5_5 = this.k;
        do {
            var4_4 = var8_8.c();
            var3_3 = (dkzl)var4_4;
            this.a = var8_8;
            this.b = var7_7;
            this.c = var6_6;
            this.d = var5_5;
            this.e = var4_4;
            this.f = var3_3;
            this.g = 1;
            var9_10 /* !! */  = fdtc.a((fdpl)var7_7, this);
            var1_1 = var9_10 /* !! */ ;
            if (var9_10 /* !! */  == var11_2) {
                return var11_2;
            }
lbl31:
            // 3 sources

            var10_11 = (bxfb)var1_1;
            var9_10 /* !! */  = null;
            var1_1 = var10_11 != null ? var10_11.a : null;
            if (var10_11 != null) {
                var9_10 /* !! */  = var10_11.b;
            }
            var10_11 = var3_3;
            if (var1_1 == null) continue;
            var10_11 = var3_3;
            if (var9_10 /* !! */  == null) continue;
            var10_11 = ((zcj)var5_5).a;
            var2_9 = zvy.a;
            var6_6.getClass();
            var10_11 = new dkzl(new dkzn(zvy.b(var6_6.d(), (Context)var10_11), (String)var1_1, new dkzt(var9_10 /* !! */ )), ((dkzl)var3_3).b);
        } while (!var8_8.g(var4_4, var10_11));
        return fctx.a;
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        return new zci(this.h, this.i, this.j, this.k, fcxy2);
    }
}
