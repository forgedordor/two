package defpackage;

import j$.time.Duration;
import java.io.Closeable;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
@fcsv
/* loaded from: classes2.dex */
public final class ahxy implements ahwe {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcyh g;
    public final fcsu h;
    public final fcsu i;
    public final fdjx j;
    public final ahtq k;
    private final fcsu l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahxy(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcyh fcyhVar, fcsu fcsuVar6, fcsu fcsuVar7, fdjx fdjxVar, ahtq ahtqVar, fcsu fcsuVar8) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcyhVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fdjxVar.getClass();
        fcsuVar8.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcyhVar;
        this.h = fcsuVar6;
        this.i = fcsuVar7;
        this.j = fdjxVar;
        this.k = ahtqVar;
        this.l = fcsuVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Duration l(ahxy ahxyVar, enzp enzpVar, UUID uuid) {
        return ahxyVar.n(enzpVar, uuid, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Duration n(enzp enzpVar, UUID uuid, boolean z) {
        return ahwi.c((ahwi) this.i.b(), enzpVar, uuid, 1, z, 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void o(int i, enze enzeVar) {
        ahwi.d((ahwi) this.i.b(), enzp.REQUEST_RESTORE_AFTER_APP_UPDATE, i, null, enzeVar, 0, 44);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ahwe
    public final int a() {
        return 1;
    }

    /* JADX DEBUG: Class process forced to load method for inline: emna.a(enzd):enze */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0043 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003a, B:51:0x0134, B:48:0x0113, B:53:0x0148), top: B:64:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0148 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003a, B:51:0x0134, B:48:0x0113, B:53:0x0148), top: B:64:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r2v5, types: [eieu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(UUID uuid, aiaf aiafVar, fcxy fcxyVar) throws Throwable {
        ahxa ahxaVar;
        Throwable th;
        ?? r4;
        Duration durationL;
        fdci fdciVar;
        Closeable closeable;
        aiaf aiafVar2;
        UUID uuid2;
        fdci fdciVar2;
        Closeable closeable2;
        Duration duration;
        UUID uuid3;
        String str = "BasicRestoreWorkflowSteps.kt";
        if (fcxyVar instanceof ahxa) {
            ahxaVar = (ahxa) fcxyVar;
            int i = ahxaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxaVar.e = i - Integer.MIN_VALUE;
            } else {
                ahxaVar = new ahxa(this, fcxyVar);
            }
        }
        Object obj = ahxaVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxaVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                ?? H = eiiy.h("BasicRestoreWorkflowSteps#completeRestore");
                try {
                    if (ahuj.a(aiafVar)) {
                        l(this, enzp.COMPLETE_FROM_STALLED_RESTORE, uuid);
                    }
                    durationL = l(this, enzp.COMPLETE_RESTORE, uuid);
                    fdciVar = new fdci();
                    fdciVar.a = enzc.UNKNOWN;
                    if (((apve) this.h.b()).a()) {
                        ahwd ahwdVar = (ahwd) this.b.b();
                        ahxaVar.f = uuid;
                        ahxaVar.a = aiafVar;
                        ahxaVar.b = H;
                        ahxaVar.g = durationL;
                        ahxaVar.h = fdciVar;
                        ahxaVar.e = 1;
                        Object objO = ahwdVar.o(uuid, ahxaVar);
                        if (objO != fcylVar) {
                            uuid2 = uuid;
                            fdciVar2 = fdciVar;
                            closeable2 = H;
                            obj = objO;
                            aiafVar2 = aiafVar;
                        }
                        return fcylVar;
                    }
                    closeable = H;
                    aiafVar2 = aiafVar;
                    uuid2 = uuid;
                    duration = durationL;
                    if (!z) {
                        ahwi ahwiVar = (ahwi) this.i.b();
                        enzp enzpVar = enzp.COMPLETE_RESTORE;
                        enzd enzdVar = (enzd) enze.a.createBuilder();
                        enzdVar.getClass();
                        emna.b((enzc) fdciVar.a, enzdVar);
                        ahwi.d(ahwiVar, enzpVar, 4, uuid2, emna.a(enzdVar), 0, 40);
                        fczl.a(closeable, null);
                        return fctx.a;
                    }
                    fcyh fcyhVarA = eicg.a(this.g);
                    ahxb ahxbVar = new ahxb(null, uuid2, this, aiafVar2);
                    ahxaVar.f = uuid2;
                    ahxaVar.a = closeable;
                    ahxaVar.b = duration;
                    ahxaVar.g = null;
                    ahxaVar.h = null;
                    ahxaVar.e = 2;
                    if (fdin.a(fcyhVarA, ahxbVar, ahxaVar) != fcylVar) {
                        uuid3 = uuid2;
                        ahwi.b((ahwi) this.i.b(), enzp.COMPLETE_RESTORE, uuid3, duration, null, 504);
                        fczl.a(closeable, null);
                        return fctx.a;
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    str = H;
                    th = th;
                    r4 = str;
                    throw th;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                duration = (Duration) ahxaVar.b;
                closeable = (Closeable) ahxaVar.a;
                UUID uuid4 = ahxaVar.f;
                fctl.b(obj);
                uuid3 = uuid4;
                ahwi.b((ahwi) this.i.b(), enzp.COMPLETE_RESTORE, uuid3, duration, null, 504);
                fczl.a(closeable, null);
                return fctx.a;
            }
            fdciVar2 = ahxaVar.h;
            durationL = ahxaVar.g;
            closeable2 = (Closeable) ahxaVar.b;
            aiafVar2 = (aiaf) ahxaVar.a;
            uuid2 = ahxaVar.f;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                r4 = closeable2;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(r4, th);
                    throw th4;
                }
            }
            ahto ahtoVar = (ahto) obj;
            if (ahtoVar == null) {
                k(enzp.COMPLETE_RESTORE, uuid2);
                throw new IllegalStateException(a.h(uuid2, "No restore execution found for [", "]"));
            }
            z = ahtoVar.c == aiaf.WAITING_ON_APP_UPDATE;
            if (z) {
                fdciVar2.a = ((ahya) this.l.b()).a(ahtoVar, 1);
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleRestore");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps", "completeRestore", 213, "BasicRestoreWorkflowSteps.kt")).G("App update is required: %s [%s]", z, uuid2);
            closeable = closeable2;
            fdciVar = fdciVar2;
            duration = durationL;
            if (!z) {
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahxc ahxcVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof ahxc) {
            ahxcVar = (ahxc) fcxyVar;
            int i = ahxcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxcVar.c = i - Integer.MIN_VALUE;
            } else {
                ahxcVar = new ahxc(this, fcxyVar);
            }
        }
        Object obj = ahxcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxcVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("BasicRestoreWorkflowSteps#doAttachmentRestore");
            try {
                fdcg fdcgVar = new fdcg();
                l(this, enzp.DO_ATTACHMENTS_RESTORE, uuid);
                fcyh fcyhVarA = eicg.a(this.g);
                ahxe ahxeVar = new ahxe(null, this, uuid, fdcgVar);
                ahxcVar.d = eieuVarH;
                ahxcVar.c = 1;
                Object objA = fdin.a(fcyhVarA, ahxeVar, ahxcVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = ahxcVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        long j = ((fdhi) obj).c;
        fczl.a(eieuVar, null);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahxf ahxfVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof ahxf) {
            ahxfVar = (ahxf) fcxyVar;
            int i = ahxfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxfVar.c = i - Integer.MIN_VALUE;
            } else {
                ahxfVar = new ahxf(this, fcxyVar);
            }
        }
        Object obj = ahxfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxfVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("BasicRestoreWorkflowSteps#doBugleDbRestore");
            try {
                n(enzp.DO_BUGLE_DATABASE_RESTORE, uuid, false);
                fcyh fcyhVarA = eicg.a(this.g);
                ahxi ahxiVar = new ahxi(null, this, uuid);
                ahxfVar.d = eieuVarH;
                ahxfVar.c = 1;
                Object objA = fdin.a(fcyhVarA, ahxiVar, ahxfVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = ahxfVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        long j = ((fdhi) obj).c;
        fczl.a(eieuVar, null);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(UUID uuid, aiaf aiafVar, fcxy fcxyVar) throws Throwable {
        ahxj ahxjVar;
        UUID uuid2 = uuid;
        if (fcxyVar instanceof ahxj) {
            ahxjVar = (ahxj) fcxyVar;
            int i = ahxjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxjVar.c = i - Integer.MIN_VALUE;
            } else {
                ahxjVar = new ahxj(this, fcxyVar);
            }
        }
        Object objA = ahxjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxjVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ayrq ayrqVar = ayrq.a;
            ahxk ahxkVar = new ahxk(this, uuid2, aiafVar, null);
            ahxjVar.d = uuid2;
            ahxjVar.c = 1;
            objA = ayrqVar.a("BasicRestoreWorkflowSteps#doCompleteRestore", ahxkVar, ahxjVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uuid2 = ahxjVar.d;
            fctl.b(objA);
        }
        UUID uuid3 = uuid2;
        long j = ((fdhi) objA).c;
        ahwi ahwiVar = (ahwi) this.i.b();
        enzp enzpVar = enzp.DO_COMPLETE_RESTORE;
        Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(j), fdhi.d(j));
        durationOfSeconds.getClass();
        ahwi.a(ahwiVar, enzpVar, uuid3, 0, 0, 0, 0, null, durationOfSeconds, null, null, null, 1916);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(UUID uuid, aiba aibaVar, fcxy fcxyVar) throws Throwable {
        ahxp ahxpVar;
        UUID uuid2;
        aiba aibaVar2;
        if (fcxyVar instanceof ahxp) {
            ahxpVar = (ahxp) fcxyVar;
            int i = ahxpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxpVar.c = i - Integer.MIN_VALUE;
            } else {
                ahxpVar = new ahxp(this, fcxyVar);
            }
        }
        Object objA = ahxpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxpVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ayrq ayrqVar = ayrq.a;
            ahxq ahxqVar = new ahxq(uuid, this, aibaVar, null);
            ahxpVar.d = uuid;
            ahxpVar.e = aibaVar;
            ahxpVar.c = 1;
            objA = ayrqVar.a("BasicRestoreWorkflowSteps#initializeRestore", ahxqVar, ahxpVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            uuid2 = uuid;
            aibaVar2 = aibaVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aiba aibaVar3 = ahxpVar.e;
            UUID uuid3 = ahxpVar.d;
            fctl.b(objA);
            aibaVar2 = aibaVar3;
            uuid2 = uuid3;
        }
        long j = ((fdhi) objA).c;
        ahwi ahwiVar = (ahwi) this.i.b();
        enzp enzpVar = enzp.INITIALIZE_RESTORE_WORKFLOW;
        Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(j), fdhi.d(j));
        durationOfSeconds.getClass();
        ahwi.a(ahwiVar, enzpVar, uuid2, 0, 0, 0, 0, aibaVar2, durationOfSeconds, null, null, null, 1852);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(UUID uuid, File file, szf szfVar, fcxy fcxyVar) throws Throwable {
        ahxr ahxrVar;
        Throwable th;
        eieu eieuVar;
        UUID uuid2;
        Duration duration;
        if (fcxyVar instanceof ahxr) {
            ahxrVar = (ahxr) fcxyVar;
            int i = ahxrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxrVar.c = i - Integer.MIN_VALUE;
            } else {
                ahxrVar = new ahxr(this, fcxyVar);
            }
        }
        ahxr ahxrVar2 = ahxrVar;
        Object obj = ahxrVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxrVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("BasicRestoreWorkflowSteps#requestAttachmentRestore");
            try {
                Duration durationL = l(this, enzp.REQUEST_ATTACHMENTS_RESTORE, uuid);
                fcyh fcyhVarA = eicg.a(this.g);
                ahxs ahxsVar = new ahxs(null, uuid, this, file, szfVar);
                ahxrVar2.d = uuid;
                ahxrVar2.f = eieuVarH;
                ahxrVar2.e = durationL;
                ahxrVar2.c = 1;
                if (fdin.a(fcyhVarA, ahxsVar, ahxrVar2) == fcylVar) {
                    return fcylVar;
                }
                uuid2 = uuid;
                eieuVar = eieuVarH;
                duration = durationL;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Duration duration2 = ahxrVar2.e;
            eieuVar = ahxrVar2.f;
            UUID uuid3 = ahxrVar2.d;
            try {
                fctl.b(obj);
                duration = duration2;
                uuid2 = uuid3;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        ahwi.b((ahwi) this.i.b(), enzp.REQUEST_ATTACHMENTS_RESTORE, uuid2, duration, null, 504);
        fczl.a(eieuVar, null);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(UUID uuid, File file, szu szuVar, fcxy fcxyVar) throws Throwable {
        ahxt ahxtVar;
        Throwable th;
        eieu eieuVar;
        UUID uuid2;
        Duration duration;
        if (fcxyVar instanceof ahxt) {
            ahxtVar = (ahxt) fcxyVar;
            int i = ahxtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxtVar.c = i - Integer.MIN_VALUE;
            } else {
                ahxtVar = new ahxt(this, fcxyVar);
            }
        }
        ahxt ahxtVar2 = ahxtVar;
        Object obj = ahxtVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxtVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("BasicRestoreWorkflowSteps#requestBugleDbRestore");
            try {
                Duration durationL = l(this, enzp.REQUEST_BUGLE_DATABASE_RESTORE, uuid);
                fcyh fcyhVarA = eicg.a(this.g);
                ahxv ahxvVar = new ahxv(null, uuid, this, file, szuVar);
                ahxtVar2.d = uuid;
                ahxtVar2.f = eieuVarH;
                ahxtVar2.e = durationL;
                ahxtVar2.c = 1;
                if (fdin.a(fcyhVarA, ahxvVar, ahxtVar2) == fcylVar) {
                    return fcylVar;
                }
                uuid2 = uuid;
                eieuVar = eieuVarH;
                duration = durationL;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Duration duration2 = ahxtVar2.e;
            eieuVar = ahxtVar2.f;
            UUID uuid3 = ahxtVar2.d;
            try {
                fctl.b(obj);
                duration = duration2;
                uuid2 = uuid3;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        ahwi.b((ahwi) this.i.b(), enzp.REQUEST_BUGLE_DATABASE_RESTORE, uuid2, duration, null, 504);
        fczl.a(eieuVar, null);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd A[Catch: all -> 0x0042, TryCatch #2 {all -> 0x0042, blocks: (B:12:0x0038, B:30:0x00c7, B:32:0x00cd, B:34:0x00d9, B:35:0x00f2, B:19:0x0056, B:21:0x0064, B:24:0x0086, B:26:0x00a4, B:29:0x00c2), top: B:57:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011a A[Catch: all -> 0x0172, TryCatch #1 {all -> 0x0172, blocks: (B:38:0x0112, B:40:0x011a, B:41:0x0134), top: B:55:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0134 A[Catch: all -> 0x0172, TRY_LEAVE, TryCatch #1 {all -> 0x0172, blocks: (B:38:0x0112, B:40:0x011a, B:41:0x0134), top: B:55:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x010e -> B:13:0x003b). Please report as a decompilation issue!!! */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(List list, fcxy fcxyVar) throws Throwable {
        ahxw ahxwVar;
        Throwable th;
        eieu eieuVarH;
        Iterator it;
        if (fcxyVar instanceof ahxw) {
            ahxwVar = (ahxw) fcxyVar;
            int i = ahxwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxwVar.d = i - Integer.MIN_VALUE;
            } else {
                ahxwVar = new ahxw(this, fcxyVar);
            }
        }
        Object objB = ahxwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxwVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                eieuVarH = eiiy.h("BasicRestoreWorkflowSteps#requestRestoreAfterAppUpdate");
                if (!((apve) this.h.b()).a()) {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleRestore");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps", "requestRestoreAfterAppUpdate", 398, "BasicRestoreWorkflowSteps.kt")).q("requireAppUpdateForD2DRestore flag is false, skipping restore after app update");
                    o(5, null);
                    fctx fctxVar = fctx.a;
                    fczl.a(eieuVarH, null);
                    return fctxVar;
                }
                ekrg ekrgVar = a;
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH2.X(ekrzVar, "BugleRestore");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps", "requestRestoreAfterAppUpdate", 402, "BasicRestoreWorkflowSteps.kt")).q("Requesting restore after app update");
                if (!list.isEmpty()) {
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                    fczl.a(eieuVarH, null);
                    return fctx.a;
                }
                ekrw ekrwVarH3 = ekrgVar.h();
                ekrwVarH3.X(ekrzVar, "BugleRestore");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps", "requestRestoreAfterAppUpdate", 404, "BasicRestoreWorkflowSteps.kt")).q("No session ids passed in for restore after app update");
                o(3, null);
                fctx fctxVar2 = fctx.a;
                fczl.a(eieuVarH, null);
                return fctxVar2;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Duration durationL = ahxwVar.f;
            UUID uuid = ahxwVar.e;
            Object obj = ahxwVar.a;
            eieuVarH = ahxwVar.g;
            fctl.b(objB);
            Iterator it2 = obj;
            Duration duration = durationL;
            Iterator it3 = it2;
            eieu eieuVar = eieuVarH;
            UUID uuid2 = uuid;
            try {
                if (((Boolean) objB).booleanValue()) {
                    fcsu fcsuVar = this.c;
                    ((aibb) fcsuVar.b()).c(uuid2, 1);
                    ((aibb) fcsuVar.b()).b(uuid2, 1);
                    ((aibb) fcsuVar.b()).e(uuid2);
                    ((aibb) fcsuVar.b()).d(uuid2, aiaf.COMPLETE_SUCCESS);
                    ahwi.b((ahwi) this.i.b(), enzp.REQUEST_RESTORE_AFTER_APP_UPDATE, uuid2, duration, null, 504);
                } else {
                    enzd enzdVar = (enzd) enze.a.createBuilder();
                    enzdVar.getClass();
                    emna.b(enzc.BACKUP_SCHEMA_OUT_OF_DATE, enzdVar);
                    o(8, emna.a(enzdVar));
                }
                it = it3;
                eieuVarH = eieuVar;
                while (it.hasNext()) {
                    ahto ahtoVar = (ahto) it.next();
                    uuid = ahtoVar.a;
                    aiaa aiaaVar = ahtoVar.f;
                    if (aiaaVar == null) {
                        ekrw ekrwVarH4 = a.h();
                        ekrwVarH4.X(eksq.a, "BugleRestore");
                        ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps", "requestRestoreAfterAppUpdate", 414, "BasicRestoreWorkflowSteps.kt")).t("Could not find backup database metadata for session id [%s]", uuid);
                    } else {
                        durationL = l(this, enzp.REQUEST_RESTORE_AFTER_APP_UPDATE, uuid);
                        ahya ahyaVar = (ahya) this.l.b();
                        ahxwVar.g = eieuVarH;
                        ahxwVar.a = it;
                        ahxwVar.e = uuid;
                        ahxwVar.f = durationL;
                        ahxwVar.d = 1;
                        objB = ahyaVar.b(uuid, aiaaVar, ahxwVar);
                        it2 = it;
                        if (objB == fcylVar) {
                            return fcylVar;
                        }
                        Duration duration2 = durationL;
                        Iterator it32 = it2;
                        eieu eieuVar2 = eieuVarH;
                        UUID uuid22 = uuid;
                        if (((Boolean) objB).booleanValue()) {
                        }
                        it = it32;
                        eieuVarH = eieuVar2;
                        while (it.hasNext()) {
                        }
                    }
                }
                fczl.a(eieuVarH, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar2, th);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v9, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r13 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahxx ahxxVar;
        ekqh it;
        Object obj;
        if (fcxyVar instanceof ahxx) {
            ahxxVar = (ahxx) fcxyVar;
            int i = ahxxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxxVar.d = i - Integer.MIN_VALUE;
            } else {
                ahxxVar = new ahxx(this, fcxyVar);
            }
        }
        Object objM = ahxxVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxxVar.d;
        if (i2 == 0) {
            fctl.b(objM);
            ahwd ahwdVar = (ahwd) this.b.b();
            ahxxVar.d = 1;
            objM = ahwdVar.m(uuid, ahxxVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = ahxxVar.e;
                Object obj2 = ahxxVar.a;
                fctl.b(objM);
                obj = obj2;
                while (it.hasNext()) {
                    E next = it.next();
                    next.getClass();
                    btrc btrcVar = (btrc) next;
                    String str = btrcVar.m().e;
                    str.getClass();
                    aiad aiadVarM = btrcVar.m();
                    int i3 = (int) (aiadVarM.c == 3 ? (ahzy) aiadVarM.d : ahzy.a).c;
                    aiad aiadVarM2 = btrcVar.m();
                    ahzy ahzyVar = aiadVarM2.c == 3 ? (ahzy) aiadVarM2.d : ahzy.a;
                    ((ahtn) this.d.b()).h(i3, str, this.k, ahzyVar.e);
                    ahwd ahwdVar2 = (ahwd) this.b.b();
                    long jK = btrcVar.k();
                    ahxxVar.a = obj;
                    ahxxVar.e = (ekfx) it;
                    ahxxVar.d = 2;
                    if (ahwdVar2.q(jK, ahxxVar) == fcylVar) {
                        return fcylVar;
                    }
                }
                return new Integer(((ekgb) obj).size());
            }
            fctl.b(objM);
        }
        ekgb ekgbVar = (ekgb) objM;
        it = ekgbVar.iterator();
        it.getClass();
        obj = ekgbVar;
        while (it.hasNext()) {
        }
        return new Integer(((ekgb) obj).size());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(enzp enzpVar, UUID uuid) {
        ahwi.d((ahwi) this.i.b(), enzpVar, 3, uuid, null, 0, 56);
    }
}
