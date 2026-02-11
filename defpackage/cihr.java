package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cihr extends cayv {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/rcs/groups/icon/cleanup/GroupIconCleanupHandler");
    public final lkb a;
    public final fcsu b;
    private final fdjx d;
    private final fcyh e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cihr(fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, lkb lkbVar, fcsu fcsuVar3, fcsu fcsuVar4) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        lkbVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.d = fdjxVar;
        this.e = fcyhVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.a = lkbVar;
        this.b = fcsuVar3;
        this.h = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        pzh pzhVar = new pzh();
        pzhVar.c = true;
        ((caxk) caxzVarL).a = pzhVar.a();
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("GroupIconCleanupHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = caxy.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ((caxy) evuhVar).getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new ciho(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00be, code lost:
    
        if (defpackage.fdin.a(r2, r5, r0) == r1) goto L27;
     */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        cihk cihkVar;
        if (fcxyVar instanceof cihk) {
            cihkVar = (cihk) fcxyVar;
            int i = cihkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cihkVar.c = i - Integer.MIN_VALUE;
            } else {
                cihkVar = new cihk(this, fcxyVar);
            }
        }
        Object objA = cihkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cihkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ((ains) this.h.b()).c("Bugle.Rcs.Groups.Icon.Cleanup.Count");
            cihkVar.c = 1;
            objA = fdin.a(this.e, new cihm(null), cihkVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            ekrw ekrwVarH = c.h();
            ekrwVarH.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/rcs/groups/icon/cleanup/GroupIconCleanupHandler", "cleanupGroupConversationIcons", 103, "GroupIconCleanupHandler.kt")).q("GroupIconCleanupWorker finished");
            return cbcw.i();
        }
        fctl.b(objA);
        ekgb ekgbVar = (ekgb) objA;
        if (ekgbVar.isEmpty()) {
            ekrw ekrwVarH2 = c.h();
            ekrwVarH2.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/rcs/groups/icon/cleanup/GroupIconCleanupHandler", "cleanupGroupConversationIcons", 90, "GroupIconCleanupHandler.kt")).q("No conversations to cleanup");
            return cbcw.i();
        }
        ekrw ekrwVarH3 = c.h();
        ekrwVarH3.X(eksq.a, "BugleGroupManagement");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/rcs/groups/icon/cleanup/GroupIconCleanupHandler", "cleanupGroupConversationIcons", 96, "GroupIconCleanupHandler.kt")).r("There are %d conversations which need to be cleaned up", ekgbVar.size());
        ((ains) this.h.b()).d("Bugle.Rcs.Groups.Icon.Cleanup.Conversation.Count", ekgbVar.size());
        fcyh fcyhVar = this.e;
        cihl cihlVar = new cihl(this, ekgbVar, null);
        cihkVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a0, code lost:
    
        if (r10 != r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        cihn cihnVar;
        cbcw cbcwVarI;
        Object objA;
        Object obj;
        if (fcxyVar instanceof cihn) {
            cihnVar = (cihn) fcxyVar;
            int i = cihnVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cihnVar.d = i - Integer.MIN_VALUE;
            } else {
                cihnVar = new cihn(this, fcxyVar);
            }
        }
        Object objK = cihnVar.b;
        Object obj2 = fcyl.a;
        int i2 = cihnVar.d;
        if (i2 == 0) {
            fctl.b(objK);
            if (!((Boolean) this.g.b()).booleanValue()) {
                ekrw ekrwVarH = c.h();
                ekrwVarH.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/rcs/groups/icon/cleanup/GroupIconCleanupHandler", "handleFlagChange", 69, "GroupIconCleanupHandler.kt")).q("GroupIconCleanupWorker disabled, canceling work");
                return cbcw.i();
            }
            if (((Boolean) this.f.b()).booleanValue()) {
                ekrw ekrwVarH2 = c.h();
                ekrwVarH2.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/rcs/groups/icon/cleanup/GroupIconCleanupHandler", "handleFlagChange", 76, "GroupIconCleanupHandler.kt")).q("GroupIconCleanupWorker disabled because feature flag is enabled, canceling work");
                cbcwVarI = cbcw.i();
                Object objB = this.f.b();
                objB.getClass();
                boolean zBooleanValue = ((Boolean) objB).booleanValue();
                cihnVar.a = cbcwVarI;
                cihnVar.d = 2;
                objA = fdin.a(this.e, new cihq(this, zBooleanValue, null), cihnVar);
                if (objA != obj2) {
                    obj = cbcwVarI;
                    objK = objA;
                    obj.getClass();
                    return obj;
                }
                return obj2;
            }
            cihnVar.d = 1;
            objK = k(cihnVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = cihnVar.a;
                fctl.b(objK);
                obj.getClass();
                return obj;
            }
            fctl.b(objK);
        }
        cbcwVarI = (cbcw) objK;
        Object objB2 = this.f.b();
        objB2.getClass();
        boolean zBooleanValue2 = ((Boolean) objB2).booleanValue();
        cihnVar.a = cbcwVarI;
        cihnVar.d = 2;
        objA = fdin.a(this.e, new cihq(this, zBooleanValue2, null), cihnVar);
        if (objA != obj2) {
        }
        return obj2;
    }
}
