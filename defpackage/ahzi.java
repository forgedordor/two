package defpackage;

import j$.time.Duration;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahzi implements ahwe {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/restore/impl/RestoreAnytimeCompatibleRestoreWorkflowSteps");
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
    public final fcsu l;
    public final arjj m;
    public final fcsu n;
    public final ahzu o;
    public final awgs p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private final arjq t;
    private final fcsu u;
    private final feav v;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahzi(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcyh fcyhVar, fcsu fcsuVar7, fcsu fcsuVar8, fdjx fdjxVar, ahtq ahtqVar, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, awgt awgtVar, fcsu fcsuVar12, arjq arjqVar, arjj arjjVar, fcsu fcsuVar13, fcsu fcsuVar14, ahzv ahzvVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcyhVar.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fdjxVar.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        ahzvVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.q = fcsuVar5;
        this.f = fcsuVar6;
        this.g = fcyhVar;
        this.h = fcsuVar7;
        this.i = fcsuVar8;
        this.j = fdjxVar;
        this.k = ahtqVar;
        this.r = fcsuVar9;
        this.l = fcsuVar10;
        this.s = fcsuVar11;
        this.t = arjqVar;
        this.m = arjjVar;
        this.n = fcsuVar13;
        this.u = fcsuVar14;
        this.v = new feaz();
        this.o = ahzvVar.a(a, null, null);
        long j = fdhi.a;
        Object objB = fcsuVar12.b();
        objB.getClass();
        Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(fdhk.g(((Number) objB).longValue(), fdhl.d)), fdhi.d(r1));
        durationOfSeconds.getClass();
        cogw cogwVar = (cogw) awgtVar.a.b();
        cogwVar.getClass();
        this.p = new awgs(cogwVar, durationOfSeconds);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object r(ahzi ahziVar, enzp enzpVar, UUID uuid, fcxy fcxyVar) {
        return ahziVar.w(enzpVar, uuid, true, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int t(List list, String str, Long l) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ahyo ahyoVar = (ahyo) obj;
            if (fdbq.f(ahyoVar.a, str) && (l == null || ahyoVar.b == l.longValue())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((ahyo) it.next()).c));
        }
        Iterator it2 = arrayList2.iterator();
        long jLongValue = 0;
        while (it2.hasNext()) {
            jLongValue += ((Number) it2.next()).longValue();
        }
        return (int) jLongValue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ahwk u(List list, Long l) {
        return new ahwk(t(list, azvt.c.a, l), t(list, azvt.a.a, l), t(list, azvt.b.a, l), t(list, azvt.d.a, l));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object v(long j, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.g), new ahyr(null, j), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(enzp enzpVar, UUID uuid, boolean z, fcxy fcxyVar) throws Throwable {
        ahyz ahyzVar;
        int iIntValue;
        if (fcxyVar instanceof ahyz) {
            ahyzVar = (ahyz) fcxyVar;
            int i = ahyzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahyzVar.c = i - Integer.MIN_VALUE;
            } else {
                ahyzVar = new ahyz(this, fcxyVar);
            }
        }
        Object objM = ahyzVar.a;
        Object obj = fcyl.a;
        int i2 = ahyzVar.c;
        if (i2 == 0) {
            fctl.b(objM);
            if (!z) {
                iIntValue = 5;
                return ahwi.c((ahwi) this.i.b(), enzpVar, uuid, new Integer(iIntValue), false, 20);
            }
            ahyzVar.d = enzpVar;
            ahyzVar.e = uuid;
            ahyzVar.c = 1;
            objM = m(uuid, ahyzVar);
            if (objM == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UUID uuid2 = ahyzVar.e;
            enzp enzpVar2 = ahyzVar.d;
            fctl.b(objM);
            uuid = uuid2;
            enzpVar = enzpVar2;
        }
        iIntValue = ((Number) objM).intValue();
        return ahwi.c((ahwi) this.i.b(), enzpVar, uuid, new Integer(iIntValue), false, 20);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x(enzp enzpVar, UUID uuid) {
        ahwi.d((ahwi) this.i.b(), enzpVar, 3, uuid, null, 0, 56);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void y(int i, enze enzeVar) {
        ahwi.d((ahwi) this.i.b(), enzp.REQUEST_RESTORE_AFTER_APP_UPDATE, i, null, enzeVar, 0, 44);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ahwe
    public final int a() {
        return 5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0021 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (j(r2, r8, r0) != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        if (j(r7, r8, r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [ahzi] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r7v6, types: [fctx, java.lang.Object] */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(UUID uuid, aiaf aiafVar, fcxy fcxyVar) throws Throwable {
        ahyb ahybVar;
        UUID uuid2;
        feav feavVar;
        if (fcxyVar instanceof ahyb) {
            ahybVar = (ahyb) fcxyVar;
            int i = ahybVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahybVar.d = i - Integer.MIN_VALUE;
            } else {
                ahybVar = new ahyb(this, fcxyVar);
            }
        }
        Object obj = ahybVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ahybVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (this.t.a()) {
                    feav feavVar2 = this.v;
                    ahybVar.a = uuid;
                    ahybVar.e = aiafVar;
                    ahybVar.f = (feaz) feavVar2;
                    ahybVar.d = 1;
                    if (feavVar2.b(ahybVar) != fcylVar) {
                        uuid2 = uuid;
                        feavVar = feavVar2;
                        ahybVar.a = feavVar;
                        ahybVar.e = null;
                        ahybVar.f = null;
                        ahybVar.d = 2;
                    }
                } else {
                    ahybVar.d = 3;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return fctx.a;
                }
                feavVar = (feav) ahybVar.a;
                fctl.b(obj);
                feavVar.d();
                uuid = fctx.a;
                return uuid;
            }
            feavVar = ahybVar.f;
            aiafVar = ahybVar.e;
            uuid2 = (UUID) ahybVar.a;
            fctl.b(obj);
            ahybVar.a = feavVar;
            ahybVar.e = null;
            ahybVar.f = null;
            ahybVar.d = 2;
        } catch (Throwable th) {
            uuid.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahye ahyeVar;
        eieu eieuVarA;
        fdcg fdcgVar;
        Throwable th;
        Closeable closeable;
        if (fcxyVar instanceof ahye) {
            ahyeVar = (ahye) fcxyVar;
            int i = ahyeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahyeVar.d = i - Integer.MIN_VALUE;
            } else {
                ahyeVar = new ahye(this, fcxyVar);
            }
        }
        Object obj = ahyeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ahyeVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            eieuVarA = eiiy.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#doAttachmentRestore");
            try {
                fdcgVar = new fdcg();
                enzp enzpVar = enzp.DO_ATTACHMENTS_RESTORE;
                ahyeVar.a = uuid;
                ahyeVar.f = eieuVarA;
                ahyeVar.e = fdcgVar;
                ahyeVar.d = 1;
                if (r(this, enzpVar, uuid, ahyeVar) == fcylVar) {
                }
                return fcylVar;
            } catch (Throwable th2) {
                eieu eieuVar = eieuVarA;
                th = th2;
                closeable = eieuVar;
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) ahyeVar.a;
            try {
                fctl.b(obj);
                long j = ((fdhi) obj).c;
                fczl.a(closeable, null);
                return fctx.a;
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(closeable, th);
                    throw th4;
                }
            }
        }
        fdcg fdcgVar2 = ahyeVar.e;
        eieu eieuVar2 = ahyeVar.f;
        UUID uuid2 = (UUID) ahyeVar.a;
        try {
            fctl.b(obj);
            eieuVarA = eieuVar2;
            fdcgVar = fdcgVar2;
            uuid = uuid2;
        } catch (Throwable th5) {
            th = th5;
            closeable = eieuVar2;
            throw th;
        }
        fcyh fcyhVarA = eicg.a(this.g);
        ahyg ahygVar = new ahyg(null, this, uuid, fdcgVar);
        ahyeVar.a = eieuVarA;
        ahyeVar.f = null;
        ahyeVar.e = null;
        ahyeVar.d = 2;
        Object objA = fdin.a(fcyhVarA, ahygVar, ahyeVar);
        if (objA != fcylVar) {
            eieu eieuVar3 = eieuVarA;
            obj = objA;
            closeable = eieuVar3;
            long j2 = ((fdhi) obj).c;
            fczl.a(closeable, null);
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0045 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.Closeable] */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahyh ahyhVar;
        eieu eieuVarA;
        Object objR;
        UUID uuid2;
        if (fcxyVar instanceof ahyh) {
            ahyhVar = (ahyh) fcxyVar;
            int i = ahyhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahyhVar.d = i - Integer.MIN_VALUE;
            } else {
                ahyhVar = new ahyh(this, fcxyVar);
            }
        }
        Object obj = ahyhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ahyhVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eieuVarA = eiiy.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#doBugleDbRestore");
                try {
                    enzp enzpVar = enzp.DO_BUGLE_DATABASE_RESTORE;
                    ahyhVar.a = uuid;
                    ahyhVar.e = eieuVarA;
                    ahyhVar.d = 1;
                    objR = r(this, enzpVar, uuid, ahyhVar);
                    uuid2 = uuid;
                    if (objR == fcylVar) {
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    eieu eieuVar = eieuVarA;
                    th = th;
                    uuid = eieuVar;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(uuid, th);
                        throw th2;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Closeable closeable = (Closeable) ahyhVar.a;
                fctl.b(obj);
                uuid = closeable;
                long j = ((fdhi) obj).c;
                fczl.a(uuid, null);
                return fctx.a;
            }
            eieu eieuVar2 = ahyhVar.e;
            UUID uuid3 = (UUID) ahyhVar.a;
            fctl.b(obj);
            eieuVarA = eieuVar2;
            uuid2 = uuid3;
            objR = obj;
            fcyh fcyhVarA = eicg.a(this.g);
            ahyk ahykVar = new ahyk(null, this, uuid2);
            ahyhVar.a = eieuVarA;
            ahyhVar.e = null;
            ahyhVar.d = 2;
            Object objA = fdin.a(fcyhVarA, ahykVar, ahyhVar);
            if (objA != fcylVar) {
                eieu eieuVar3 = eieuVarA;
                obj = objA;
                uuid = eieuVar3;
                long j2 = ((fdhi) obj).c;
                fczl.a(uuid, null);
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(UUID uuid, aiaf aiafVar, fcxy fcxyVar) throws Throwable {
        ahyl ahylVar;
        UUID uuid2 = uuid;
        if (fcxyVar instanceof ahyl) {
            ahylVar = (ahyl) fcxyVar;
            int i = ahylVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahylVar.c = i - Integer.MIN_VALUE;
            } else {
                ahylVar = new ahyl(this, fcxyVar);
            }
        }
        Object objA = ahylVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahylVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ayrq ayrqVar = ayrq.a;
            ahym ahymVar = new ahym(this, uuid2, aiafVar, null);
            ahylVar.d = uuid2;
            ahylVar.c = 1;
            objA = ayrqVar.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#doCompleteRestore", ahymVar, ahylVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uuid2 = ahylVar.d;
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
        ahyw ahywVar;
        UUID uuid2;
        aiba aibaVar2;
        if (fcxyVar instanceof ahyw) {
            ahywVar = (ahyw) fcxyVar;
            int i = ahywVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahywVar.c = i - Integer.MIN_VALUE;
            } else {
                ahywVar = new ahyw(this, fcxyVar);
            }
        }
        Object objA = ahywVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahywVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ayrq ayrqVar = ayrq.a;
            ahyx ahyxVar = new ahyx(this, uuid, aibaVar, null);
            ahywVar.d = uuid;
            ahywVar.e = aibaVar;
            ahywVar.c = 1;
            objA = ayrqVar.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#initializeRestore", ahyxVar, ahywVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            uuid2 = uuid;
            aibaVar2 = aibaVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aiba aibaVar3 = ahywVar.e;
            UUID uuid3 = ahywVar.d;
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
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x0028 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(UUID uuid, File file, szf szfVar, fcxy fcxyVar) throws Throwable {
        ahza ahzaVar;
        Throwable th;
        eieu eieuVar;
        File file2;
        szf szfVar2;
        eieu eieuVar2;
        UUID uuid2;
        UUID uuid3;
        Duration duration;
        if (fcxyVar instanceof ahza) {
            ahzaVar = (ahza) fcxyVar;
            int i = ahzaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahzaVar.e = i - Integer.MIN_VALUE;
            } else {
                ahzaVar = new ahza(this, fcxyVar);
            }
        }
        ahza ahzaVar2 = ahzaVar;
        Object objR = ahzaVar2.c;
        fcyl fcylVar = fcyl.a;
        ?? r3 = ahzaVar2.e;
        try {
        } catch (Throwable th2) {
            th = th2;
            eieuVar = r3;
        }
        try {
            if (r3 == 0) {
                fctl.b(objR);
                eieu eieuVarA = eiiy.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#requestAttachmentRestore");
                enzp enzpVar = enzp.REQUEST_ATTACHMENTS_RESTORE;
                ahzaVar2.f = uuid;
                ahzaVar2.a = file;
                ahzaVar2.b = szfVar;
                ahzaVar2.g = eieuVarA;
                ahzaVar2.e = 1;
                objR = r(this, enzpVar, uuid, ahzaVar2);
                if (objR != fcylVar) {
                    file2 = file;
                    szfVar2 = szfVar;
                    eieuVar2 = eieuVarA;
                    uuid2 = uuid;
                }
                return fcylVar;
            }
            if (r3 != 1) {
                if (r3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Duration duration2 = (Duration) ahzaVar2.b;
                Closeable closeable = (Closeable) ahzaVar2.a;
                UUID uuid4 = ahzaVar2.f;
                fctl.b(objR);
                duration = duration2;
                uuid3 = uuid4;
                r3 = closeable;
                ahwi.b((ahwi) this.i.b(), enzp.REQUEST_ATTACHMENTS_RESTORE, uuid3, duration, null, 504);
                fczl.a(r3, null);
                return fctx.a;
            }
            eieu eieuVar3 = ahzaVar2.g;
            szf szfVar3 = (szf) ahzaVar2.b;
            file2 = (File) ahzaVar2.a;
            UUID uuid5 = ahzaVar2.f;
            fctl.b(objR);
            eieuVar2 = eieuVar3;
            uuid2 = uuid5;
            szfVar2 = szfVar3;
            Duration duration3 = (Duration) objR;
            fcyh fcyhVarA = eicg.a(this.g);
            ahzb ahzbVar = new ahzb(null, this, uuid2, file2, szfVar2);
            ahzaVar2.f = uuid2;
            ahzaVar2.a = eieuVar2;
            ahzaVar2.b = duration3;
            ahzaVar2.g = null;
            ahzaVar2.e = 2;
            if (fdin.a(fcyhVarA, ahzbVar, ahzaVar2) != fcylVar) {
                uuid3 = uuid2;
                r3 = eieuVar2;
                duration = duration3;
                ahwi.b((ahwi) this.i.b(), enzp.REQUEST_ATTACHMENTS_RESTORE, uuid3, duration, null, 504);
                fczl.a(r3, null);
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
            eieuVar = eieuVar2;
            try {
                throw th;
            } catch (Throwable th4) {
                fczl.a(eieuVar, th);
                throw th4;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0021 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
    
        if (o(r2, r8, r9, r0) != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        if (o(r7, r8, r9, r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [ahzi] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.UUID] */
    /* JADX WARN: Type inference failed for: r7v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r7v6, types: [fctx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(UUID uuid, File file, szu szuVar, fcxy fcxyVar) throws Throwable {
        ahzc ahzcVar;
        UUID uuid2;
        feav feavVar;
        File file2;
        if (fcxyVar instanceof ahzc) {
            ahzcVar = (ahzc) fcxyVar;
            int i = ahzcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahzcVar.e = i - Integer.MIN_VALUE;
            } else {
                ahzcVar = new ahzc(this, fcxyVar);
            }
        }
        Object obj = ahzcVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = ahzcVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (this.t.a()) {
                    feav feavVar2 = this.v;
                    ahzcVar.a = uuid;
                    ahzcVar.b = file;
                    ahzcVar.f = szuVar;
                    ahzcVar.g = (feaz) feavVar2;
                    ahzcVar.e = 1;
                    if (feavVar2.b(ahzcVar) != fcylVar) {
                        uuid2 = uuid;
                        feavVar = feavVar2;
                        file2 = file;
                        ahzcVar.a = feavVar;
                        ahzcVar.b = null;
                        ahzcVar.f = null;
                        ahzcVar.g = null;
                        ahzcVar.e = 2;
                    }
                } else {
                    ahzcVar.e = 3;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return fctx.a;
                }
                feavVar = (feav) ahzcVar.a;
                fctl.b(obj);
                feavVar.d();
                uuid = fctx.a;
                return uuid;
            }
            feavVar = ahzcVar.g;
            szuVar = ahzcVar.f;
            ?? r8 = ahzcVar.b;
            uuid2 = (UUID) ahzcVar.a;
            fctl.b(obj);
            file2 = r8;
            ahzcVar.a = feavVar;
            ahzcVar.b = null;
            ahzcVar.f = null;
            ahzcVar.g = null;
            ahzcVar.e = 2;
        } catch (Throwable th) {
            uuid.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[Catch: all -> 0x0055, TryCatch #1 {all -> 0x0055, blocks: (B:13:0x0036, B:35:0x009f, B:37:0x00a5, B:39:0x00b1, B:40:0x00be, B:43:0x00d5, B:19:0x0050, B:24:0x0061, B:26:0x006f, B:29:0x007f, B:31:0x008c, B:34:0x009b), top: B:63:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:46:0x00f3, B:48:0x00fb, B:49:0x0115), top: B:61:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0115 A[Catch: all -> 0x0152, TRY_LEAVE, TryCatch #0 {all -> 0x0152, blocks: (B:46:0x00f3, B:48:0x00fb, B:49:0x0115), top: B:61:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ef -> B:15:0x003a). Please report as a decompilation issue!!! */
    @Override // defpackage.ahwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(List list, fcxy fcxyVar) throws Throwable {
        ahzg ahzgVar;
        Throwable th;
        Iterator it;
        eieu eieuVar;
        Iterator it2;
        UUID uuid;
        aiaa aiaaVar;
        Object objB;
        eieu eieuVar2;
        if (fcxyVar instanceof ahzg) {
            ahzgVar = (ahzg) fcxyVar;
            int i = ahzgVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahzgVar.f = i - Integer.MIN_VALUE;
            } else {
                ahzgVar = new ahzg(this, fcxyVar);
            }
        }
        Object obj = ahzgVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = ahzgVar.f;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eieu eieuVarA = eiiy.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#requestRestoreAfterAppUpdate");
                if (!((apve) this.h.b()).a()) {
                    this.o.g("requireAppUpdateForD2DRestore flag is false, skipping restore after app update");
                    y(5, null);
                    fctx fctxVar = fctx.a;
                    fczl.a(eieuVarA, null);
                    return fctxVar;
                }
                ahzu ahzuVar = this.o;
                ahzuVar.g("Requesting restore after app update");
                if (list.isEmpty()) {
                    ahzuVar.g("No session ids passed in for restore after app update");
                    y(3, null);
                    fctx fctxVar2 = fctx.a;
                    fczl.a(eieuVarA, null);
                    return fctxVar2;
                }
                it = list.iterator();
                eieuVar2 = eieuVarA;
                while (it.hasNext()) {
                }
                fczl.a(eieuVar2, null);
                return fctx.a;
            }
            if (i2 == 1) {
                aiaaVar = (aiaa) ahzgVar.c;
                uuid = ahzgVar.g;
                Object obj2 = ahzgVar.b;
                Object obj3 = ahzgVar.a;
                fctl.b(obj);
                it2 = obj2;
                eieuVar = obj3;
                Duration duration = (Duration) obj;
                ahya ahyaVar = (ahya) this.r.b();
                ahzgVar.a = eieuVar;
                ahzgVar.b = it2;
                ahzgVar.g = uuid;
                ahzgVar.c = duration;
                ahzgVar.f = 2;
                objB = ahyaVar.b(uuid, aiaaVar, ahzgVar);
                if (objB != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Duration duration2 = (Duration) ahzgVar.c;
            uuid = ahzgVar.g;
            Object obj4 = ahzgVar.b;
            Object obj5 = ahzgVar.a;
            fctl.b(obj);
            Duration duration3 = duration2;
            Iterator it3 = obj4;
            eieu eieuVar3 = obj5;
            UUID uuid2 = uuid;
            eieu eieuVar4 = eieuVar3;
            try {
                if (((Boolean) obj).booleanValue()) {
                    fcsu fcsuVar = this.c;
                    ((aibb) fcsuVar.b()).c(uuid2, 5);
                    ((aibb) fcsuVar.b()).b(uuid2, 5);
                    ((aibb) fcsuVar.b()).e(uuid2);
                    ((aibb) fcsuVar.b()).d(uuid2, aiaf.COMPLETE_SUCCESS);
                    ahwi.b((ahwi) this.i.b(), enzp.REQUEST_RESTORE_AFTER_APP_UPDATE, uuid2, duration3, null, 504);
                } else {
                    enzd enzdVar = (enzd) enze.a.createBuilder();
                    enzdVar.getClass();
                    emna.b(enzc.BACKUP_SCHEMA_OUT_OF_DATE, enzdVar);
                    y(8, emna.a(enzdVar));
                }
                eieuVar2 = eieuVar4;
                it = it3;
                while (it.hasNext()) {
                    ahto ahtoVar = (ahto) it.next();
                    uuid = ahtoVar.a;
                    aiaaVar = ahtoVar.f;
                    if (aiaaVar != null) {
                        enzp enzpVar = enzp.REQUEST_RESTORE_AFTER_APP_UPDATE;
                        ahzgVar.a = eieuVar2;
                        ahzgVar.b = it;
                        ahzgVar.g = uuid;
                        ahzgVar.c = aiaaVar;
                        ahzgVar.f = 1;
                        Object objR = r(this, enzpVar, uuid, ahzgVar);
                        if (objR != fcylVar) {
                            it2 = it;
                            obj = objR;
                            eieuVar = eieuVar2;
                            Duration duration4 = (Duration) obj;
                            ahya ahyaVar2 = (ahya) this.r.b();
                            ahzgVar.a = eieuVar;
                            ahzgVar.b = it2;
                            ahzgVar.g = uuid;
                            ahzgVar.c = duration4;
                            ahzgVar.f = 2;
                            objB = ahyaVar2.b(uuid, aiaaVar, ahzgVar);
                            if (objB != fcylVar) {
                                duration3 = duration4;
                                obj = objB;
                                it3 = it2;
                                eieuVar3 = eieuVar;
                                UUID uuid22 = uuid;
                                eieu eieuVar42 = eieuVar3;
                                if (((Boolean) obj).booleanValue()) {
                                }
                                eieuVar2 = eieuVar42;
                                it = it3;
                                while (it.hasNext()) {
                                }
                            }
                        }
                        return fcylVar;
                    }
                    this.o.i("Could not find backup database metadata for session id: workflowVersion: [%s] sessionId: [%s]", new Integer(5), uuid);
                }
                fczl.a(eieuVar2, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar42, th);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:53:0x010f, B:55:0x0113, B:60:0x011d, B:61:0x012b, B:66:0x0154, B:71:0x018b, B:62:0x013e, B:63:0x0150, B:28:0x007a, B:47:0x00d3, B:49:0x00ed, B:32:0x008b), top: B:82:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0113 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:53:0x010f, B:55:0x0113, B:60:0x011d, B:61:0x012b, B:66:0x0154, B:71:0x018b, B:62:0x013e, B:63:0x0150, B:28:0x007a, B:47:0x00d3, B:49:0x00ed, B:32:0x008b), top: B:82:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013e A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:53:0x010f, B:55:0x0113, B:60:0x011d, B:61:0x012b, B:66:0x0154, B:71:0x018b, B:62:0x013e, B:63:0x0150, B:28:0x007a, B:47:0x00d3, B:49:0x00ed, B:32:0x008b), top: B:82:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0151 A[PHI: r0 r2 r5 r6 r9 r12
      0x0151: PHI (r0v10 j$.time.Duration) = (r0v8 j$.time.Duration), (r0v19 j$.time.Duration) binds: [B:48:0x00eb, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r2v12 fdci) = (r2v10 fdci), (r2v23 fdci) binds: [B:48:0x00eb, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r5v8 java.io.Closeable) = (r5v7 java.io.Closeable), (r5v9 java.io.Closeable) binds: [B:48:0x00eb, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r6v1 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:48:0x00eb, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r9v3 aiaf) = (r9v2 aiaf), (r9v4 aiaf) binds: [B:48:0x00eb, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r12v6 java.util.UUID) = (r12v5 java.util.UUID), (r12v9 java.util.UUID) binds: [B:48:0x00eb, B:61:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0154 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:53:0x010f, B:55:0x0113, B:60:0x011d, B:61:0x012b, B:66:0x0154, B:71:0x018b, B:62:0x013e, B:63:0x0150, B:28:0x007a, B:47:0x00d3, B:49:0x00ed, B:32:0x008b), top: B:82:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018b A[Catch: all -> 0x0090, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:53:0x010f, B:55:0x0113, B:60:0x011d, B:61:0x012b, B:66:0x0154, B:71:0x018b, B:62:0x013e, B:63:0x0150, B:28:0x007a, B:47:0x00d3, B:49:0x00ed, B:32:0x008b), top: B:82:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(UUID uuid, aiaf aiafVar, fcxy fcxyVar) throws Throwable {
        ahyc ahycVar;
        Throwable th;
        Closeable closeable;
        Closeable closeableA;
        aiaf aiafVar2;
        UUID uuid2;
        aiaf aiafVar3;
        Closeable closeable2;
        aiaf aiafVar4;
        Duration duration;
        fdci fdciVar;
        Duration duration2;
        fdci fdciVar2;
        UUID uuid3;
        ahto ahtoVar;
        if (fcxyVar instanceof ahyc) {
            ahycVar = (ahyc) fcxyVar;
            int i = ahycVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahycVar.e = i - Integer.MIN_VALUE;
            } else {
                ahycVar = new ahyc(this, fcxyVar);
            }
        }
        Object obj = ahycVar.c;
        fcyl fcylVar = fcyl.a;
        ?? r5 = ahycVar.e;
        try {
            if (r5 == 0) {
                fctl.b(obj);
                closeableA = eiiy.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#completeRestore");
                try {
                    if (ahuj.a(aiafVar)) {
                        enzp enzpVar = enzp.COMPLETE_FROM_STALLED_RESTORE;
                        ahycVar.f = uuid;
                        aiafVar2 = aiafVar;
                        ahycVar.a = aiafVar2;
                        ahycVar.b = closeableA;
                        ahycVar.e = 1;
                        if (r(this, enzpVar, uuid, ahycVar) == fcylVar) {
                            return fcylVar;
                        }
                    } else {
                        aiafVar2 = aiafVar;
                    }
                    aiaf aiafVar5 = aiafVar2;
                    uuid2 = uuid;
                    aiafVar3 = aiafVar5;
                } catch (Throwable th2) {
                    th = th2;
                    closeable = closeableA;
                    th = th;
                    throw th;
                }
            } else {
                if (r5 != 1) {
                    if (r5 == 2) {
                        closeable2 = (Closeable) ahycVar.b;
                        aiafVar3 = (aiaf) ahycVar.a;
                        UUID uuid4 = ahycVar.f;
                        fctl.b(obj);
                        uuid2 = uuid4;
                        aiafVar4 = aiafVar3;
                        duration = (Duration) obj;
                        fdciVar = new fdci();
                        fdciVar.a = enzc.UNKNOWN;
                        if (((apve) this.h.b()).a()) {
                            UUID uuid5 = uuid2;
                            if (!z) {
                            }
                        } else {
                            ahwd ahwdVar = (ahwd) this.b.b();
                            ahycVar.f = uuid2;
                            ahycVar.a = aiafVar4;
                            ahycVar.b = closeable2;
                            ahycVar.g = duration;
                            ahycVar.h = fdciVar;
                            ahycVar.e = 3;
                            Object objO = ahwdVar.o(uuid2, ahycVar);
                            if (objO != fcylVar) {
                                duration2 = duration;
                                fdciVar2 = fdciVar;
                                obj = objO;
                                ahtoVar = (ahto) obj;
                                if (ahtoVar != null) {
                                }
                            }
                        }
                        return fcylVar;
                    }
                    if (r5 != 3) {
                        if (r5 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        duration = (Duration) ahycVar.b;
                        closeable = (Closeable) ahycVar.a;
                        UUID uuid6 = ahycVar.f;
                        try {
                            fctl.b(obj);
                            uuid3 = uuid6;
                            ahwi.b((ahwi) this.i.b(), enzp.COMPLETE_RESTORE, uuid3, duration, null, 504);
                            closeable2 = closeable;
                            fczl.a(closeable2, null);
                            return fctx.a;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                fczl.a(closeable, th);
                                throw th4;
                            }
                        }
                    }
                    fdciVar2 = ahycVar.h;
                    Duration duration3 = ahycVar.g;
                    Closeable closeable3 = (Closeable) ahycVar.b;
                    aiafVar4 = (aiaf) ahycVar.a;
                    uuid2 = ahycVar.f;
                    try {
                        fctl.b(obj);
                        duration2 = duration3;
                        closeable2 = closeable3;
                        ahtoVar = (ahto) obj;
                        if (ahtoVar != null) {
                            x(enzp.COMPLETE_RESTORE, uuid2);
                            throw new IllegalStateException(a.h(uuid2, "No restore execution found for [", "]"));
                        }
                        z = ahtoVar.c == aiaf.WAITING_ON_APP_UPDATE;
                        if (z) {
                            fdciVar2.a = ((ahya) this.r.b()).a(ahtoVar, 5);
                        }
                        this.o.j("App update is required: %s: workflowVersion: [%s] sessionId: [%s]", Boolean.valueOf(z), new Integer(5), uuid2);
                        fdciVar = fdciVar2;
                        duration = duration2;
                        UUID uuid52 = uuid2;
                        if (!z) {
                            ahwi ahwiVar = (ahwi) this.i.b();
                            enzp enzpVar2 = enzp.COMPLETE_RESTORE;
                            enzd enzdVar = (enzd) enze.a.createBuilder();
                            enzdVar.getClass();
                            emna.b((enzc) fdciVar.a, enzdVar);
                            ahwi.d(ahwiVar, enzpVar2, 4, uuid52, emna.a(enzdVar), 0, 40);
                            fczl.a(closeable2, null);
                            return fctx.a;
                        }
                        fcyh fcyhVarA = eicg.a(this.g);
                        ahyd ahydVar = new ahyd(null, this, uuid52, aiafVar4);
                        ahycVar.f = uuid52;
                        ahycVar.a = closeable2;
                        ahycVar.b = duration;
                        ahycVar.g = null;
                        ahycVar.h = null;
                        ahycVar.e = 4;
                        if (fdin.a(fcyhVarA, ahydVar, ahycVar) != fcylVar) {
                            closeable = closeable2;
                            uuid3 = uuid52;
                            ahwi.b((ahwi) this.i.b(), enzp.COMPLETE_RESTORE, uuid3, duration, null, 504);
                            closeable2 = closeable;
                            fczl.a(closeable2, null);
                            return fctx.a;
                        }
                        return fcylVar;
                    } catch (Throwable th5) {
                        th = th5;
                        closeable = closeable3;
                        throw th;
                    }
                }
                Closeable closeable4 = (Closeable) ahycVar.b;
                aiafVar3 = (aiaf) ahycVar.a;
                uuid2 = ahycVar.f;
                fctl.b(obj);
                closeableA = closeable4;
            }
            enzp enzpVar3 = enzp.COMPLETE_RESTORE;
            ahycVar.f = uuid2;
            ahycVar.a = aiafVar3;
            ahycVar.b = closeableA;
            ahycVar.e = 2;
            Object objR = r(this, enzpVar3, uuid2, ahycVar);
            if (objR != fcylVar) {
                closeable2 = closeableA;
                obj = objR;
                aiafVar4 = aiafVar3;
                duration = (Duration) obj;
                fdciVar = new fdci();
                fdciVar.a = enzc.UNKNOWN;
                if (((apve) this.h.b()).a()) {
                }
            }
            return fcylVar;
        } catch (Throwable th6) {
            th = th6;
            closeable = r5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahyp ahypVar;
        String str;
        if (fcxyVar instanceof ahyp) {
            ahypVar = (ahyp) fcxyVar;
            int i = ahypVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahypVar.c = i - Integer.MIN_VALUE;
            } else {
                ahypVar = new ahyp(this, fcxyVar);
            }
        }
        Object objN = ahypVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahypVar.c;
        if (i2 == 0) {
            fctl.b(objN);
            ahwd ahwdVar = (ahwd) this.b.b();
            ahypVar.d = uuid;
            ahypVar.c = 1;
            objN = ahwdVar.n(uuid, ahypVar);
            if (objN == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uuid = ahypVar.d;
            fctl.b(objN);
        }
        aiad aiadVar = (aiad) objN;
        if (aiadVar != null && (str = aiadVar.e) != null) {
            return new File(str);
        }
        IllegalStateException illegalStateException = new IllegalStateException(a.h(uuid, "No ActiveRestoreExecution found for sessionId [", "]"));
        x(enzp.DO_BUGLE_DATABASE_RESTORE, uuid);
        throw illegalStateException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahyq ahyqVar;
        if (fcxyVar instanceof ahyq) {
            ahyqVar = (ahyq) fcxyVar;
            int i = ahyqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahyqVar.c = i - Integer.MIN_VALUE;
            } else {
                ahyqVar = new ahyq(this, fcxyVar);
            }
        }
        Object objO = ahyqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahyqVar.c;
        if (i2 == 0) {
            fctl.b(objO);
            ahwd ahwdVar = (ahwd) this.b.b();
            ahyqVar.c = 1;
            objO = ahwdVar.o(uuid, ahyqVar);
            if (objO == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objO);
        }
        objO.getClass();
        aiaa aiaaVar = ((ahto) objO).f;
        if (aiaaVar != null) {
            return new Long(aiaaVar.c);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(UUID uuid, fcxy fcxyVar) throws Throwable {
        ahyv ahyvVar;
        if (fcxyVar instanceof ahyv) {
            ahyvVar = (ahyv) fcxyVar;
            int i = ahyvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahyvVar.c = i - Integer.MIN_VALUE;
            } else {
                ahyvVar = new ahyv(this, fcxyVar);
            }
        }
        Object objA = ahyvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahyvVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ahtt ahttVar = (ahtt) this.l.b();
            ahyvVar.c = 1;
            objA = ahttVar.a(uuid, ahyvVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return new Integer(true != ((Boolean) objA).booleanValue() ? 5 : 6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r27v0, resolved type: java.lang.Long */
    /* JADX DEBUG: Multi-variable search result rejected for r27v1, resolved type: java.lang.Long */
    /* JADX DEBUG: Multi-variable search result rejected for r27v2, resolved type: java.lang.Long */
    /* JADX DEBUG: Multi-variable search result rejected for r27v3, resolved type: java.lang.Long */
    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:7))(0)|8|(5:(1:(1:(1:(9:14|97|15|16|95|65|66|89|90)(2:20|21))(6:22|93|23|24|52|(3:54|89|90)(10:55|(3:58|59|56)|115|60|111|61|113|62|(6:64|95|65|66|89|90)|78)))(9:28|103|29|30|31|109|50|(2:52|(0)(0))|78))(4:34|91|35|36)|39|88|89|90)(11:40|99|41|42|105|43|44|107|45|(1:47)|78)|101|48|49|31|109|50|(0)|78|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x023a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x023b, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x023e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x023f, code lost:
    
        r2 = null;
        r15 = r1;
        r14 = null;
        r30 = r11;
        r11 = r6;
        r12 = r8;
        r8 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012d A[Catch: Exception -> 0x023a, PHI: r0 r6 r8 r11 r12 r13 r20
      0x012d: PHI (r0v20 java.lang.Object) = (r0v15 java.lang.Object), (r0v1 java.lang.Object) binds: [B:51:0x012b, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r6v12 long) = (r6v7 long), (r6v22 long) binds: [B:51:0x012b, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r8v12 int) = (r8v7 int), (r8v24 int) binds: [B:51:0x012b, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r11v11 java.util.UUID) = (r11v6 java.util.UUID), (r11v21 java.util.UUID) binds: [B:51:0x012b, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r12v9 int) = (r12v4 int), (r12v20 int) binds: [B:51:0x012b, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r13v9 ahzi) = (r13v4 ahzi), (r13v20 ahzi) binds: [B:51:0x012b, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r20v1 long) = (r20v0 long), (r20v3 long) binds: [B:51:0x012b, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE], TryCatch #9 {Exception -> 0x023a, blocks: (B:52:0x012d, B:55:0x014f, B:56:0x01a4, B:58:0x01aa, B:50:0x0114), top: B:109:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014f A[Catch: Exception -> 0x023a, TryCatch #9 {Exception -> 0x023a, blocks: (B:52:0x012d, B:55:0x014f, B:56:0x01a4, B:58:0x01aa, B:50:0x0114), top: B:109:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(ahzi ahziVar, UUID uuid, long j, fcxy fcxyVar) throws Throwable {
        ahyy ahyyVar;
        UUID uuid2;
        long j2;
        ahwj ahwjVar;
        ahzi ahziVar2;
        UUID uuid3;
        long j3;
        int iIntValue;
        int i;
        int i2;
        long j4;
        int iIntValue2;
        int i3;
        int iIntValue3;
        ahwj ahwjVar2;
        long j5;
        long j6;
        long j7;
        int i4;
        ahwj ahwjVar3;
        int i5;
        int i6;
        UUID uuid4;
        int i7;
        ahwj ahwjVar4;
        Long l;
        long j8;
        if (fcxyVar instanceof ahyy) {
            ahyyVar = (ahyy) fcxyVar;
            int i8 = ahyyVar.g;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                ahyyVar.g = i8 - Integer.MIN_VALUE;
            } else {
                ahyyVar = new ahyy(this, fcxyVar);
            }
        }
        Object objV = ahyyVar.e;
        fcyl fcylVar = fcyl.a;
        int i9 = ahyyVar.g;
        if (i9 == 0) {
            fctl.b(objV);
            try {
                ahyyVar.h = ahziVar;
                uuid2 = uuid;
            } catch (Exception e) {
                e = e;
                uuid2 = uuid;
            }
            try {
                ahyyVar.i = uuid2;
                j2 = j;
            } catch (Exception e2) {
                e = e2;
                j2 = j;
                ahwjVar = null;
                ahziVar2 = ahziVar;
                uuid3 = uuid2;
                j3 = j2;
                iIntValue = 0;
                i = 0;
                i2 = 0;
                ahwjVar2 = ahwjVar;
                ahziVar2.o.n(e, "Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
                l = ahwjVar;
                i6 = iIntValue;
                uuid4 = uuid3;
                i7 = i;
                ahwjVar4 = ahwjVar2;
                i5 = i2;
                ahwi ahwiVar = (ahwi) ahziVar2.i.b();
                enzp enzpVar = enzp.DO_BUGLE_DATABASE_RESTORE;
                Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                durationOfSeconds.getClass();
                ahwi.a(ahwiVar, enzpVar, uuid4, i7, 0, i6, i5, null, durationOfSeconds, null, ahwjVar4, l, 328);
                return fctx.a;
            }
            try {
                ahyyVar.a = j2;
                ahyyVar.b = 0;
                ahyyVar.c = 0;
                ahyyVar.d = 0;
                ahyyVar.g = 1;
                objV = ahziVar.v(2L, ahyyVar);
                if (objV != fcylVar) {
                    ahziVar2 = ahziVar;
                    j4 = j2;
                    iIntValue2 = 0;
                    i3 = 0;
                    iIntValue3 = 0;
                }
                return fcylVar;
            } catch (Exception e3) {
                e = e3;
                ahwjVar = null;
                ahziVar2 = ahziVar;
                uuid3 = uuid2;
                j3 = j2;
                iIntValue = 0;
                i = 0;
                i2 = 0;
                ahwjVar2 = ahwjVar;
                ahziVar2.o.n(e, "Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
                l = ahwjVar;
                i6 = iIntValue;
                uuid4 = uuid3;
                i7 = i;
                ahwjVar4 = ahwjVar2;
                i5 = i2;
                ahwi ahwiVar2 = (ahwi) ahziVar2.i.b();
                enzp enzpVar2 = enzp.DO_BUGLE_DATABASE_RESTORE;
                Duration durationOfSeconds2 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                durationOfSeconds2.getClass();
                ahwi.a(ahwiVar2, enzpVar2, uuid4, i7, 0, i6, i5, null, durationOfSeconds2, null, ahwjVar4, l, 328);
                return fctx.a;
            }
        }
        if (i9 == 1) {
            iIntValue2 = ahyyVar.d;
            int i10 = ahyyVar.c;
            int i11 = ahyyVar.b;
            j4 = ahyyVar.a;
            UUID uuid5 = ahyyVar.i;
            ahziVar2 = ahyyVar.h;
            try {
                fctl.b(objV);
                i3 = i10;
                uuid2 = uuid5;
                iIntValue3 = i11;
            } catch (Exception e4) {
                e = e4;
                i2 = iIntValue2;
                ahwjVar = null;
                ahwjVar2 = null;
                iIntValue = i10;
                j8 = j4;
                i = i11;
                uuid3 = uuid5;
            }
        } else {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = ahyyVar.d;
                    i4 = ahyyVar.c;
                    int i12 = ahyyVar.b;
                    j7 = ahyyVar.a;
                    ahwjVar3 = ahyyVar.j;
                    UUID uuid6 = ahyyVar.i;
                    ahzi ahziVar3 = ahyyVar.h;
                    try {
                        fctl.b(objV);
                        i = i12;
                        ahziVar2 = ahziVar3;
                        uuid3 = uuid6;
                        ahwjVar = null;
                        try {
                            l = (Long) objV;
                            i6 = i4;
                            ahwjVar4 = ahwjVar3;
                            uuid4 = uuid3;
                            i7 = i;
                            i5 = i2;
                            j3 = j7;
                        } catch (Exception e5) {
                            e = e5;
                            iIntValue = i4;
                            ahwjVar2 = ahwjVar3;
                            j3 = j7;
                            ahziVar2.o.n(e, "Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
                            l = ahwjVar;
                            i6 = iIntValue;
                            uuid4 = uuid3;
                            i7 = i;
                            ahwjVar4 = ahwjVar2;
                            i5 = i2;
                            ahwi ahwiVar22 = (ahwi) ahziVar2.i.b();
                            enzp enzpVar22 = enzp.DO_BUGLE_DATABASE_RESTORE;
                            Duration durationOfSeconds22 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                            durationOfSeconds22.getClass();
                            ahwi.a(ahwiVar22, enzpVar22, uuid4, i7, 0, i6, i5, null, durationOfSeconds22, null, ahwjVar4, l, 328);
                            return fctx.a;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        i = i12;
                        ahziVar2 = ahziVar3;
                        ahwjVar2 = ahwjVar3;
                        uuid3 = uuid6;
                        ahwjVar = null;
                        iIntValue = i4;
                        j3 = j7;
                        ahziVar2.o.n(e, "Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
                        l = ahwjVar;
                        i6 = iIntValue;
                        uuid4 = uuid3;
                        i7 = i;
                        ahwjVar4 = ahwjVar2;
                        i5 = i2;
                        ahwi ahwiVar222 = (ahwi) ahziVar2.i.b();
                        enzp enzpVar222 = enzp.DO_BUGLE_DATABASE_RESTORE;
                        Duration durationOfSeconds222 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                        durationOfSeconds222.getClass();
                        ahwi.a(ahwiVar222, enzpVar222, uuid4, i7, 0, i6, i5, null, durationOfSeconds222, null, ahwjVar4, l, 328);
                        return fctx.a;
                    }
                    ahwi ahwiVar2222 = (ahwi) ahziVar2.i.b();
                    enzp enzpVar2222 = enzp.DO_BUGLE_DATABASE_RESTORE;
                    Duration durationOfSeconds2222 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                    durationOfSeconds2222.getClass();
                    ahwi.a(ahwiVar2222, enzpVar2222, uuid4, i7, 0, i6, i5, null, durationOfSeconds2222, null, ahwjVar4, l, 328);
                    return fctx.a;
                }
                int i13 = ahyyVar.d;
                int i14 = ahyyVar.c;
                int i15 = ahyyVar.b;
                long j9 = ahyyVar.a;
                UUID uuid7 = ahyyVar.i;
                ahzi ahziVar4 = ahyyVar.h;
                try {
                    fctl.b(objV);
                    iIntValue = i14;
                    j6 = 2;
                    i = i15;
                    uuid3 = uuid7;
                    ahziVar2 = ahziVar4;
                    j3 = j9;
                    iIntValue2 = ((Number) objV).intValue();
                } catch (Exception e7) {
                    e = e7;
                    i2 = i13;
                    iIntValue = i14;
                    ahwjVar = null;
                    ahwjVar2 = null;
                    long j10 = j9;
                    i = i15;
                    uuid3 = uuid7;
                    ahziVar2 = ahziVar4;
                    j3 = j10;
                    ahziVar2.o.n(e, "Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
                    l = ahwjVar;
                    i6 = iIntValue;
                    uuid4 = uuid3;
                    i7 = i;
                    ahwjVar4 = ahwjVar2;
                    i5 = i2;
                    ahwi ahwiVar22222 = (ahwi) ahziVar2.i.b();
                    enzp enzpVar22222 = enzp.DO_BUGLE_DATABASE_RESTORE;
                    Duration durationOfSeconds22222 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                    durationOfSeconds22222.getClass();
                    ahwi.a(ahwiVar22222, enzpVar22222, uuid4, i7, 0, i6, i5, null, durationOfSeconds22222, null, ahwjVar4, l, 328);
                    return fctx.a;
                }
                if (((arjf) ahziVar2.q.b()).a()) {
                    i5 = iIntValue2;
                    i6 = iIntValue;
                    uuid4 = uuid3;
                    i7 = i;
                    ahwjVar4 = null;
                    l = 0;
                    ahwi ahwiVar222222 = (ahwi) ahziVar2.i.b();
                    enzp enzpVar222222 = enzp.DO_BUGLE_DATABASE_RESTORE;
                    Duration durationOfSeconds222222 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                    durationOfSeconds222222.getClass();
                    ahwi.a(ahwiVar222222, enzpVar222222, uuid4, i7, 0, i6, i5, null, durationOfSeconds222222, null, ahwjVar4, l, 328);
                    return fctx.a;
                }
                String[] strArr = bmkn.a;
                bmki bmkiVar = new bmki(bmkn.a);
                bmkiVar.A("RestoreAnytimeCompatibleRestoreWorkflowSteps:getAssetInfoCounts");
                bmjt bmjtVar = bmkn.c;
                int i16 = 1;
                bmju bmjuVar = bmjtVar.b;
                bmju bmjuVar2 = bmjtVar.e;
                bmkiVar.c(bmjuVar, bmjuVar2);
                bmkiVar.n(new dqxl("COUNT(*)", new Object[0]), "count");
                bmkiVar.w(bmjuVar, bmjuVar2);
                bmkiVar.s();
                ekgb<bmjf> ekgbVarZ = bmkiVar.b().z();
                ekgbVarZ.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(ekgbVarZ, 10));
                for (bmjf bmjfVar : ekgbVarZ) {
                    int i17 = i16;
                    bmjfVar.aA(i17, "table_name");
                    String str = bmjfVar.b;
                    str.getClass();
                    long jL = bmjfVar.l();
                    String strAz = bmjfVar.az("count");
                    strAz.getClass();
                    arrayList.add(new ahyo(str, jL, Long.parseLong(strAz)));
                    i16 = i17;
                }
                ahwjVar = null;
                try {
                    ahwk ahwkVarU = u(arrayList, null);
                    ahwk ahwkVarU2 = u(arrayList, Long.valueOf(j6));
                    ahwjVar2 = new ahwj(ahwkVarU, ahwkVarU2, new ahwk(0, 0, 0, 0), u(arrayList, -1L));
                    try {
                        ahyyVar.h = ahziVar2;
                        ahyyVar.i = uuid3;
                        ahyyVar.j = ahwjVar2;
                        ahyyVar.a = j3;
                        ahyyVar.b = i;
                        ahyyVar.c = iIntValue;
                        ahyyVar.d = iIntValue2;
                        ahyyVar.g = 4;
                        objV = ahziVar2.l(uuid3, ahyyVar);
                    } catch (Exception e8) {
                        e = e8;
                        i2 = iIntValue2;
                    }
                } catch (Exception e9) {
                    e = e9;
                    i2 = iIntValue2;
                    ahwjVar2 = ahwjVar;
                    ahziVar2.o.n(e, "Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
                    l = ahwjVar;
                    i6 = iIntValue;
                    uuid4 = uuid3;
                    i7 = i;
                    ahwjVar4 = ahwjVar2;
                    i5 = i2;
                    ahwi ahwiVar2222222 = (ahwi) ahziVar2.i.b();
                    enzp enzpVar2222222 = enzp.DO_BUGLE_DATABASE_RESTORE;
                    Duration durationOfSeconds2222222 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                    durationOfSeconds2222222.getClass();
                    ahwi.a(ahwiVar2222222, enzpVar2222222, uuid4, i7, 0, i6, i5, null, durationOfSeconds2222222, null, ahwjVar4, l, 328);
                    return fctx.a;
                }
                if (objV != fcylVar) {
                    i2 = iIntValue2;
                    j7 = j3;
                    i4 = iIntValue;
                    ahwjVar3 = ahwjVar2;
                    l = (Long) objV;
                    i6 = i4;
                    ahwjVar4 = ahwjVar3;
                    uuid4 = uuid3;
                    i7 = i;
                    i5 = i2;
                    j3 = j7;
                    ahwi ahwiVar22222222 = (ahwi) ahziVar2.i.b();
                    enzp enzpVar22222222 = enzp.DO_BUGLE_DATABASE_RESTORE;
                    Duration durationOfSeconds22222222 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
                    durationOfSeconds22222222.getClass();
                    ahwi.a(ahwiVar22222222, enzpVar22222222, uuid4, i7, 0, i6, i5, null, durationOfSeconds22222222, null, ahwjVar4, l, 328);
                    return fctx.a;
                }
                return fcylVar;
            }
            iIntValue2 = ahyyVar.d;
            int i18 = ahyyVar.c;
            int i19 = ahyyVar.b;
            long j11 = ahyyVar.a;
            uuid3 = ahyyVar.i;
            ahzi ahziVar5 = ahyyVar.h;
            try {
                fctl.b(objV);
                j5 = j11;
                i = i19;
                ahziVar2 = ahziVar5;
                iIntValue = ((Number) objV).intValue();
                j3 = j5;
                ahyyVar.h = ahziVar2;
                ahyyVar.i = uuid3;
                ahyyVar.a = j3;
                ahyyVar.b = i;
                ahyyVar.c = iIntValue;
                ahyyVar.d = iIntValue2;
                ahyyVar.g = 3;
                j6 = 2;
                objV = ahziVar2.v(-1L, ahyyVar);
                if (objV != fcylVar) {
                    iIntValue2 = ((Number) objV).intValue();
                    if (((arjf) ahziVar2.q.b()).a()) {
                    }
                }
                return fcylVar;
            } catch (Exception e10) {
                e = e10;
                i2 = iIntValue2;
                ahwjVar = null;
                ahwjVar2 = null;
                iIntValue = i18;
                j8 = j11;
                i = i19;
                ahziVar2 = ahziVar5;
            }
        }
        j3 = j8;
        ahziVar2.o.n(e, "Failed to gather metrics for doBugleDbRestore complete event. Resolving metrics to default value.");
        l = ahwjVar;
        i6 = iIntValue;
        uuid4 = uuid3;
        i7 = i;
        ahwjVar4 = ahwjVar2;
        i5 = i2;
        ahwi ahwiVar222222222 = (ahwi) ahziVar2.i.b();
        enzp enzpVar222222222 = enzp.DO_BUGLE_DATABASE_RESTORE;
        Duration durationOfSeconds222222222 = Duration.ofSeconds(fdhi.h(j3), fdhi.d(j3));
        durationOfSeconds222222222.getClass();
        ahwi.a(ahwiVar222222222, enzpVar222222222, uuid4, i7, 0, i6, i5, null, durationOfSeconds222222222, null, ahwjVar4, l, 328);
        return fctx.a;
        iIntValue3 = ((Number) objV).intValue();
        j5 = j4;
        uuid3 = uuid2;
        i = iIntValue3;
        iIntValue = i3;
        j3 = j5;
        ahyyVar.h = ahziVar2;
        ahyyVar.i = uuid3;
        ahyyVar.a = j3;
        ahyyVar.b = i;
        ahyyVar.c = iIntValue;
        ahyyVar.d = iIntValue2;
        ahyyVar.g = 3;
        j6 = 2;
        objV = ahziVar2.v(-1L, ahyyVar);
        if (objV != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x0028 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(UUID uuid, File file, szu szuVar, fcxy fcxyVar) throws Throwable {
        ahzd ahzdVar;
        Throwable th;
        eieu eieuVar;
        File file2;
        szu szuVar2;
        eieu eieuVar2;
        UUID uuid2;
        UUID uuid3;
        Duration duration;
        if (fcxyVar instanceof ahzd) {
            ahzdVar = (ahzd) fcxyVar;
            int i = ahzdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahzdVar.e = i - Integer.MIN_VALUE;
            } else {
                ahzdVar = new ahzd(this, fcxyVar);
            }
        }
        ahzd ahzdVar2 = ahzdVar;
        Object objR = ahzdVar2.c;
        fcyl fcylVar = fcyl.a;
        ?? r3 = ahzdVar2.e;
        try {
        } catch (Throwable th2) {
            th = th2;
            eieuVar = r3;
        }
        try {
            if (r3 == 0) {
                fctl.b(objR);
                eieu eieuVarA = eiiy.a("RestoreAnytimeCompatibleRestoreWorkflowSteps#requestBugleDbRestore");
                enzp enzpVar = enzp.REQUEST_BUGLE_DATABASE_RESTORE;
                ahzdVar2.f = uuid;
                ahzdVar2.a = file;
                ahzdVar2.b = szuVar;
                ahzdVar2.g = eieuVarA;
                ahzdVar2.e = 1;
                objR = r(this, enzpVar, uuid, ahzdVar2);
                if (objR != fcylVar) {
                    file2 = file;
                    szuVar2 = szuVar;
                    eieuVar2 = eieuVarA;
                    uuid2 = uuid;
                }
                return fcylVar;
            }
            if (r3 != 1) {
                if (r3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Duration duration2 = (Duration) ahzdVar2.b;
                Closeable closeable = (Closeable) ahzdVar2.a;
                UUID uuid4 = ahzdVar2.f;
                fctl.b(objR);
                duration = duration2;
                uuid3 = uuid4;
                r3 = closeable;
                ahwi.b((ahwi) this.i.b(), enzp.REQUEST_BUGLE_DATABASE_RESTORE, uuid3, duration, null, 504);
                fczl.a(r3, null);
                return fctx.a;
            }
            eieu eieuVar3 = ahzdVar2.g;
            szu szuVar3 = (szu) ahzdVar2.b;
            file2 = (File) ahzdVar2.a;
            UUID uuid5 = ahzdVar2.f;
            fctl.b(objR);
            eieuVar2 = eieuVar3;
            uuid2 = uuid5;
            szuVar2 = szuVar3;
            Duration duration3 = (Duration) objR;
            fcyh fcyhVarA = eicg.a(this.g);
            ahzf ahzfVar = new ahzf(null, this, uuid2, file2, szuVar2);
            ahzdVar2.f = uuid2;
            ahzdVar2.a = eieuVar2;
            ahzdVar2.b = duration3;
            ahzdVar2.g = null;
            ahzdVar2.e = 2;
            if (fdin.a(fcyhVarA, ahzfVar, ahzdVar2) != fcylVar) {
                uuid3 = uuid2;
                r3 = eieuVar2;
                duration = duration3;
                ahwi.b((ahwi) this.i.b(), enzp.REQUEST_BUGLE_DATABASE_RESTORE, uuid3, duration, null, 504);
                fczl.a(r3, null);
                return fctx.a;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
            eieuVar = eieuVar2;
            try {
                throw th;
            } catch (Throwable th4) {
                fczl.a(eieuVar, th);
                throw th4;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(File file, UUID uuid, fcxy fcxyVar) throws Throwable {
        ahzh ahzhVar;
        int i;
        if (fcxyVar instanceof ahzh) {
            ahzhVar = (ahzh) fcxyVar;
            int i2 = ahzhVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ahzhVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ahzhVar = new ahzh(this, fcxyVar);
            }
        }
        Object obj = ahzhVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ahzhVar.c;
        int i4 = 1;
        try {
            if (i3 == 0) {
                fctl.b(obj);
                ayso aysoVar = (ayso) this.e.b();
                azvv azvvVar = ((ahzk) this.k).a;
                ahzhVar.d = uuid;
                ahzhVar.c = 1;
                if (aysoVar.a(file, azvvVar, ahzhVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uuid = ahzhVar.d;
                fctl.b(obj);
            }
        } catch (Exception e) {
            UUID uuid2 = uuid;
            this.o.n(e, "Restore from backup failed!");
            if (((arjh) this.s.b()).a()) {
                boolean z = e instanceof aysn;
                if (z) {
                    i4 = 9;
                } else {
                    if (e instanceof aysm) {
                        i = 6;
                    } else if (e instanceof aysx) {
                        i = 7;
                    }
                    aysn aysnVar = !z ? (aysn) e : null;
                    ahwi.d((ahwi) this.i.b(), enzp.DO_BUGLE_DATABASE_RESTORE, i, uuid2, null, aysnVar == null ? aysnVar.a : 0, 24);
                }
                i = i4;
                if (!z) {
                }
                ahwi.d((ahwi) this.i.b(), enzp.DO_BUGLE_DATABASE_RESTORE, i, uuid2, null, aysnVar == null ? aysnVar.a : 0, 24);
            } else {
                ahwi.d((ahwi) this.i.b(), enzp.DO_BUGLE_DATABASE_RESTORE, e instanceof aysm ? 6 : e instanceof aysx ? 7 : 1, uuid2, null, 0, 56);
            }
        }
        return fctx.a;
    }
}
