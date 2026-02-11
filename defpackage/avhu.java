package defpackage;

import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avhu extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ avhv c;
    final /* synthetic */ cayy d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avhu(avhv avhvVar, cayy cayyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = avhvVar;
        this.d = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avhu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c9 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x000f, B:53:0x0147, B:55:0x0157, B:8:0x0014, B:47:0x00fe, B:42:0x00c2, B:44:0x00c9, B:48:0x0111, B:50:0x0141), top: B:75:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x000f, B:53:0x0147, B:55:0x0157, B:8:0x0014, B:47:0x00fe, B:42:0x00c2, B:44:0x00c9, B:48:0x0111, B:50:0x0141), top: B:75:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0157 A[Catch: Exception -> 0x0019, TRY_LEAVE, TryCatch #0 {Exception -> 0x0019, blocks: (B:7:0x000f, B:53:0x0147, B:55:0x0157, B:8:0x0014, B:47:0x00fe, B:42:0x00c2, B:44:0x00c9, B:48:0x0111, B:50:0x0141), top: B:75:0x0007 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        Object obj2;
        final List list;
        avhv avhvVar;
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
                        if (i == 3) {
                            fctl.b(obj);
                            ((awlc) this.c.g.b()).d(new Consumer() { // from class: avht
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Consumer
                                /* renamed from: accept */
                                public final void z(Object obj3) {
                                    ((avhc) obj3).a();
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            return cbcw.i();
                        }
                        fctl.b(obj);
                        avhvVar = this.c;
                        if (!((Boolean) avhvVar.f.b()).booleanValue()) {
                            Object objB = avhvVar.e.b();
                            objB.getClass();
                            avbu.a((ains) objB, 1);
                        }
                        return cbcw.i();
                    }
                    obj2 = this.a;
                    fctl.b(obj);
                    list = (List) obj;
                    ((ajfo) this.c.d.b()).g((dzub) obj2, avbv.b);
                    if (list.isEmpty()) {
                        ((eksl) avhv.a.f()).r("Scheduling %d contacts import batches", list.size());
                        final avhv avhvVar2 = this.c;
                        this.a = null;
                        this.b = 4;
                        eiju eijuVarB = avhvVar2.h.b("ScheduleContactsImportHandler#scheduleImport", new Runnable() { // from class: avhl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                avhv avhvVar3 = avhvVar2;
                                if (!((Boolean) avhvVar3.f.b()).booleanValue()) {
                                    cmfo cmfoVar = avhvVar3.b;
                                    final fdap fdapVar = new fdap() { // from class: avhn
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj3) {
                                            avde avdeVar = (avde) obj3;
                                            eksp ekspVar = avhv.a;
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
                                    cmfoVar.m(new ejvr() { // from class: avho
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj3) {
                                            eksp ekspVar = avhv.a;
                                            return fdapVar.invoke(obj3);
                                        }
                                    });
                                }
                                List list2 = list;
                                avgo avgoVar = avhvVar3.c;
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    ((cazj) avgoVar.a.b()).a(cbcu.f("batch_contacts_import", (avgn) it.next()));
                                }
                            }
                        });
                        eijuVarB.getClass();
                        Object objC = fdxs.c(eijuVarB, this);
                        if (objC != fcyl.a) {
                            objC = fctx.a;
                        }
                        if (objC == fcylVar) {
                        }
                        avhvVar = this.c;
                        if (!((Boolean) avhvVar.f.b()).booleanValue()) {
                        }
                        return cbcw.i();
                    }
                    ((eksl) avhv.a.e()).q("No contact to import, initializing contacts sync");
                    avhv avhvVar3 = this.c;
                    fcsu fcsuVar = avhvVar3.d;
                    ajfo ajfoVar = (ajfo) fcsuVar.b();
                    dzfh dzfhVar = avbv.g;
                    dzua dzuaVar = dzua.CANCEL;
                    ajfoVar.f(dzfhVar, dzuaVar);
                    ((ajfo) fcsuVar.b()).f(avbv.h, dzuaVar);
                    this.a = null;
                    this.b = 3;
                    if (avhvVar3.l(this) == fcylVar) {
                    }
                    ((awlc) this.c.g.b()).d(new Consumer() { // from class: avht
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj3) {
                            ((avhc) obj3).a();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return cbcw.i();
                    return fcylVar;
                }
                fctl.b(obj);
                avhv avhvVar4 = this.c;
                fcsu fcsuVar2 = avhvVar4.f;
                avde avdeVar = (avde) obj;
                if (!((Boolean) fcsuVar2.b()).booleanValue()) {
                    avdd avddVar = avdeVar.d;
                    if (avddVar == null) {
                        avddVar = avdd.a;
                    }
                    int iB = avdc.b(avddVar.c);
                    if (iB == 0 || iB != 3) {
                        return cbcw.i();
                    }
                }
                if (!((Boolean) fcsuVar2.b()).booleanValue() && ((caxm) this.d.a()).c == 0) {
                    fcsu fcsuVar3 = avhvVar4.d;
                    ((ajfo) fcsuVar3.b()).d(avbv.g);
                    ((ajfo) fcsuVar3.b()).d(avbv.h);
                }
                dzub dzubVarA = ((ajfo) avhvVar4.d.b()).a();
                this.a = dzubVarA;
                this.b = 2;
                Object objK = avhvVar4.k(this);
                if (objK != fcylVar) {
                    obj2 = dzubVarA;
                    obj = objK;
                    list = (List) obj;
                    ((ajfo) this.c.d.b()).g((dzub) obj2, avbv.b);
                    if (list.isEmpty()) {
                    }
                }
                return fcylVar;
            } catch (Exception e) {
                avhv avhvVar5 = this.c;
                avhvVar5.m();
                Object objB2 = avhvVar5.e.b();
                objB2.getClass();
                avbu.a((ains) objB2, 2);
                throw e;
            }
        } catch (Exception e2) {
            avhv avhvVar6 = this.c;
            Object objB3 = avhvVar6.e.b();
            objB3.getClass();
            avbu.a((ains) objB3, 2);
            cczi ccziVar = avbs.j;
            if (((Boolean) ccziVar.e()).booleanValue() && (!((Boolean) ccziVar.e()).booleanValue() || !avcb.a(e2))) {
                avhvVar6.m();
                throw e2;
            }
            ((eksl) ((eksl) avhv.a.j()).g(e2)).q("Caught exception while getting batch import parameters. Marking WorkQueueResult as failedRetry.");
            if (!this.d.c()) {
                avhvVar6.m();
            }
            return cbcw.m();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avhu(this.c, this.d, fcxyVar);
    }
}
