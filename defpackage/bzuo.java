package defpackage;

import com.android.vcard.VCardConstants;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.util.function.Function$CC;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzuo implements caar {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor");
    private static final cczi e = cdag.j(cdag.b, "media_enqueue_buffer_length_limit", 100);
    public final fcsu b;
    public final aurx c;
    public final appw d;
    private final dqsn f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final aqef j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzuo(fcsu fcsuVar, aurx aurxVar, appw appwVar, dqsn dqsnVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, aqef aqefVar) {
        fcsuVar.getClass();
        aurxVar.getClass();
        dqsnVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        this.b = fcsuVar;
        this.c = aurxVar;
        this.d = appwVar;
        this.f = dqsnVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fcsuVar4;
        this.j = aqefVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((bzzx) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bsgt bsgtVar, final int i, fcxy fcxyVar) throws Throwable {
        bzun bzunVar;
        final fdcg fdcgVar;
        Object objC;
        if (fcxyVar instanceof bzun) {
            bzunVar = (bzun) fcxyVar;
            int i2 = bzunVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzunVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bzunVar = new bzun(this, fcxyVar);
            }
        }
        Object obj = bzunVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = bzunVar.e;
        if (i3 == 0) {
            fctl.b(obj);
            fdcgVar = new fdcg();
            if (this.d.a()) {
                while (true) {
                    final ArrayList arrayList = new ArrayList();
                    while (arrayList.size() < ((Number) e.e()).intValue() && bsgtVar.moveToNext()) {
                        String strP = bsgtVar.p();
                        strP.getClass();
                        arrayList.add(strP);
                    }
                    if (arrayList.isEmpty()) {
                        break;
                    }
                    this.f.d("CmsMediaDownloadQueuerWorkItemProcessor batch enqueue.", new Runnable() { // from class: bzuj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            bzuo bzuoVar = this.a;
                            boolean z = bzuoVar.c.c().d;
                            ekrw ekrwVarH = bzuo.a.h();
                            ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
                            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "enqueuePartIdsForMediaRestore", 172, "CmsMediaDownloadQueuerWorkItemProcessor.kt");
                            List list = arrayList;
                            ekrdVar.D("%s Queuing part IDs = %s for media download", "CmsMediaDownloadQueuerWorkItemProcessor:", fcva.aF(list, ",", null, null, null, 62));
                            ((bzox) bzuoVar.b.b()).f(list, i, z);
                            fdcgVar.a += list.size();
                        }
                    });
                }
                return new Integer(fdcgVar.a);
            }
            eiju eijuVarK = this.c.k();
            bzunVar.a = bsgtVar;
            bzunVar.f = fdcgVar;
            bzunVar.b = i;
            bzunVar.e = 1;
            objC = fdxs.c(eijuVarK, bzunVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = bzunVar.b;
            fdcg fdcgVar2 = bzunVar.f;
            Object obj2 = bzunVar.a;
            fctl.b(obj);
            fdcgVar = fdcgVar2;
            bsgtVar = obj2;
            objC = obj;
        }
        boolean z = ((aumq) objC).d;
        while (bsgtVar.moveToNext()) {
            String strP2 = bsgtVar.p();
            strP2.getClass();
            try {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "enqueueSinglePartIdForMediaRestore", 193, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).D("%s Queuing part ID = %s for media download", "CmsMediaDownloadQueuerWorkItemProcessor:", strP2);
                ((bzox) this.b.b()).d(strP2, i, z, true);
                fdcgVar.a++;
            } catch (Exception e2) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleCmsMediaRestore");
                ((ekrd) ((ekrd) ekrwVarJ).g(e2).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "enqueueSinglePartIdForMediaRestore", 210, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).D("%s Exception when queuing media download for part ID = %s", "CmsMediaDownloadQueuerWorkItemProcessor:", strP2);
            }
        }
        return new Integer(fdcgVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0110, code lost:
    
        if (defpackage.fdxs.c(r8, r9) != r2) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r17v0, types: [bzuo] */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bzzx bzzxVar, fcxy fcxyVar) throws Throwable {
        bzum bzumVar;
        fdcg fdcgVar;
        evvp evvpVarB;
        boolean zN;
        bzzx bzzxVar2;
        bzzx bzzxVar3;
        fdcg fdcgVar2;
        evvp evvpVar;
        ?? r0;
        dqqj dqqjVarP;
        Throwable th;
        dqqj dqqjVar;
        Object objB;
        int i;
        dqqj dqqjVar2;
        int i2;
        bzzx bzzxVar4;
        fdcg fdcgVar3;
        fdcg fdcgVar4;
        fdcg fdcgVar5;
        bzzx bzzxVar5;
        evvp evvpVar2;
        Object objG;
        if (fcxyVar instanceof bzum) {
            bzumVar = (bzum) fcxyVar;
            int i3 = bzumVar.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bzumVar.g = i3 - Integer.MIN_VALUE;
            } else {
                bzumVar = new bzum(this, fcxyVar);
            }
        }
        bzum bzumVar2 = bzumVar;
        Object objC = bzumVar2.e;
        fcyl fcylVar = fcyl.a;
        int i4 = bzumVar2.g;
        try {
            if (i4 == 0) {
                fctl.b(objC);
                fdcgVar = new fdcg();
                evvpVarB = evwz.b(((cogw) this.h.b()).f());
                if (this.j.a()) {
                    autx autxVar = (autx) this.i.b();
                    eiju eijuVarK = this.c.k();
                    bzumVar2.a = bzzxVar;
                    bzumVar2.h = fdcgVar;
                    bzumVar2.i = evvpVarB;
                    bzumVar2.b = autxVar;
                    bzumVar2.g = 1;
                    objC = fdxs.c(eijuVarK, bzumVar2);
                    if (objC != fcylVar) {
                        bzzxVar2 = bzzxVar;
                    }
                    return fcylVar;
                }
                zN = false;
                bzzxVar2 = bzzxVar;
                if (zN) {
                    eiju eijuVarB = this.c.B(new Function() { // from class: auop
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            aumg aumgVar = (aumg) obj;
                            aumgVar.copyOnWrite();
                            aumq aumqVar = (aumq) aumgVar.instance;
                            aumq aumqVar2 = aumq.a;
                            aumqVar.R = null;
                            aumqVar.c &= -8193;
                            return aumgVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bzumVar2.a = bzzxVar2;
                    bzumVar2.h = fdcgVar;
                    bzumVar2.i = evvpVarB;
                    bzumVar2.b = null;
                    bzumVar2.c = 1;
                    bzumVar2.g = 2;
                }
                bzzxVar3 = bzzxVar2;
                fdcgVar2 = fdcgVar;
                evvpVar = evvpVarB;
                r0 = zN;
                bsje bsjeVarC = PartsTable.c();
                bsjeVarC.A("getNonDownloadedMediaQueryBuilder");
                bsjeVarC.h(new Function() { // from class: bzuh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsjl bsjlVar = (bsjl) obj;
                        if (this.a.d.a()) {
                            bsjlVar.h(le.f);
                            bsjlVar.d();
                            bsjlVar.y();
                            return bsjlVar;
                        }
                        bsjlVar.b(new Function() { // from class: bzuk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                bsjl bsjlVar2 = (bsjl) obj2;
                                ekrg ekrgVar = bzuo.a;
                                bsjlVar2.d();
                                return bsjlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: bzul
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj2) {
                                bsjl bsjlVar2 = (bsjl) obj2;
                                ekrg ekrgVar = bzuo.a;
                                int iIntValue = PartsTable.e().intValue();
                                if (iIntValue < 27000) {
                                    dqru.x("compressed_blob_id", iIntValue);
                                }
                                bsjlVar2.ap(new dqpn("parts.compressed_blob_id", 6));
                                return bsjlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        bsjlVar.y();
                        bsjlVar.h(le.f);
                        return bsjlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsjeVarC.s();
                bsjeVarC.f(new Function() { // from class: bzui
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        bsgr bsgrVar = (bsgr) obj;
                        ekrg ekrgVar = bzuo.a;
                        bsgrVar.getClass();
                        return bsgrVar.a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsjeVarC.d(new bsjb(PartsTable.d.k, false));
                dqqjVarP = bsjeVarC.b().p();
                int i5 = fdcgVar2.a;
                int i6 = bzzxVar3.c;
                bzumVar2.a = bzzxVar3;
                bzumVar2.h = fdcgVar2;
                bzumVar2.i = evvpVar;
                bzumVar2.b = dqqjVarP;
                bzumVar2.j = fdcgVar2;
                bzumVar2.c = r0;
                bzumVar2.d = i5;
                bzumVar2.g = 3;
                objB = b((bsgt) dqqjVarP, i6, bzumVar2);
                if (objB != fcylVar) {
                }
                return fcylVar;
            }
            if (i4 != 1) {
                if (i4 == 2) {
                    int i7 = bzumVar2.c;
                    evvpVar = bzumVar2.i;
                    fdcgVar2 = bzumVar2.h;
                    bzzxVar3 = (bzzx) bzumVar2.a;
                    fctl.b(objC);
                    r0 = i7;
                    bsje bsjeVarC2 = PartsTable.c();
                    bsjeVarC2.A("getNonDownloadedMediaQueryBuilder");
                    bsjeVarC2.h(new Function() { // from class: bzuh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bsjl bsjlVar = (bsjl) obj;
                            if (this.a.d.a()) {
                                bsjlVar.h(le.f);
                                bsjlVar.d();
                                bsjlVar.y();
                                return bsjlVar;
                            }
                            bsjlVar.b(new Function() { // from class: bzuk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    bsjl bsjlVar2 = (bsjl) obj2;
                                    ekrg ekrgVar = bzuo.a;
                                    bsjlVar2.d();
                                    return bsjlVar2;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }, new Function() { // from class: bzul
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    bsjl bsjlVar2 = (bsjl) obj2;
                                    ekrg ekrgVar = bzuo.a;
                                    int iIntValue = PartsTable.e().intValue();
                                    if (iIntValue < 27000) {
                                        dqru.x("compressed_blob_id", iIntValue);
                                    }
                                    bsjlVar2.ap(new dqpn("parts.compressed_blob_id", 6));
                                    return bsjlVar2;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            bsjlVar.y();
                            bsjlVar.h(le.f);
                            return bsjlVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsjeVarC2.s();
                    bsjeVarC2.f(new Function() { // from class: bzui
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            bsgr bsgrVar = (bsgr) obj;
                            ekrg ekrgVar = bzuo.a;
                            bsgrVar.getClass();
                            return bsgrVar.a;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsjeVarC2.d(new bsjb(PartsTable.d.k, false));
                    dqqjVarP = bsjeVarC2.b().p();
                    int i52 = fdcgVar2.a;
                    int i62 = bzzxVar3.c;
                    bzumVar2.a = bzzxVar3;
                    bzumVar2.h = fdcgVar2;
                    bzumVar2.i = evvpVar;
                    bzumVar2.b = dqqjVarP;
                    bzumVar2.j = fdcgVar2;
                    bzumVar2.c = r0;
                    bzumVar2.d = i52;
                    bzumVar2.g = 3;
                    objB = b((bsgt) dqqjVarP, i62, bzumVar2);
                    if (objB != fcylVar) {
                        i = r0;
                        objC = objB;
                        dqqjVar2 = dqqjVarP;
                        i2 = i52;
                        bzzxVar4 = bzzxVar3;
                        fdcgVar3 = fdcgVar2;
                        fdcgVar3.a = i2 + ((Number) objC).intValue();
                        fczl.a(dqqjVar2, null);
                        if (this.j.a()) {
                        }
                        fdcgVar4 = fdcgVar2;
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleCmsMediaRestore");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "processCmsWorkItem", 111, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).B("%s %s media messages were queued for download.", "CmsMediaDownloadQueuerWorkItemProcessor:", fdcgVar4.a);
                        return cbcw.i();
                    }
                    return fcylVar;
                }
                if (i4 != 3) {
                    if (i4 != 4) {
                        if (i4 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        fdcgVar4 = (fdcg) bzumVar2.a;
                        fctl.b(objC);
                        ekrw ekrwVarH2 = a.h();
                        ekrwVarH2.X(eksq.a, "BugleCmsMediaRestore");
                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "processCmsWorkItem", 111, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).B("%s %s media messages were queued for download.", "CmsMediaDownloadQueuerWorkItemProcessor:", fdcgVar4.a);
                        return cbcw.i();
                    }
                    evvp evvpVar3 = bzumVar2.i;
                    fdcg fdcgVar6 = bzumVar2.h;
                    bzzxVar5 = (bzzx) bzumVar2.a;
                    fctl.b(objC);
                    fdcgVar5 = fdcgVar6;
                    evvpVar2 = evvpVar3;
                    evvpVar2.getClass();
                    int i8 = fdcgVar5.a;
                    int i9 = bzzxVar5.c;
                    bzumVar2.a = fdcgVar5;
                    bzumVar2.h = null;
                    bzumVar2.i = null;
                    bzumVar2.g = 5;
                    ekrw ekrwVarH3 = a.h();
                    ekrwVarH3.X(eksq.a, "BugleCmsMediaRestore");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "queueMediaDownloadStageEvent", 262, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).D("%s Queuing request to log media download stage: %s", "CmsMediaDownloadQueuerWorkItemProcessor:", VCardConstants.PROPERTY_END);
                    objG = ((bzox) this.b.b()).g(3, evvpVar2, i8, true, i9, bzumVar2);
                    if (objG != fcyl.a) {
                        objG = fctx.a;
                    }
                    if (objG != fcylVar) {
                        fdcgVar4 = fdcgVar5;
                        ekrw ekrwVarH22 = a.h();
                        ekrwVarH22.X(eksq.a, "BugleCmsMediaRestore");
                        ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "processCmsWorkItem", 111, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).B("%s %s media messages were queued for download.", "CmsMediaDownloadQueuerWorkItemProcessor:", fdcgVar4.a);
                        return cbcw.i();
                    }
                    return fcylVar;
                }
                i2 = bzumVar2.d;
                int i10 = bzumVar2.c;
                fdcg fdcgVar7 = bzumVar2.j;
                ?? r4 = (Closeable) bzumVar2.b;
                evvp evvpVar4 = bzumVar2.i;
                fdcg fdcgVar8 = bzumVar2.h;
                bzzxVar4 = (bzzx) bzumVar2.a;
                try {
                    fctl.b(objC);
                    dqqjVar2 = r4;
                    evvpVar = evvpVar4;
                    fdcgVar2 = fdcgVar8;
                    fdcgVar3 = fdcgVar7;
                    i = i10;
                    try {
                        fdcgVar3.a = i2 + ((Number) objC).intValue();
                        fczl.a(dqqjVar2, null);
                        if (this.j.a() || fdcgVar2.a <= 0 || i == 0) {
                            fdcgVar4 = fdcgVar2;
                            ekrw ekrwVarH222 = a.h();
                            ekrwVarH222.X(eksq.a, "BugleCmsMediaRestore");
                            ((ekrd) ekrwVarH222.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "processCmsWorkItem", 111, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).B("%s %s media messages were queued for download.", "CmsMediaDownloadQueuerWorkItemProcessor:", fdcgVar4.a);
                            return cbcw.i();
                        }
                        bzumVar2.a = bzzxVar4;
                        bzumVar2.h = fdcgVar2;
                        bzumVar2.i = evvpVar;
                        bzumVar2.b = null;
                        bzumVar2.j = null;
                        bzumVar2.g = 4;
                        aukz aukzVar = (aukz) this.g.b();
                        emcy emcyVar = (emcy) emcz.a.createBuilder();
                        emcyVar.getClass();
                        emly.g(2, emcyVar);
                        emly.d(0L, emcyVar);
                        emly.c(0.0d, emcyVar);
                        emly.e(emec.MEDIA_RESTORE, emcyVar);
                        emly.b(true, emcyVar);
                        aukzVar.o(emly.a(emcyVar));
                        if (fctx.a != fcylVar) {
                            fdcgVar5 = fdcgVar2;
                            bzzxVar5 = bzzxVar4;
                            evvpVar2 = evvpVar;
                            evvpVar2.getClass();
                            int i82 = fdcgVar5.a;
                            int i92 = bzzxVar5.c;
                            bzumVar2.a = fdcgVar5;
                            bzumVar2.h = null;
                            bzumVar2.i = null;
                            bzumVar2.g = 5;
                            ekrw ekrwVarH32 = a.h();
                            ekrwVarH32.X(eksq.a, "BugleCmsMediaRestore");
                            ((ekrd) ekrwVarH32.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaDownloadQueuerWorkItemProcessor", "queueMediaDownloadStageEvent", 262, "CmsMediaDownloadQueuerWorkItemProcessor.kt")).D("%s Queuing request to log media download stage: %s", "CmsMediaDownloadQueuerWorkItemProcessor:", VCardConstants.PROPERTY_END);
                            objG = ((bzox) this.b.b()).g(3, evvpVar2, i82, true, i92, bzumVar2);
                            if (objG != fcyl.a) {
                            }
                            if (objG != fcylVar) {
                            }
                        }
                        return fcylVar;
                    } catch (Throwable th2) {
                        th = th2;
                        dqqjVar = dqqjVar2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            fczl.a(dqqjVar, th);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    dqqjVar = r4;
                    throw th;
                }
            }
            evvpVarB = bzumVar2.i;
            fdcgVar = bzumVar2.h;
            bzzxVar2 = (bzzx) bzumVar2.a;
            fctl.b(objC);
            int i522 = fdcgVar2.a;
            int i622 = bzzxVar3.c;
            bzumVar2.a = bzzxVar3;
            bzumVar2.h = fdcgVar2;
            bzumVar2.i = evvpVar;
            bzumVar2.b = dqqjVarP;
            bzumVar2.j = fdcgVar2;
            bzumVar2.c = r0;
            bzumVar2.d = i522;
            bzumVar2.g = 3;
            objB = b((bsgt) dqqjVarP, i622, bzumVar2);
            if (objB != fcylVar) {
            }
            return fcylVar;
        } catch (Throwable th5) {
            th = th5;
            dqqjVar = dqqjVarP;
            throw th;
        }
        objC.getClass();
        zN = autx.n((aumq) objC);
        if (zN) {
        }
        bzzxVar3 = bzzxVar2;
        fdcgVar2 = fdcgVar;
        evvpVar = evvpVarB;
        r0 = zN;
        bsje bsjeVarC22 = PartsTable.c();
        bsjeVarC22.A("getNonDownloadedMediaQueryBuilder");
        bsjeVarC22.h(new Function() { // from class: bzuh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsjl bsjlVar = (bsjl) obj;
                if (this.a.d.a()) {
                    bsjlVar.h(le.f);
                    bsjlVar.d();
                    bsjlVar.y();
                    return bsjlVar;
                }
                bsjlVar.b(new Function() { // from class: bzuk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bsjl bsjlVar2 = (bsjl) obj2;
                        ekrg ekrgVar = bzuo.a;
                        bsjlVar2.d();
                        return bsjlVar2;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Function() { // from class: bzul
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        bsjl bsjlVar2 = (bsjl) obj2;
                        ekrg ekrgVar = bzuo.a;
                        int iIntValue = PartsTable.e().intValue();
                        if (iIntValue < 27000) {
                            dqru.x("compressed_blob_id", iIntValue);
                        }
                        bsjlVar2.ap(new dqpn("parts.compressed_blob_id", 6));
                        return bsjlVar2;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsjlVar.y();
                bsjlVar.h(le.f);
                return bsjlVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsjeVarC22.s();
        bsjeVarC22.f(new Function() { // from class: bzui
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsgr bsgrVar = (bsgr) obj;
                ekrg ekrgVar = bzuo.a;
                bsgrVar.getClass();
                return bsgrVar.a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsjeVarC22.d(new bsjb(PartsTable.d.k, false));
        dqqjVarP = bsjeVarC22.b().p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return c((bzzx) obj2, fcxyVar);
    }
}
