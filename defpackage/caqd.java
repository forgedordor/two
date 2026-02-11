package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caqd implements caar {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/FinishCmsRestoreAfterMessageInsertionWorkItemProcessor");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((caqh) obj).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d6, code lost:
    
        if (defpackage.fdxs.c(r0, r2) == r4) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(caqe caqeVar, caqh caqhVar, fcxy fcxyVar) throws Throwable {
        caqc caqcVar;
        caqe caqeVar2;
        if (fcxyVar instanceof caqc) {
            caqcVar = (caqc) fcxyVar;
            int i = caqcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                caqcVar.d = i - Integer.MIN_VALUE;
            } else {
                caqcVar = new caqc(this, fcxyVar);
            }
        }
        Object obj = caqcVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = caqcVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ekrg ekrgVar = a;
            ekrw ekrwVarJ = ekrgVar.j();
            ekrz ekrzVar = eksq.a;
            ekrwVarJ.X(ekrzVar, "BugleCms");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/FinishCmsRestoreAfterMessageInsertionWorkItemProcessor", "processCmsWorkItem", 57, "FinishCmsRestoreAfterMessageInsertionWorkItemProcessor.kt")).s("Finishing CMS restore for message %s", caqhVar.c);
            Optional optionalOfNullable = Optional.ofNullable(MessagesTable.b(new MessageIdType(caqhVar.c)));
            if (optionalOfNullable.isEmpty()) {
                ekrw ekrwVarJ2 = ekrgVar.j();
                ekrwVarJ2.X(ekrzVar, "BugleCms");
                ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/FinishCmsRestoreAfterMessageInsertionWorkItemProcessor", "processCmsWorkItem", 64, "FinishCmsRestoreAfterMessageInsertionWorkItemProcessor.kt")).s("Failed to find message %s", caqhVar.c);
                return cbcw.k();
            }
            String strU = ((MessagesTable.BindData) optionalOfNullable.get()).U();
            if (strU == null || strU.length() == 0) {
                ekrw ekrwVarJ3 = ekrgVar.j();
                ekrwVarJ3.X(ekrzVar, "BugleCms");
                ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/FinishCmsRestoreAfterMessageInsertionWorkItemProcessor", "processCmsWorkItem", 70, "FinishCmsRestoreAfterMessageInsertionWorkItemProcessor.kt")).s("Message %s has no CMS ID set", caqhVar.c);
                return cbcw.k();
            }
            eiju eijuVarQ = caqeVar.fr().q(strU);
            caqcVar.a = caqeVar;
            caqcVar.d = 1;
            Object objC = fdxs.c(eijuVarQ, caqcVar);
            if (objC != fcylVar) {
                obj = objC;
                caqeVar2 = caqeVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return cbcw.i();
        }
        Object obj2 = caqcVar.a;
        fctl.b(obj);
        caqeVar2 = obj2;
        eiju eijuVarA = caqeVar2.bw().a((eqnd) obj);
        caqcVar.a = null;
        caqcVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return b((caqe) obj, (caqh) obj2, fcxyVar);
    }
}
