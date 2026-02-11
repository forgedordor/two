package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avid extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ avie c;
    final /* synthetic */ cayy d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avid(avie avieVar, cayy cayyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = avieVar;
        this.d = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avid) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[Catch: Exception -> 0x0012, TryCatch #1 {Exception -> 0x0012, blocks: (B:6:0x000d, B:37:0x00d4, B:32:0x009d, B:34:0x00cf), top: B:59:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        Object objD;
        Object objC;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
            try {
                if (i == 0) {
                    fctl.b(obj);
                    eiju eijuVarH = this.c.b.h();
                    this.b = 1;
                    obj = fdxs.c(eijuVarH, this);
                    if (obj != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i != 1) {
                    if (i != 2) {
                        fctl.b(obj);
                        Object objB = this.c.d.b();
                        objB.getClass();
                        avbu.a((ains) objB, 1);
                        return cbcw.i();
                    }
                    objD = this.a;
                    fctl.b(obj);
                    final List list = (List) obj;
                    ((dzuc) this.c.e.b()).f((dzub) objD, avbv.f, null, dzua.SUCCESS);
                    ((eksl) avie.a.h()).r("Scheduling %d deleted contacts sync batches", ((ekgb) list).size());
                    final avie avieVar = this.c;
                    this.a = null;
                    this.b = 3;
                    eiju eijuVarB = avieVar.g.b("ScheduleDeleteAndImportContactsHandler#scheduleSync", new Runnable() { // from class: avhx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final fdap fdapVar = new fdap() { // from class: avhz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    avde avdeVar = (avde) obj2;
                                    eksp ekspVar = avie.a;
                                    avda avdaVar = (avda) avdeVar.toBuilder();
                                    avdd avddVar = avdeVar.d;
                                    if (avddVar == null) {
                                        avddVar = avdd.a;
                                    }
                                    avdb avdbVar = (avdb) avddVar.toBuilder();
                                    avdbVar.copyOnWrite();
                                    ((avdd) avdbVar.instance).c = avdc.a(4);
                                    avdaVar.copyOnWrite();
                                    avde avdeVar2 = (avde) avdaVar.instance;
                                    avdd avddVar2 = (avdd) avdbVar.build();
                                    avddVar2.getClass();
                                    avdeVar2.d = avddVar2;
                                    avdeVar2.b |= 1;
                                    return (avde) avdaVar.build();
                                }
                            };
                            ejvr ejvrVar = new ejvr() { // from class: avia
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    eksp ekspVar = avie.a;
                                    return fdapVar.invoke(obj2);
                                }
                            };
                            avie avieVar2 = avieVar;
                            avieVar2.b.m(ejvrVar);
                            List list2 = list;
                            if (list2.isEmpty()) {
                                ((avhw) avieVar2.f.b()).a();
                                return;
                            }
                            avgu avguVar = (avgu) avieVar2.c.b();
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                ((cazj) avguVar.a.b()).a(cbcu.f("batch_deleted_contacts_sync", (avgt) it.next()));
                            }
                        }
                    });
                    eijuVarB.getClass();
                    objC = fdxs.c(eijuVarB, this);
                    if (objC != fcyl.a) {
                        objC = fctx.a;
                    }
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                    Object objB2 = this.c.d.b();
                    objB2.getClass();
                    avbu.a((ains) objB2, 1);
                    return cbcw.i();
                }
                fctl.b(obj);
                avdd avddVar = ((avde) obj).d;
                if (avddVar == null) {
                    avddVar = avdd.a;
                }
                int iB = avdc.b(avddVar.c);
                if (iB == 0 || iB != 3) {
                    return cbcw.i();
                }
                if (((caxm) this.d.a()).c == 0) {
                    fcsu fcsuVar = this.c.e;
                    ((dzuc) fcsuVar.b()).e(avbv.g);
                    ((dzuc) fcsuVar.b()).e(avbv.h);
                }
                avie avieVar2 = this.c;
                objD = ((dzuc) avieVar2.e.b()).d();
                this.a = objD;
                this.b = 2;
                obj = avieVar2.k(this);
                if (obj != fcylVar) {
                    final List list2 = (List) obj;
                    ((dzuc) this.c.e.b()).f((dzub) objD, avbv.f, null, dzua.SUCCESS);
                    ((eksl) avie.a.h()).r("Scheduling %d deleted contacts sync batches", ((ekgb) list2).size());
                    final avie avieVar3 = this.c;
                    this.a = null;
                    this.b = 3;
                    eiju eijuVarB2 = avieVar3.g.b("ScheduleDeleteAndImportContactsHandler#scheduleSync", new Runnable() { // from class: avhx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final fdap fdapVar = new fdap() { // from class: avhz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    avde avdeVar = (avde) obj2;
                                    eksp ekspVar = avie.a;
                                    avda avdaVar = (avda) avdeVar.toBuilder();
                                    avdd avddVar2 = avdeVar.d;
                                    if (avddVar2 == null) {
                                        avddVar2 = avdd.a;
                                    }
                                    avdb avdbVar = (avdb) avddVar2.toBuilder();
                                    avdbVar.copyOnWrite();
                                    ((avdd) avdbVar.instance).c = avdc.a(4);
                                    avdaVar.copyOnWrite();
                                    avde avdeVar2 = (avde) avdaVar.instance;
                                    avdd avddVar22 = (avdd) avdbVar.build();
                                    avddVar22.getClass();
                                    avdeVar2.d = avddVar22;
                                    avdeVar2.b |= 1;
                                    return (avde) avdaVar.build();
                                }
                            };
                            ejvr ejvrVar = new ejvr() { // from class: avia
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    eksp ekspVar = avie.a;
                                    return fdapVar.invoke(obj2);
                                }
                            };
                            avie avieVar22 = avieVar3;
                            avieVar22.b.m(ejvrVar);
                            List list22 = list2;
                            if (list22.isEmpty()) {
                                ((avhw) avieVar22.f.b()).a();
                                return;
                            }
                            avgu avguVar = (avgu) avieVar22.c.b();
                            Iterator it = list22.iterator();
                            while (it.hasNext()) {
                                ((cazj) avguVar.a.b()).a(cbcu.f("batch_deleted_contacts_sync", (avgt) it.next()));
                            }
                        }
                    });
                    eijuVarB2.getClass();
                    objC = fdxs.c(eijuVarB2, this);
                    if (objC != fcyl.a) {
                    }
                    if (objC == fcylVar) {
                    }
                    Object objB22 = this.c.d.b();
                    objB22.getClass();
                    avbu.a((ains) objB22, 1);
                    return cbcw.i();
                }
                return fcylVar;
            } catch (Exception e) {
                avie avieVar4 = this.c;
                boolean zC = this.d.c();
                avieVar4.l();
                cczi ccziVar = avbs.j;
                if (((Boolean) ccziVar.e()).booleanValue() && (!((Boolean) ccziVar.e()).booleanValue() || !avcb.a(e))) {
                    avieVar4.m();
                    throw e;
                }
                ((eksl) ((eksl) avie.a.j()).g(e)).q("Caught exception while getting batch deleted sync parameters. Marking WorkQueueResult as failedRetry.");
                if (!zC) {
                    avieVar4.m();
                }
                return cbcw.m();
            }
        } catch (Exception e2) {
            avie avieVar5 = this.c;
            avieVar5.m();
            avieVar5.l();
            throw e2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avid(this.c, this.d, fcxyVar);
    }
}
