/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
final class dyo
extends fcyy
implements fdat {
    long a;
    int b;
    final ise c;
    private Object d;

    public dyo(ise ise2, fcxy fcxy2) {
        this.c = ise2;
        super(fcxy2);
    }

    /*
     * Handled impossible loop by duplicating code
     * Enabled aggressive block sorting
     */
    @Override
    public final Object b(Object object) {
        ire ire2;
        long l;
        fcyl fcyl2 = fcyl.a;
        if (this.b != 0) {
            l = this.a;
            ire2 = (ire)this.d;
            fctl.b(object);
            object = (ise)object;
            if (((ise)object).b >= l) {
                return object;
            }
        } else {
            fctl.b(object);
            ire2 = (ire)this.d;
            object = this.c;
            ire2.q().h();
            l = ((ise)object).b + 40L;
        }
        do {
            this.d = ire2;
            this.a = l;
            this.b = 1;
            object = dzm.g(ire2, null, this, 3);
            if (object == fcyl2) {
                return fcyl2;
            }
            object = (ise)object;
        } while (((ise)object).b < l);
        return object;
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new dyo(this.c, fcxy2);
        ((dyo)fcxy2).d = object;
        return fcxy2;
    }
}
