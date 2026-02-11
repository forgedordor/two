package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avhb implements avgv {
    public static final eksp a = eksp.c("BugleContacts");
    public final avhw b;
    public final cmfo c;
    public final cogw d;
    public final fcsu e;
    public final fcsu f;
    public final byeq g;
    private final fcyh h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avhb(fcyh fcyhVar, byeq byeqVar, avhw avhwVar, cmfo cmfoVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fcyhVar.getClass();
        byeqVar.getClass();
        avhwVar.getClass();
        cmfoVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.h = fcyhVar;
        this.g = byeqVar;
        this.b = avhwVar;
        this.c = cmfoVar;
        this.d = cogwVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.i = fcsuVar3;
        this.j = fcsuVar4;
        this.k = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bc, code lost:
    
        if (r7 > ((java.lang.Number) r13.i.b()).longValue()) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b A[Catch: all -> 0x003f, TryCatch #3 {all -> 0x003f, blocks: (B:20:0x003b, B:30:0x0065, B:32:0x006b, B:33:0x006d, B:36:0x0079, B:38:0x007d, B:39:0x007f, B:59:0x0127, B:43:0x009d, B:48:0x00be, B:50:0x00cc, B:52:0x00f3, B:51:0x00e3, B:46:0x00ae), top: B:77:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d A[Catch: all -> 0x003f, TryCatch #3 {all -> 0x003f, blocks: (B:20:0x003b, B:30:0x0065, B:32:0x006b, B:33:0x006d, B:36:0x0079, B:38:0x007d, B:39:0x007f, B:59:0x0127, B:43:0x009d, B:48:0x00be, B:50:0x00cc, B:52:0x00f3, B:51:0x00e3, B:46:0x00ae), top: B:77:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae A[Catch: all -> 0x003f, TryCatch #3 {all -> 0x003f, blocks: (B:20:0x003b, B:30:0x0065, B:32:0x006b, B:33:0x006d, B:36:0x0079, B:38:0x007d, B:39:0x007f, B:59:0x0127, B:43:0x009d, B:48:0x00be, B:50:0x00cc, B:52:0x00f3, B:51:0x00e3, B:46:0x00ae), top: B:77:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.avgv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        avgw avgwVar;
        eieu eieuVar;
        Throwable th;
        eieu eieuVar2;
        avdd avddVar;
        int iB;
        evvp evvpVar;
        int i;
        if (fcxyVar instanceof avgw) {
            avgwVar = (avgw) fcxyVar;
            int i2 = avgwVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                avgwVar.c = i2 - Integer.MIN_VALUE;
            } else {
                avgwVar = new avgw(this, fcxyVar);
            }
        }
        Object obj = avgwVar.a;
        Object obj2 = fcyl.a;
        int i3 = avgwVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            if (!eicg.b(avgwVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("ContactsImport#restartIfNeeded");
            try {
                cmfo cmfoVar = this.c;
                avgwVar.d = eieuVarH;
                avgwVar.c = 1;
                Object objC = cmfoVar.c(avgwVar);
                if (objC != obj2) {
                    eieuVar2 = eieuVarH;
                    obj = objC;
                    avddVar = ((avde) obj).d;
                    if (avddVar == null) {
                    }
                    avddVar.getClass();
                    iB = avdc.b(avddVar.c);
                    if (iB == 0) {
                    }
                    evvpVar = avddVar.d;
                    if (evvpVar == null) {
                    }
                    evvpVar.getClass();
                    long minutes = TimeUnit.SECONDS.toMinutes(this.d.f().getEpochSecond() - evvpVar.b);
                    i = iB - 2;
                    if (i == 1) {
                    }
                }
                return obj2;
            } catch (Throwable th2) {
                eieuVar = eieuVarH;
                th = th2;
                throw th;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = avgwVar.d;
            try {
                fctl.b(obj);
                Object objB = this.k.b();
                objB.getClass();
                avbu.a((ains) objB, 7);
                fczl.a(eieuVar, null);
                return true;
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
        eieuVar2 = avgwVar.d;
        try {
            fctl.b(obj);
            avddVar = ((avde) obj).d;
            if (avddVar == null) {
                avddVar = avdd.a;
            }
            avddVar.getClass();
            iB = avdc.b(avddVar.c);
            if (iB == 0) {
                iB = 1;
            }
            evvpVar = avddVar.d;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            long minutes2 = TimeUnit.SECONDS.toMinutes(this.d.f().getEpochSecond() - evvpVar.b);
            i = iB - 2;
            if (i == 1) {
                if (i == 2 && minutes2 > ((Number) this.j.b()).longValue()) {
                    ((eksl) a.j()).r("Contacts import is stale; cancelled %s pending work requests and rescheduling", (((Boolean) this.f.b()).booleanValue() ? ((cazj) ((avif) this.e.b()).a.b()).c("schedule_delete_and_import_contacts") : ((cazj) this.b.a.b()).c("schedule_contacts_import")).size());
                    avgwVar.d = eieuVar2;
                    avgwVar.c = 2;
                    if (b(avgwVar) != obj2) {
                        eieuVar = eieuVar2;
                        Object objB2 = this.k.b();
                        objB2.getClass();
                        avbu.a((ains) objB2, 7);
                        fczl.a(eieuVar, null);
                        return true;
                    }
                    return obj2;
                }
                fczl.a(eieuVar2, null);
                return false;
            }
        } catch (Throwable th5) {
            th = th5;
            eieuVar = eieuVar2;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avgv
    public final Object b(fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.h), new avgy(null, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
