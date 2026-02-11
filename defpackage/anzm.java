package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class anzm extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ anzp c;
    final /* synthetic */ anzn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anzm(anzp anzpVar, anzn anznVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = anzpVar;
        this.d = anznVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((anzm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c5, code lost:
    
        if (r15 == r0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0126, code lost:
    
        if (r15 != r0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0173, code lost:
    
        if (r15 == r0) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01aa, code lost:
    
        if (r15 != r0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086 A[PHI: r15
      0x0086: PHI (r15v27 java.lang.Object) = (r15v26 java.lang.Object), (r15v0 java.lang.Object) binds: [B:22:0x0084, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0112 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x0019, B:9:0x0020, B:41:0x0104, B:43:0x0112, B:45:0x0120, B:47:0x0124, B:39:0x00e8), top: B:69:0x000f }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ParticipantsTable.BindData bindData;
        Object obj2;
        boolean zBooleanValue;
        Object objA;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.b;
        try {
        } catch (Throwable th) {
            anzn anznVar = this.d;
            this.a = null;
            this.b = 7;
            ekrw ekrwVarI = anzn.a.i();
            ekrwVarI.X(eksq.a, "BugleRecipientSync");
            ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) r1;
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/ParticipantContactSyncHandler", "logSyncFailure", 136, "ParticipantContactSyncHandler.kt")).C("ParticipantContactSync: error while syncing participant %s with contact %s. Attempting retry.", bindData2.R(), bindData2.u());
            Object objA2 = ((aoap) anznVar.d.b()).a(6, this);
            fcyl fcylVar2 = fcyl.a;
            if (objA2 != fcylVar2) {
                objA2 = fctx.a;
            }
            if (objA2 != fcylVar2) {
                objA2 = fctx.a;
            }
        }
        switch (r1) {
            case 0:
                fctl.b(obj);
                ekrw ekrwVarH = anzn.a.h();
                ekrwVarH.X(eksq.a, "BugleRecipientSync");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/ParticipantContactSyncHandler$processPendingWorkItemAsync$1", "invokeSuspend", 57, "ParticipantContactSyncHandler.kt")).t("ParticipantContactSync: Starting sync for participant %s", this.c.c);
                aoap aoapVar = (aoap) this.d.d.b();
                this.b = 1;
                Object objA3 = aoapVar.a(4, this);
                if (objA3 != fcylVar) {
                    objA3 = fctx.a;
                }
                if (objA3 != fcylVar) {
                    anzn anznVar2 = this.d;
                    String str = this.c.c;
                    str.getClass();
                    this.b = 2;
                    obj = anznVar2.k(str, this);
                    if (obj != fcylVar) {
                        bindData = (ParticipantsTable.BindData) obj;
                        if (bindData == null) {
                            anzp anzpVar = this.c;
                            if (bindData.u() != anzpVar.d || !fdbq.f(bindData.N(), anzpVar.e)) {
                                anzn anznVar3 = this.d;
                                this.b = 4;
                                ekrw ekrwVarH2 = anzn.a.h();
                                ekrwVarH2.X(eksq.a, "BugleRecipientSync");
                                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/ParticipantContactSyncHandler", "logParticipantContactMismatch", 119, "ParticipantContactSyncHandler.kt")).q("ParticipantContactSync: participant contact data does not match work item. Completing.");
                                Object objA4 = ((aoap) anznVar3.d.b()).a(8, this);
                                if (objA4 != fcylVar) {
                                    objA4 = fctx.a;
                                }
                                if (objA4 != fcylVar) {
                                    objA4 = fctx.a;
                                    break;
                                }
                            } else {
                                anzn anznVar4 = this.d;
                                Object objB = anznVar4.b.b();
                                objB.getClass();
                                anzl anzlVar = new anzl(anznVar4, bindData, null);
                                this.a = bindData;
                                this.b = 5;
                                obj = fdin.a((fcyh) objB, anzlVar, this);
                                obj2 = bindData;
                                if (obj != fcylVar) {
                                    zBooleanValue = ((Boolean) obj).booleanValue();
                                    anzn anznVar5 = this.d;
                                    this.a = obj2;
                                    this.b = 6;
                                    if (!zBooleanValue) {
                                        objA = ((aoap) anznVar5.d.b()).a(5, this);
                                        if (objA != fcylVar) {
                                            objA = fctx.a;
                                        }
                                        if (objA != fcylVar) {
                                        }
                                    }
                                    objA = fctx.a;
                                    break;
                                }
                            }
                        } else {
                            anzn anznVar6 = this.d;
                            String str2 = this.c.c;
                            str2.getClass();
                            this.b = 3;
                            ekrw ekrwVarH3 = anzn.a.h();
                            ekrwVarH3.X(eksq.a, "BugleRecipientSync");
                            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/ParticipantContactSyncHandler", "logParticipantNotFound", 109, "ParticipantContactSyncHandler.kt")).t("ParticipantContactSync: participant with ID %s not found. Attempting retry.", str2);
                            Object objA5 = ((aoap) anznVar6.d.b()).a(7, this);
                            if (objA5 != fcylVar) {
                                objA5 = fctx.a;
                            }
                            if (objA5 != fcylVar) {
                                objA5 = fctx.a;
                                break;
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(obj);
                anzn anznVar22 = this.d;
                String str3 = this.c.c;
                str3.getClass();
                this.b = 2;
                obj = anznVar22.k(str3, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            case 2:
                fctl.b(obj);
                bindData = (ParticipantsTable.BindData) obj;
                if (bindData == null) {
                }
                return fcylVar;
            case 3:
                fctl.b(obj);
                return cbcw.m();
            case 4:
                fctl.b(obj);
                return cbcw.i();
            case 5:
                Object obj3 = this.a;
                fctl.b(obj);
                obj2 = obj3;
                zBooleanValue = ((Boolean) obj).booleanValue();
                anzn anznVar52 = this.d;
                this.a = obj2;
                this.b = 6;
                if (!zBooleanValue) {
                }
                objA = fctx.a;
                break;
            case 6:
                Object obj4 = this.a;
                fctl.b(obj);
                return cbcw.i();
            default:
                fctl.b(obj);
                return cbcw.m();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new anzm(this.c, this.d, fcxyVar);
    }
}
