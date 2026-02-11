/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class fdqm
extends fcyz
implements fdau {
    long a;
    int b;
    Object c;
    final long d;
    final fdpl e;
    private Object f;

    public fdqm(long l, fdpl fdpl2, fcxy fcxy2) {
        this.d = l;
        this.e = fdpl2;
        super(3, fcxy2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object b(Object var1_1) {
        block4: {
            block2: {
                block3: {
                    var7_2 = fcyl.a;
                    if (this.b == 0) break block3;
                    var2_3 = this.a;
                    var6_4 = (fdou)this.c;
                    var4_5 = (fdpm)this.f;
                    fctl.b(var1_1);
                    var5_6 = var1_1;
                    ** GOTO lbl27
                }
                fctl.b(var1_1);
                var1_1 = (fdjx)this.f;
                var4_5 = (fdpm)this.c;
                var2_3 = this.d;
                if (fdhi.a(var2_3, 0L) <= 0) break block4;
                var1_1 = fdpw.b(fdpn.a(this.e, 0, 2), (fdjx)var1_1);
                while (true) {
                    var5_6 = new feaq(this.u());
                    var5_6.a(var1_1.B(), new fdqk(var4_5, null));
                    feak.b((feal)var5_6, var2_3, new fdql(var2_3, null));
                    this.f = var4_5;
                    this.c = var1_1;
                    this.a = var2_3;
                    this.b = 1;
                    var5_6 = feaq.d((feaq)var5_6, this);
                    if (var5_6 == var7_2) break block2;
                    var6_4 = var1_1;
lbl27:
                    // 2 sources

                    if (!((Boolean)var5_6).booleanValue()) break;
                    var1_1 = var6_4;
                }
                return fctx.a;
            }
            return var7_2;
        }
        throw new fdmx("Timed out immediately");
    }
}
