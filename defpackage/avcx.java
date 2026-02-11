package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avcx implements aiyu {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/contacts/sync/analytics/ContactsSyncRecurringMetricsLoggerImpl");
    public final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avcx(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.b = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        avcw avcwVar;
        if (fcxyVar instanceof avcw) {
            avcwVar = (avcw) fcxyVar;
            int i = avcwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avcwVar.c = i - Integer.MIN_VALUE;
            } else {
                avcwVar = new avcw(this, fcxyVar);
            }
        }
        Object objA = avcwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avcwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            Object objB = this.c.b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            avcv avcvVar = new avcv(null, this);
            avcwVar.c = 1;
            objA = fdin.a(fcyhVarA, avcvVar, avcwVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objA) {
            List list = (List) obj;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String strQ = ((ParticipantsTable.BindData) it.next()).Q();
                    if (strQ == null || fdgn.H(strQ)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ((ains) this.e.b()).e("Bugle.RecentConversations.RecipientWithoutName.Count", arrayList.size());
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aiyu
    public final void b() {
        Object objB = this.d.b();
        objB.getClass();
        auvw.k((fdjx) objB, null, null, new avcu(this, null), 3);
    }
}
