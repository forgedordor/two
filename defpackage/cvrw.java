package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvrw implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cvry b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvrw(fdpm fdpmVar, cvry cvryVar) {
        this.a = fdpmVar;
        this.b = cvryVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cvrv cvrvVar;
        if (fcxyVar instanceof cvrv) {
            cvrvVar = (cvrv) fcxyVar;
            int i = cvrvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvrvVar.b = i - Integer.MIN_VALUE;
            } else {
                cvrvVar = new cvrv(this, fcxyVar);
            }
        }
        Object obj2 = cvrvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvrvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlk ajlkVar = (ajlk) obj;
            cvry cvryVar = this.b;
            ajlj ajljVarC = ajlkVar.c();
            ajljVarC.getClass();
            ajlj ajljVar = ajlj.GROUP;
            ResolvedRecipient resolvedRecipient = null;
            if ((ajljVarC == ajljVar || ajljVarC == ajlj.ONE_ON_ONE) && !((csea) cvryVar.d.b()).e(csof.a(cvryVar.f))) {
                ekgb ekgbVar = (ekgb) cvryVar.c.d(cvryVar.a).c();
                ekgbVar.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : ekgbVar) {
                    if (((ResolvedRecipient) obj3).H().a()) {
                        arrayList.add(obj3);
                    }
                }
                if (!arrayList.isEmpty()) {
                    resolvedRecipient = (ResolvedRecipient) arrayList.get(0);
                }
            }
            cvsa cvsaVar = new cvsa(resolvedRecipient, ajlkVar.c() == ajljVar, resolvedRecipient != null);
            cvrvVar.b = 1;
            if (fdpmVar.fO(cvsaVar, cvrvVar) == fcylVar) {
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
