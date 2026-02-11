/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class ist
extends fcyy
implements fdat {
    int a;
    final fdap b;
    private Object c;

    public ist(fdap fdap2, fcxy fcxy2) {
        this.b = fdap2;
        super(fcxy2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object b(Object var1_1) {
        block2: {
            var4_2 = fcyl.a;
            if (this.a == 0) break block2;
            var2_3 /* !! */  = (ire)this.c;
            fctl.b(var1_1);
            ** GOTO lbl18
        }
        fctl.b(var1_1);
        var1_1 = (ire)this.c;
        while (true) {
            var2_3 /* !! */  = iru.a;
            this.c = var1_1;
            this.a = 1;
            var3_4 /* !! */  = var1_1.r((iru)var2_3 /* !! */ , this);
            var2_3 /* !! */  = var1_1;
            var1_1 = var3_4 /* !! */ ;
            if (var3_4 /* !! */  == var4_2) {
                return var4_2;
            }
lbl18:
            // 3 sources

            var3_4 /* !! */  = ((irs)var1_1).a();
            var1_1 = var2_3 /* !! */ ;
            if (var3_4 /* !! */  == null) continue;
            this.b.invoke(var3_4 /* !! */ );
            var1_1 = var2_3 /* !! */ ;
        }
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new ist(this.b, fcxy2);
        ((ist)fcxy2).c = object;
        return fcxy2;
    }
}
