/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class dwg
extends fcyy
implements fdat {
    Object a;
    int b;
    final fdae c;
    private Object d;

    public dwg(fdae fdae2, fcxy fcxy2) {
        this.c = fdae2;
        super(fcxy2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object b(Object var1_1) {
        block4: {
            var5_2 = fcyl.a;
            if (this.b == 0) break block4;
            var3_3 = this.a;
            var2_4 = (fdex)this.d;
            fctl.b(var1_1);
            var1_1 = var3_3;
            ** GOTO lbl23
        }
        fctl.b(var1_1);
        var3_3 = (fdex)this.d;
        while (true) {
            if ((var4_5 = this.c.invoke()) != null) {
                this.d = var3_3;
                this.a = var4_5;
                this.b = 1;
                var1_1 = var4_5;
                var2_4 = var3_3;
                if (var3_3.a(var4_5, this) == var5_2) {
                    return var5_2;
                }
            } else {
                var1_1 = null;
                var2_4 = var3_3;
            }
lbl23:
            // 3 sources

            if (var1_1 == null) break;
            var3_3 = var2_4;
        }
        return fctx.a;
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new dwg(this.c, fcxy2);
        ((dwg)fcxy2).d = object;
        return fcxy2;
    }
}
