/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class hhm
extends fcyy
implements fdat {
    Object a;
    int b;
    final fdjx c;
    final hcj d;
    private Object e;

    public hhm(fdjx fdjx2, hcj hcj2, fcxy fcxy2) {
        this.c = fdjx2;
        this.d = hcj2;
        super(fcxy2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object b(Object var1_1) {
        block3: {
            var7_2 = fcyl.a;
            if (this.b == 0) break block3;
            var3_3 /* !! */  = this.a;
            var4_4 = (ire)this.e;
            fctl.b(var1_1);
            ** GOTO lbl21
        }
        fctl.b(var1_1);
        var1_1 = (ire)this.e;
        var5_5 /* !! */  = iru.b;
        while (true) {
            this.e = var1_1;
            this.a = var5_5 /* !! */ ;
            this.b = 1;
            var6_7 = var1_1.r(var5_5 /* !! */ , this);
            var3_3 /* !! */  = var5_5 /* !! */ ;
            var4_4 = var1_1;
            var1_1 = var6_7;
            if (var6_7 == var7_2) {
                return var7_2;
            }
lbl21:
            // 3 sources

            var6_7 = (irs)var1_1;
            var5_5 /* !! */  = var3_3 /* !! */ ;
            var1_1 = var4_4;
            if (!ita.b(((ise)var6_7.a.get((int)0)).i, 2)) continue;
            var2_6 = var6_7.e;
            if (irw.a(var2_6, 4)) {
                fdil.d(this.c, null, null, new hhl(this.d, null), 3);
                var5_5 /* !! */  = var3_3 /* !! */ ;
                var1_1 = var4_4;
                continue;
            }
            var5_5 /* !! */  = var3_3 /* !! */ ;
            var1_1 = var4_4;
            if (!irw.a(var2_6, 5)) continue;
            this.d.b();
            var5_5 /* !! */  = var3_3 /* !! */ ;
            var1_1 = var4_4;
        }
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new hhm(this.c, this.d, fcxy2);
        ((hhm)fcxy2).e = object;
        return fcxy2;
    }
}
