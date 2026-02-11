/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class avah
extends fcyz
implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    long f;
    int g;
    final fdpl h;
    final int i;
    final long j;
    final fdpm k;
    final fdat l;
    private Object m;

    public avah(fdpl fdpl2, int n, long l, fdpm fdpm2, fdat fdat2, fcxy fcxy2) {
        this.h = fdpl2;
        this.i = n;
        this.j = l;
        this.k = fdpm2;
        this.l = fdat2;
        super(2, fcxy2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object b(Object var1_1) {
        block2: {
            block3: {
                var11_2 = fcyl.a;
                if (this.g == 0) break block3;
                var3_3 = this.f;
                var2_4 = this.e;
                var8_5 = this.d;
                var6_6 = this.c;
                var7_7 = this.b;
                var5_8 = this.a;
                var9_9 = (fdcg)this.m;
                fctl.b(var1_1);
                var10_10 = var1_1;
                ** GOTO lbl39
            }
            fctl.b(var1_1);
            var6_6 = (fdjx)this.m;
            var1_1 = new fdcg();
            var5_8 = new fdce();
            var7_7 = fdpw.b(fdpn.a(this.h, 0, 2), (fdjx)var6_6);
            var2_4 = this.i;
            var3_3 = this.j;
            var6_6 = this.k;
            var8_5 = this.l;
            while (true) {
                var10_10 = new feaq(this.u());
                var10_10.a(var7_7.B(), new avaf((fdcg)var1_1, (fdpm)var6_6, null));
                var9_9 = (fdce)var5_8;
                if (!var9_9.a && var1_1.a <= var2_4) {
                    feak.b((feal)var10_10, var3_3, new avag((fdat)var8_5, (fdpm)var6_6, (fdce)var9_9, null));
                }
                this.m = var1_1;
                this.a = var5_8;
                this.b = var7_7;
                this.c = var6_6;
                this.d = var8_5;
                this.e = var2_4;
                this.f = var3_3;
                this.g = 1;
                if ((var10_10 = feaq.d((feaq)var10_10, this)) == var11_2) break block2;
                var9_9 = var1_1;
lbl39:
                // 2 sources

                if (!((Boolean)var10_10).booleanValue()) break;
                var1_1 = var9_9;
            }
            return fctx.a;
        }
        return var11_2;
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new avah(this.h, this.i, this.j, this.k, this.l, fcxy2);
        ((avah)fcxy2).m = object;
        return fcxy2;
    }
}
