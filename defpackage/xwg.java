package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xwg implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ xwm b;
    final /* synthetic */ fduf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xwg(fdpm fdpmVar, xwm xwmVar, fduf fdufVar) {
        this.a = fdpmVar;
        this.b = xwmVar;
        this.c = fdufVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xwf xwfVar;
        if (fcxyVar instanceof xwf) {
            xwfVar = (xwf) fcxyVar;
            int i = xwfVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xwfVar.b = i - Integer.MIN_VALUE;
            } else {
                xwfVar = new xwf(this, fcxyVar);
            }
        }
        Object obj2 = xwfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xwfVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            int iIntValue = ((Number) obj).intValue();
            xwm xwmVar = this.b;
            final fduf fdufVar = this.c;
            long j = ije.d;
            long jF = ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.15f, ije.f(j));
            long j2 = ije.a;
            if (iIntValue < 0) {
                throw new IllegalArgumentException("Cannot have negative reply count.");
            }
            String quantityString = iIntValue <= 99 ? xwmVar.a.getResources().getQuantityString(R.plurals.reply_button_content_description, iIntValue, Integer.valueOf(iIntValue)) : xwmVar.a.getResources().getString(R.string.reply_button_overflow_content_description, 99);
            quantityString.getClass();
            diwu diwuVar = new diwu(iIntValue, new ije(j2), quantityString, djrr.cp, new ije(j), new ije(jF), new ije(j), new fdae() { // from class: xwa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    fdufVar.f(Boolean.valueOf(!((Boolean) r0.c()).booleanValue()));
                    return fctx.a;
                }
            });
            xwfVar.b = 1;
            if (fdpmVar.fO(diwuVar, xwfVar) == fcylVar) {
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
