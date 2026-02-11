/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.view.View
 */
import android.view.View;

final class wdm
extends fcyy
implements fdat {
    int a;
    final dpir b;
    final View c;
    private Object d;

    public wdm(dpir dpir2, View view, fcxy fcxy2) {
        this.b = dpir2;
        this.c = view;
        super(fcxy2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final Object b(Object var1_1) {
        block3: {
            var4_2 = fcyl.a;
            if (this.a == 0) break block3;
            var2_3 /* !! */  = (ire)this.d;
            fctl.b(var1_1);
            ** GOTO lbl18
        }
        fctl.b(var1_1);
        var1_1 = (ire)this.d;
        block0: while (true) {
            var2_3 /* !! */  = iru.a;
            this.d = var1_1;
            this.a = 1;
            var3_4 = var1_1.r((iru)var2_3 /* !! */ , this);
            var2_3 /* !! */  = var1_1;
            var1_1 = var3_4;
            if (var3_4 == var4_2) {
                return var4_2;
            }
lbl18:
            // 3 sources

            var3_4 = ((irs)var1_1).a;
            var1_1 = var2_3 /* !! */ ;
            if (var3_4.isEmpty()) continue;
            var3_4 = var3_4.iterator();
            do {
                var1_1 = var2_3 /* !! */ ;
                if (!var3_4.hasNext()) continue block0;
            } while (!irt.f((ise)var3_4.next()));
            var3_4 = this.b;
            var1_1 = var2_3 /* !! */ ;
            if (var3_4 == null) continue;
            dpiq.a((dpir)var3_4, this.c);
            var1_1 = var2_3 /* !! */ ;
        }
    }

    @Override
    public final fcxy c(Object object, fcxy fcxy2) {
        fcxy2 = new wdm(this.b, this.c, fcxy2);
        ((wdm)fcxy2).d = object;
        return fcxy2;
    }
}
