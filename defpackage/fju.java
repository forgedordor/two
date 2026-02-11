/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class fju
extends fcyy
implements fdat {
    int a;
    final fdap b;
    private Object c;

    public fju(fdap fdap2, fcxy fcxy2) {
        this.b = fdap2;
        super(fcxy2);
    }

    /*
     * Handled impossible loop by duplicating code
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public final Object b(Object object) {
        boolean bl;
        void var1_2;
        ire ire2;
        fcyl fcyl2 = fcyl.a;
        if (this.a != 0) {
            ire2 = (ire)this.c;
            fctl.b(object);
            bl = fjw.g((irs)var1_2);
            this.b.invoke(bl ^ true);
        } else {
            fctl.b(object);
            ire2 = (ire)this.c;
        }
        while (true) {
            Object object2;
            iru iru2 = iru.a;
            this.c = ire2;
            this.a = 1;
            Object object3 = object2 = ire2.r(iru2, this);
            if (object2 == fcyl2) {
                return fcyl2;
            }
            bl = fjw.g((irs)var1_2);
            this.b.invoke(bl ^ true);
        }
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new fju(this.b, fcxy2);
        ((fju)fcxy2).c = object;
        return fcxy2;
    }
}
