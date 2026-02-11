package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xrb implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ xrd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xrb(fdpm fdpmVar, xrd xrdVar) {
        this.a = fdpmVar;
        this.b = xrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xra xraVar;
        dihq dihqVar;
        if (fcxyVar instanceof xra) {
            xraVar = (xra) fcxyVar;
            int i = xraVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xraVar.b = i - Integer.MIN_VALUE;
            } else {
                xraVar = new xra(this, fcxyVar);
            }
        }
        Object obj2 = xraVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xraVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                final xrd xrdVar = this.b;
                String string = xrdVar.a.getString(R.string.custom_theme_plugin_title);
                string.getClass();
                dihqVar = new dihq(string, djrr.cL, false, true, true, false, null, false, null, new fdae() { // from class: xqv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        final xrd xrdVar2 = xrdVar;
                        xrdVar2.b.b(new fdap() { // from class: xqw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                ahat ahatVar = (ahat) obj3;
                                ahatVar.getClass();
                                return xrdVar2.c.a(ahatVar);
                            }
                        });
                        return fctx.a;
                    }
                }, 996);
            } else {
                dihqVar = null;
            }
            xraVar.b = 1;
            if (fdpmVar.fO(dihqVar, xraVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
