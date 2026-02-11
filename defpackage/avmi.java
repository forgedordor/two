package defpackage;

import androidx.work.WorkerParameters;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avmi extends fcyz implements fdat {
    boolean a;
    Object b;
    int c;
    final /* synthetic */ avmk d;
    final /* synthetic */ WorkerParameters e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avmi(avmk avmkVar, WorkerParameters workerParameters, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = avmkVar;
        this.e = workerParameters;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avmi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:7:0x0019, B:37:0x00b6, B:10:0x0022, B:31:0x00a0, B:34:0x00ab, B:11:0x0027, B:26:0x0080, B:12:0x002b, B:20:0x0041, B:22:0x0049, B:24:0x004f, B:17:0x0035), top: B:48:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:7:0x0019, B:37:0x00b6, B:10:0x0022, B:31:0x00a0, B:34:0x00ab, B:11:0x0027, B:26:0x0080, B:12:0x002b, B:20:0x0041, B:22:0x0049, B:24:0x004f, B:17:0x0035), top: B:48:0x0011 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean zBooleanValue;
        avlm avlmVar;
        avlm avlmVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
            if (i == 0) {
                fctl.b(obj);
                avmk avmkVar = this.d;
                this.c = 1;
                obj = avmkVar.e(this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                if (i == 2) {
                    fctl.b(obj);
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    avlmVar = (avlm) this.d.c.b();
                    this.b = avlmVar;
                    this.a = zBooleanValue;
                    this.c = 3;
                    if (avlmVar.c(this) != fcylVar) {
                        avlmVar2 = avlmVar;
                        if (zBooleanValue) {
                        }
                    }
                    return fcylVar;
                }
                if (i != 3) {
                    fctl.b(obj);
                    ekrw ekrwVarH = avmk.a.h();
                    ekrwVarH.X(eksq.a, "BugleWorkContactsSync");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker$startWork$1", "invokeSuspend", 67, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Finished sync.");
                    return new qao();
                }
                zBooleanValue = this.a;
                Object obj2 = this.b;
                fctl.b(obj);
                avlmVar2 = obj2;
                if (zBooleanValue) {
                    this.b = null;
                    this.c = 5;
                    if (avlmVar2.b(this) == fcylVar) {
                        return fcylVar;
                    }
                    ekrw ekrwVarH2 = avmk.a.h();
                    ekrwVarH2.X(eksq.a, "BugleWorkContactsSync");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker$startWork$1", "invokeSuspend", 67, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Finished sync.");
                    return new qao();
                }
                this.b = null;
                this.c = 4;
                if (avlmVar2.a(this) == fcylVar) {
                    return fcylVar;
                }
                ekrw ekrwVarH22 = avmk.a.h();
                ekrwVarH22.X(eksq.a, "BugleWorkContactsSync");
                ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker$startWork$1", "invokeSuspend", 67, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Finished sync.");
                return new qao();
            }
            fctl.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                return new qao();
            }
            ekrw ekrwVarH3 = avmk.a.h();
            ekrwVarH3.X(eksq.a, "BugleWorkContactsSync");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker$startWork$1", "invokeSuspend", 54, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Starting sync.");
            avmk avmkVar2 = this.d;
            Instant instantF = ((cogw) avmkVar2.b.b()).f();
            instantF.getClass();
            this.c = 2;
            obj = avmkVar2.d(instantF, this);
            if (obj != fcylVar) {
                zBooleanValue = ((Boolean) obj).booleanValue();
                avlmVar = (avlm) this.d.c.b();
                this.b = avlmVar;
                this.a = zBooleanValue;
                this.c = 3;
                if (avlmVar.c(this) != fcylVar) {
                }
            }
            return fcylVar;
        } catch (Throwable th) {
            ekrg ekrgVar = avmk.a;
            ekrw ekrwVarI = ekrgVar.i();
            ekrz ekrzVar = eksq.a;
            ekrwVarI.X(ekrzVar, "BugleWorkContactsSync");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker$startWork$1", "invokeSuspend", 70, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Error encountered during sync.");
            WorkerParameters workerParameters = this.e;
            if (avcb.a(th)) {
                if (workerParameters.e <= 5) {
                    ekrw ekrwVarH4 = ekrgVar.h();
                    ekrwVarH4.X(ekrzVar, "BugleWorkContactsSync");
                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker", "shouldRetry", 107, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Marking work as retry.");
                    return new qan();
                }
                ekrw ekrwVarH5 = ekrgVar.h();
                ekrwVarH5.X(ekrzVar, "BugleWorkContactsSync");
                ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker", "shouldRetry", 104, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Max retry count reached.");
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avmi(this.d, this.e, fcxyVar);
    }
}
