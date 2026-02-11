/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class aval
extends fcyz
implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    long e;
    int f;
    final fdpl g;
    final long h;
    final fdpm i;
    final fdau j;
    private Object k;

    public aval(fdpl fdpl2, long l, fdpm fdpm2, fdau fdau2, fcxy fcxy2) {
        this.g = fdpl2;
        this.h = l;
        this.i = fdpm2;
        this.j = fdau2;
        super(2, fcxy2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object b(Object var1_1) {
        block2: {
            block3: {
                var10_2 = fcyl.a;
                if (this.f == 0) break block3;
                var2_3 = this.e;
                var4_4 = this.d;
                var7_5 = this.c;
                var9_6 = this.b;
                var5_7 = this.a;
                var6_8 = (fdcg)this.k;
                fctl.b(var1_1);
                var8_9 = var1_1;
                ** GOTO lbl38
            }
            fctl.b(var1_1);
            var1_1 = (fdjx)this.k;
            var6_8 = new fdcg();
            var5_7 = new fdce();
            var1_1 = fdpw.b(fdpn.a(this.g, 0, 2), (fdjx)var1_1);
            var2_3 = this.h;
            var7_5 = this.i;
            var4_4 = this.j;
            while (true) {
                var9_6 = new feaq(this.u());
                var11_10 = var1_1.B();
                var8_9 = (fdce)var5_7;
                var9_6.a(var11_10, new avaj(var6_8, (fdpm)var7_5, (fdau)var4_4, (fdce)var8_9, null));
                if (!var8_9.a && var6_8.a <= 0) {
                    feak.b((feal)var9_6, var2_3, new avak((fdau)var4_4, (fdpm)var7_5, (fdce)var8_9, null));
                }
                this.k = var6_8;
                this.a = var5_7;
                this.b = var1_1;
                this.c = var7_5;
                this.d = var4_4;
                this.e = var2_3;
                this.f = 1;
                var8_9 = feaq.d((feaq)var9_6, this);
                if (var8_9 == var10_2) break block2;
                var9_6 = var1_1;
lbl38:
                // 2 sources

                if (!((Boolean)var8_9).booleanValue()) break;
                var1_1 = var9_6;
            }
            return fctx.a;
        }
        return var10_2;
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new aval(this.g, this.h, this.i, this.j, fcxy2);
        ((aval)fcxy2).k = object;
        return fcxy2;
    }
}
