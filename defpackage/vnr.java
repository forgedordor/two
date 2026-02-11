package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vnr implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Context b;
    final /* synthetic */ vwn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vnr(fdpm fdpmVar, Context context, vwn vwnVar) {
        this.a = fdpmVar;
        this.b = context;
        this.c = vwnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vnq vnqVar;
        if (fcxyVar instanceof vnq) {
            vnqVar = (vnq) fcxyVar;
            int i = vnqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vnqVar.b = i - Integer.MIN_VALUE;
            } else {
                vnqVar = new vnq(this, fcxyVar);
            }
        }
        Object obj2 = vnqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vnqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            String string = this.b.getString(R.string.action_show_subject_field);
            string.getClass();
            dihq dihqVar = new dihq(string, null, false, true, zBooleanValue, false, null, false, null, new vnj(this.c), 998);
            vnqVar.b = 1;
            if (fdpmVar.fO(dihqVar, vnqVar) == fcylVar) {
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
