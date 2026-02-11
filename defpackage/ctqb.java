package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctqb implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctqd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctqb(fdpm fdpmVar, ctqd ctqdVar) {
        this.a = fdpmVar;
        this.b = ctqdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctqa ctqaVar;
        Object ctqeVar;
        Object obj2;
        if (fcxyVar instanceof ctqa) {
            ctqaVar = (ctqa) fcxyVar;
            int i = ctqaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctqaVar.b = i - Integer.MIN_VALUE;
            } else {
                ctqaVar = new ctqa(this, fcxyVar);
            }
        }
        Object obj3 = ctqaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctqaVar.b;
        if (i2 == 0) {
            fctl.b(obj3);
            fdpm fdpmVar = this.a;
            alqm alqmVar = (alqm) obj;
            if (alqmVar == null) {
                obj2 = null;
            } else {
                ctqd ctqdVar = this.b;
                Context context = ctqdVar.e;
                if (kxj.c(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    String string = context.getString(R.string.message_emergency_action, alqmVar.l());
                    string.getClass();
                    ctqeVar = new ctqf(string, new ctpw(ctqdVar, alqmVar), new ctrb(ctqdVar.h.a()));
                } else {
                    String string2 = context.getString(R.string.banner_message_emergency_title);
                    string2.getClass();
                    String string3 = context.getString(R.string.message_emergency_action, alqmVar.l());
                    string3.getClass();
                    ctqeVar = new ctqe(string2, string3, new ctpx(ctqdVar, alqmVar), new ctrb(ctqdVar.h.a()));
                }
                obj2 = ctqeVar;
            }
            ctqaVar.b = 1;
            if (fdpmVar.fO(obj2, ctqaVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj3);
        }
        return fctx.a;
    }
}
