package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjfw extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ aufh c;
    final /* synthetic */ cjfx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjfw(aufh aufhVar, cjfx cjfxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = aufhVar;
        this.d = cjfxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjfw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0089 A[Catch: IllegalArgumentException -> 0x0014, TryCatch #0 {IllegalArgumentException -> 0x0014, blocks: (B:5:0x0010, B:16:0x0073, B:18:0x0089, B:19:0x0095, B:21:0x00a3, B:22:0x00a5, B:25:0x00ad, B:27:0x00d3, B:29:0x00f9, B:30:0x00fb, B:32:0x0107, B:33:0x0109, B:35:0x0114, B:36:0x0116, B:38:0x011a, B:40:0x011f), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a3 A[Catch: IllegalArgumentException -> 0x0014, TryCatch #0 {IllegalArgumentException -> 0x0014, blocks: (B:5:0x0010, B:16:0x0073, B:18:0x0089, B:19:0x0095, B:21:0x00a3, B:22:0x00a5, B:25:0x00ad, B:27:0x00d3, B:29:0x00f9, B:30:0x00fb, B:32:0x0107, B:33:0x0109, B:35:0x0114, B:36:0x0116, B:38:0x011a, B:40:0x011f), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad A[Catch: IllegalArgumentException -> 0x0014, TRY_ENTER, TryCatch #0 {IllegalArgumentException -> 0x0014, blocks: (B:5:0x0010, B:16:0x0073, B:18:0x0089, B:19:0x0095, B:21:0x00a3, B:22:0x00a5, B:25:0x00ad, B:27:0x00d3, B:29:0x00f9, B:30:0x00fb, B:32:0x0107, B:33:0x0109, B:35:0x0114, B:36:0x0116, B:38:0x011a, B:40:0x011f), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d3 A[Catch: IllegalArgumentException -> 0x0014, TryCatch #0 {IllegalArgumentException -> 0x0014, blocks: (B:5:0x0010, B:16:0x0073, B:18:0x0089, B:19:0x0095, B:21:0x00a3, B:22:0x00a5, B:25:0x00ad, B:27:0x00d3, B:29:0x00f9, B:30:0x00fb, B:32:0x0107, B:33:0x0109, B:35:0x0114, B:36:0x0116, B:38:0x011a, B:40:0x011f), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0162  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        aubk aubkVarB;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            obj2 = this.a;
            try {
                fctl.b(obj);
                aubl aublVar = (aubl) obj;
                if (((Boolean) ((cczi) cjbf.e.get()).e()).booleanValue()) {
                    this.d.c.b((basd) obj2, 9, 74);
                }
                obj2.getClass();
                aublVar.getClass();
                aubkVarB = aubk.b(aublVar.c);
                if (aubkVarB == null) {
                    aubkVarB = aubk.UNKNOWN_STATUS;
                }
                if (aubkVarB != aubk.OK) {
                    ekrd ekrdVar = (ekrd) cjfx.a.h();
                    ekrdVar.X(cqnc.e, ((basf) obj2).f());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/messaging/handler/PostIncomingMessageToChatApiHandler", "chatApiResultToWorkQueueResult", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "PostIncomingMessageToChatApiHandler.kt")).q("IncomingChatApi returned success");
                    return cbcw.i();
                }
                ekrd ekrdVar2 = (ekrd) cjfx.a.j();
                ekrdVar2.X(cqnc.e, ((basf) obj2).f());
                ekrd ekrdVar3 = (ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/rcs/messaging/handler/PostIncomingMessageToChatApiHandler", "chatApiResultToWorkQueueResult", 108, "PostIncomingMessageToChatApiHandler.kt");
                aubk aubkVarB2 = aubk.b(aublVar.c);
                if (aubkVarB2 == null) {
                    aubkVarB2 = aubk.UNKNOWN_STATUS;
                }
                String strName = aubkVarB2.name();
                aubi aubiVarB = aubi.b(aublVar.d);
                if (aubiVarB == null) {
                    aubiVarB = aubi.UNKNOWN_CAUSE;
                }
                ekrdVar3.D("IncomingChatApi returned failure. errorStatus: %s errorCause: %s", strName, aubiVarB);
                aubk aubkVarB3 = aubk.b(aublVar.c);
                if (aubkVarB3 == null) {
                    aubkVarB3 = aubk.UNKNOWN_STATUS;
                }
                return aubkVarB3 == aubk.FAILED_TRANSIENTLY ? cbcw.m() : cbcw.k();
            } catch (IllegalArgumentException e) {
                e = e;
                ekrd ekrdVar4 = (ekrd) ((ekrd) cjfx.a.j()).g(e);
                ekrdVar4.X(cqnc.e, ((basf) obj2).f());
                ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/rcs/messaging/handler/PostIncomingMessageToChatApiHandler$processPendingWorkItemAsync$1", "invokeSuspend", 83, "PostIncomingMessageToChatApiHandler.kt")).q("IncomingChatApi rejected incoming RCS message");
                if (((Boolean) ((cczi) cjbf.e.get()).e()).booleanValue()) {
                    this.d.c.b((basd) obj2, 8, 74);
                }
                return cbcw.k();
            }
        }
        fctl.b(obj);
        aufh aufhVar = this.c;
        basd basdVarA = basd.a(aufhVar.j);
        if (((Boolean) ((cczi) cjbf.e.get()).e()).booleanValue()) {
            this.d.c.b(basdVarA, 4, 74);
        }
        ekrd ekrdVar5 = (ekrd) cjfx.a.h();
        ekrdVar5.X(cqnc.e, basdVarA.f());
        ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/rcs/messaging/handler/PostIncomingMessageToChatApiHandler$processPendingWorkItemAsync$1", "invokeSuspend", 68, "PostIncomingMessageToChatApiHandler.kt")).q("Sending message to IncomingChatApi");
        try {
            eiju eijuVarF = this.d.b.f(aufhVar);
            eijuVarF.getClass();
            this.a = basdVarA;
            this.b = 1;
            obj = fdxs.c(eijuVarF, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
            obj2 = basdVarA;
            aubl aublVar2 = (aubl) obj;
            if (((Boolean) ((cczi) cjbf.e.get()).e()).booleanValue()) {
            }
            obj2.getClass();
            aublVar2.getClass();
            aubkVarB = aubk.b(aublVar2.c);
            if (aubkVarB == null) {
            }
            if (aubkVarB != aubk.OK) {
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            obj2 = basdVarA;
            ekrd ekrdVar42 = (ekrd) ((ekrd) cjfx.a.j()).g(e);
            ekrdVar42.X(cqnc.e, ((basf) obj2).f());
            ((ekrd) ekrdVar42.h("com/google/android/apps/messaging/shared/rcs/messaging/handler/PostIncomingMessageToChatApiHandler$processPendingWorkItemAsync$1", "invokeSuspend", 83, "PostIncomingMessageToChatApiHandler.kt")).q("IncomingChatApi rejected incoming RCS message");
            if (((Boolean) ((cczi) cjbf.e.get()).e()).booleanValue()) {
            }
            return cbcw.k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cjfw(this.c, this.d, fcxyVar);
    }
}
