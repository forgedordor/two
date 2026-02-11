package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.time.Instant;
import j$.util.Optional;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnwh implements cmqf {
    private static final cqce e = cqce.g("Bugle", "ForwardSyncManager");
    public final fcsu c;
    public final fcsu d;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final Context k;
    private final fdjx l;
    private boolean m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnwh(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, Context context, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        context.getClass();
        fdjxVar.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = context;
        this.l = fdjxVar;
        this.m = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List A() {
        ArrayList arrayList = new ArrayList();
        if (!this.m) {
            e.p("Forward Sync manually disabled");
        }
        if (!this.m) {
            arrayList.add(enqm.SYNC_DISABLED);
        }
        ArrayList arrayList2 = new ArrayList();
        Optional optional = (Optional) ((eyig) this.g).a;
        if (optional.isPresent() && !((crnp) this.f.b()).e()) {
            arrayList2.add(enqm.NON_SMS_CAPABLE_WEAR_DEVICE);
        }
        fcsu fcsuVar = this.f;
        if (!((crnp) fcsuVar.b()).d()) {
            arrayList2.add(enqm.BUGLE_NOT_DEFAULT_SMS_APP);
        }
        if (!arrayList2.isEmpty()) {
            cqbd cqbdVarD = e.d();
            cqbdVarD.I("Can't sync with Telephony");
            cqbdVarD.B("isWearable", optional.isPresent());
            cqbdVarD.B("isSmsCapable", ((crnp) fcsuVar.b()).e());
            cqbdVarD.B("isDefaultSmsApp", ((crnp) fcsuVar.b()).d());
            cqbdVarD.r();
        }
        arrayList.addAll(fcva.ao(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        if (((asfb) this.j.b()).a()) {
            if (!((crma) this.h.b()).j()) {
                arrayList3.add(enqm.MISSING_PERMISSIONS);
            }
        } else if (!((crma) this.h.b()).p()) {
            arrayList3.add(enqm.MISSING_PERMISSIONS);
        }
        Context context = this.k;
        if (!craf.j(context)) {
            arrayList3.add(enqm.SMS_NOT_ALLOWED_FOR_USER);
        }
        if (!arrayList3.isEmpty()) {
            cqbd cqbdVarE = e.e();
            cqbdVarE.I("Missing required permissions for Forward Sync.");
            fcsu fcsuVar2 = this.h;
            cqbdVarE.B("hasSmsPermission", ((crma) fcsuVar2.b()).p());
            cqbdVarE.B("hasContactsPermission", ((crma) fcsuVar2.b()).h());
            cqbdVarE.B("hasPhoneStatePermission", ((crma) fcsuVar2.b()).k());
            cqbdVarE.B("smsAllowedForUser", craf.j(context));
            cqbdVarE.r();
        }
        arrayList.addAll(fcva.ao(arrayList3));
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final long a(long j) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final cnvx b(long j) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final eiju c(boolean z, long j, long j2, long j3, UUID uuid) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final eiju d() {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final eiju e() {
        cnxa cnxaVar = (cnxa) this.d.b();
        return cnxaVar.g.h().h(new ejvr() { // from class: cnws
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return Boolean.valueOf(((cnwl) obj).c);
            }
        }, cnxaVar.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final eiju f(enqq enqqVar) {
        enqqVar.getClass();
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.l, eicg.a(fcyiVar), fdjzVar, new cnwc(null, this, enqqVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final void g() {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final void h() {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cmqf
    public final void i(long j) throws IOException {
        eieu eieuVarH = eiiy.h("ForwardSyncManager::onNewMessageInserted");
        try {
            cnyi cnyiVar = (cnyi) this.c.b();
            Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
            instantOfEpochMilli.getClass();
            cnyiVar.c(instantOfEpochMilli);
            fczl.a(eieuVarH, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final void j(long j, enqq enqqVar) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final void k(enqq enqqVar) {
        enqqVar.getClass();
        auvw.k(this.l, null, null, new cnwd(this, enqqVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final void l(enqq enqqVar) {
        enqqVar.getClass();
        auvw.k(this.l, null, null, new cnwe(this, enqqVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final void m(Uri uri, Instant instant) {
        uri.getClass();
        instant.getClass();
        auvw.k(this.l, null, null, new cnwf(this, uri, instant, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final void n() {
        auvw.k(this.l, null, null, new cnwg(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final void o(ctz ctzVar) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final void p(boolean z) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final void q(boolean z) {
        this.m = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final void r(long j) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final boolean s() {
        Instant instantD;
        cmfo cmfoVar;
        cnxa cnxaVar = (cnxa) this.d.b();
        Instant instant = cnxa.d;
        if (((Boolean) cnxa.a.e()).booleanValue()) {
            try {
                cmfoVar = cnxaVar.g;
            } catch (evtj e2) {
                cnxa.b.s("Unable to retrieve data.", e2);
            }
            if ((((cnwl) cmfoVar.l()).b & 4) != 0) {
                evvp evvpVar = ((cnwl) cmfoVar.l()).e;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                instantD = evwz.d(evvpVar);
            } else {
                instantD = cnxa.d;
            }
        } else {
            instantD = Instant.ofEpochMilli(cnxaVar.e.e("last_sync_time_millis", -1L));
        }
        boolean z = !instant.equals(instantD);
        Boolean.valueOf(z).getClass();
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final boolean t(long j) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final boolean u() {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(((cnwl) ((cnxa) this.d.b()).g.l()).c);
        } catch (evtj e2) {
            cnxa.b.s("Unable to retrieve data.", e2);
            boolValueOf = false;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    public final boolean v() {
        return ((cnyi) this.c.b()).d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmqf
    @fcsv
    public final boolean w(long j) {
        throw new fcth("This method is internal to the Forward Sync process and should not be called via SyncManager.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (y(r9, r8, true, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c6, code lost:
    
        if (r2.a(r9, r8, r0) != r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(enqq enqqVar, fcxy fcxyVar) throws Throwable {
        cnvz cnvzVar;
        Instant instant;
        if (fcxyVar instanceof cnvz) {
            cnvzVar = (cnvz) fcxyVar;
            int i = cnvzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnvzVar.c = i - Integer.MIN_VALUE;
            } else {
                cnvzVar = new cnvz(this, fcxyVar);
            }
        }
        Object objC = cnvzVar.a;
        Object obj = fcyl.a;
        int i2 = cnvzVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    enqqVar = cnvzVar.d;
                    fctl.b(objC);
                    instant = (Instant) objC;
                    cnyu cnyuVar = (cnyu) cnyz.a.createBuilder();
                    cnyuVar.getClass();
                    UUID uuidRandomUUID = UUID.randomUUID();
                    uuidRandomUUID.getClass();
                    cnzi.g(cobs.a(uuidRandomUUID), cnyuVar);
                    cnym cnymVar = (cnym) cnyn.a.createBuilder();
                    cnymVar.getClass();
                    if (instant != null) {
                        z = instant.compareTo(Instant.EPOCH) < 0;
                        Boolean.valueOf(z).getClass();
                    }
                    cnzf.b(z, cnymVar);
                    cnzi.d(cnzf.a(cnymVar), cnyuVar);
                    cnyz cnyzVarC = cnzi.c(cnyuVar);
                    cnyi cnyiVar = (cnyi) this.c.b();
                    cnvzVar.d = null;
                    cnvzVar.c = 3;
                } else if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        List listA = A();
        if (listA.isEmpty()) {
            eiju eijuVarA = ((cnxa) this.d.b()).a();
            eijuVarA.getClass();
            cnvzVar.d = enqqVar;
            cnvzVar.c = 2;
            objC = fdxs.c(eijuVarA, cnvzVar);
            if (objC != obj) {
                instant = (Instant) objC;
                cnyu cnyuVar2 = (cnyu) cnyz.a.createBuilder();
                cnyuVar2.getClass();
                UUID uuidRandomUUID2 = UUID.randomUUID();
                uuidRandomUUID2.getClass();
                cnzi.g(cobs.a(uuidRandomUUID2), cnyuVar2);
                cnym cnymVar2 = (cnym) cnyn.a.createBuilder();
                cnymVar2.getClass();
                if (instant != null) {
                }
                cnzf.b(z, cnymVar2);
                cnzi.d(cnzf.a(cnymVar2), cnyuVar2);
                cnyz cnyzVarC2 = cnzi.c(cnyuVar2);
                cnyi cnyiVar2 = (cnyi) this.c.b();
                cnvzVar.d = null;
                cnvzVar.c = 3;
            }
        } else {
            cnvzVar.c = 1;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091 A[LOOP:0: B:22:0x008b->B:24:0x0091, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(List list, enqq enqqVar, boolean z, fcxy fcxyVar) {
        cnwa cnwaVar;
        List list2;
        Iterator it;
        List list3;
        if (fcxyVar instanceof cnwa) {
            cnwaVar = (cnwa) fcxyVar;
            int i = cnwaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnwaVar.d = i - Integer.MIN_VALUE;
            } else {
                cnwaVar = new cnwa(this, fcxyVar);
            }
        }
        Object objC = cnwaVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cnwaVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (!z) {
                ((cnut) this.i.b()).c(enqqVar, 4, ekfv.a(list));
                list2 = list;
                cqce cqceVar = e;
                ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((enqm) it.next()).name());
                }
                arrayList.toString();
                cqceVar.p("Sync request failed: ".concat(arrayList.toString()));
                return fctx.a;
            }
            eiju eijuVarA = ((cnxa) this.d.b()).a();
            eijuVarA.getClass();
            cnwaVar.a = list;
            cnwaVar.e = enqqVar;
            cnwaVar.d = 1;
            objC = fdxs.c(eijuVarA, cnwaVar);
            list3 = list;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enqqVar = cnwaVar.e;
            Object obj = cnwaVar.a;
            fctl.b(objC);
            list3 = obj;
        }
        ((cnut) this.i.b()).b(enqqVar, 4, fdbq.f(objC, cnxa.c), ekfv.a(list3));
        list2 = list3;
        cqce cqceVar2 = e;
        ArrayList arrayList2 = new ArrayList(fcva.p(list2, 10));
        it = list2.iterator();
        while (it.hasNext()) {
        }
        arrayList2.toString();
        cqceVar2.p("Sync request failed: ".concat(arrayList2.toString()));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (y(r10, r9, false, r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0127, code lost:
    
        if (r2.a(r10, r9, r0) != r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(enqq enqqVar, fcxy fcxyVar) throws Throwable {
        cnwb cnwbVar;
        Instant instant;
        cnyz cnyzVarC;
        if (fcxyVar instanceof cnwb) {
            cnwbVar = (cnwb) fcxyVar;
            int i = cnwbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnwbVar.c = i - Integer.MIN_VALUE;
            } else {
                cnwbVar = new cnwb(this, fcxyVar);
            }
        }
        Object objC = cnwbVar.a;
        Object obj = fcyl.a;
        int i2 = cnwbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            List listA = A();
            if (A().isEmpty()) {
                cnxa cnxaVar = (cnxa) this.d.b();
                eiju eijuVarE = !((Boolean) cnxa.a.e()).booleanValue() ? eijx.e(Instant.ofEpochMilli(cnxaVar.e.e("last_sync_time_millis", -1L))) : cnxaVar.g.h().h(new ejvr() { // from class: cnwv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cnwl cnwlVar = (cnwl) obj2;
                        cczi ccziVar = cnxa.a;
                        if ((cnwlVar.b & 4) == 0) {
                            return cnxa.d;
                        }
                        evvp evvpVar = cnwlVar.e;
                        if (evvpVar == null) {
                            evvpVar = evvp.a;
                        }
                        return evwz.d(evvpVar);
                    }
                }, cnxaVar.h);
                eijuVarE.getClass();
                cnwbVar.d = enqqVar;
                cnwbVar.c = 2;
                objC = fdxs.c(eijuVarE, cnwbVar);
                if (objC != obj) {
                    instant = (Instant) objC;
                    if (fdbq.f(instant, cnxa.d)) {
                    }
                    cnyi cnyiVar = (cnyi) this.c.b();
                    cnwbVar.d = null;
                    cnwbVar.c = 3;
                }
            } else {
                cnwbVar.c = 1;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                enqqVar = cnwbVar.d;
                fctl.b(objC);
                instant = (Instant) objC;
                if (fdbq.f(instant, cnxa.d)) {
                    cnyu cnyuVar = (cnyu) cnyz.a.createBuilder();
                    cnyuVar.getClass();
                    UUID uuidRandomUUID = UUID.randomUUID();
                    uuidRandomUUID.getClass();
                    cnzi.g(cobs.a(uuidRandomUUID), cnyuVar);
                    cnyq cnyqVar = (cnyq) cnyr.a.createBuilder();
                    cnyqVar.getClass();
                    instant.getClass();
                    cnzg.b(evxd.b(instant), cnyqVar);
                    cnzi.e(cnzg.a(cnyqVar), cnyuVar);
                    cnyzVarC = cnzi.c(cnyuVar);
                } else {
                    cnyu cnyuVar2 = (cnyu) cnyz.a.createBuilder();
                    cnyuVar2.getClass();
                    UUID uuidRandomUUID2 = UUID.randomUUID();
                    uuidRandomUUID2.getClass();
                    cnzi.g(cobs.a(uuidRandomUUID2), cnyuVar2);
                    cnym cnymVar = (cnym) cnyn.a.createBuilder();
                    cnymVar.getClass();
                    cnzf.b(true, cnymVar);
                    cnzi.d(cnzf.a(cnymVar), cnyuVar2);
                    cnyzVarC = cnzi.c(cnyuVar2);
                }
                cnyi cnyiVar2 = (cnyi) this.c.b();
                cnwbVar.d = null;
                cnwbVar.c = 3;
            } else if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        fctl.b(objC);
        return fctx.a;
    }
}
