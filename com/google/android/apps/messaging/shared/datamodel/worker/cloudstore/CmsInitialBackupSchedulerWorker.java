package com.google.android.apps.messaging.shared.datamodel.worker.cloudstore;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import com.google.android.apps.messaging.shared.datamodel.worker.cloudstore.CmsInitialBackupSchedulerWorker;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.aukz;
import defpackage.autx;
import defpackage.axkg;
import defpackage.axlf;
import defpackage.byjx;
import defpackage.byqj;
import defpackage.cogw;
import defpackage.cpmd;
import defpackage.cqbd;
import defpackage.cqce;
import defpackage.efwo;
import defpackage.ehli;
import defpackage.eieh;
import defpackage.eigp;
import defpackage.eiju;
import defpackage.ejvr;
import defpackage.ejwl;
import defpackage.eooz;
import defpackage.eoqg;
import defpackage.eosc;
import defpackage.fcsu;
import defpackage.pza;
import defpackage.pzh;
import defpackage.pzj;
import defpackage.pzs;
import defpackage.pzz;
import defpackage.qaq;
import defpackage.qau;
import defpackage.qav;
import defpackage.qbq;
import j$.time.Duration;
import j$.util.function.Function$CC;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class CmsInitialBackupSchedulerWorker extends qaq {
    public static final cqce e = cqce.g("BugleCms", "CmsInitialBackupSchedulerWorker");
    public static final Duration f = Duration.ofSeconds(5);
    public final Context g;
    public final byjx h;
    public final aukz i;
    public final fcsu j;
    public final autx k;
    public final cogw l;
    private final axlf m;
    private final eosc n;
    private final eigp o;

    /* compiled from: PG */
    public interface a {
        byqj bx();

        cpmd fu();
    }

    /* compiled from: PG */
    public interface b {
        Context S();

        aukz aF();

        axlf aJ();

        eigp b();

        byjx bL();

        fcsu gy();

        autx i();

        eosc q();

        cogw y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CmsInitialBackupSchedulerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        b bVar = (b) ehli.a(context, b.class);
        this.g = bVar.S();
        this.m = bVar.aJ();
        this.n = bVar.q();
        this.o = bVar.b();
        this.h = bVar.bL();
        this.i = bVar.aF();
        this.j = bVar.gy();
        this.k = bVar.i();
        this.l = bVar.y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(pzs pzsVar, String str) {
        int iA = pzsVar.a(str, -2);
        ejwl.b(iA != -2, "Missing int input data.");
        return iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long k(pzs pzsVar, String str) {
        long jB = pzsVar.b(str, -2L);
        ejwl.b(jB != -2, "Missing long input data.");
        return jB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qaq
    public final ListenableFuture b() {
        cqbd cqbdVarA = e.a();
        cqbdVarA.I("startWork");
        cqbdVarA.r();
        eigp eigpVar = this.o;
        final pzs pzsVarF = f();
        eieh eiehVarC = eigpVar.c("CmsInitialBackupSchedulerWorker.startWork", "com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/CmsInitialBackupSchedulerWorker", "startWork", 156);
        try {
            eiju eijuVarI = this.m.b(pzsVarF.a("account_id", -1)).i(new eooz() { // from class: byql
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r11v10, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r11v15, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r13v10, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r14v9, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r15v16, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:110:0x05a9  */
                /* JADX WARN: Removed duplicated region for block: B:113:0x05ae  */
                /* JADX WARN: Removed duplicated region for block: B:114:0x05b1  */
                /* JADX WARN: Removed duplicated region for block: B:117:0x060b  */
                /* JADX WARN: Removed duplicated region for block: B:118:0x0630  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x0255  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x0301  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x030c  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x03bc  */
                /* JADX WARN: Removed duplicated region for block: B:82:0x045e  */
                /* JADX WARN: Removed duplicated region for block: B:85:0x0466  */
                /* JADX WARN: Removed duplicated region for block: B:98:0x050d  */
                @Override // defpackage.eooz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a(Object obj) {
                    CmsInitialBackupSchedulerWorker cmsInitialBackupSchedulerWorker;
                    long j;
                    String str;
                    int i;
                    String str2;
                    long j2;
                    long j3;
                    int iA;
                    int i2;
                    int i3;
                    int i4;
                    long j4;
                    boolean z;
                    byfz byfzVar;
                    byfx byfxVar;
                    byfx byfxVar2;
                    byfx byfxVar3;
                    byfy byfyVar;
                    byfy byfyVar2;
                    int iH;
                    int iH2;
                    bsje bsjeVarC;
                    int iH3;
                    int iH4;
                    botb botbVarE;
                    int iH5;
                    int iH6;
                    bmwx bmwxVarA;
                    int iH7;
                    int iH8;
                    int iA2;
                    cqbd cqbdVarC;
                    efwo efwoVar = (efwo) obj;
                    cqbd cqbdVarA2 = CmsInitialBackupSchedulerWorker.e.a();
                    cqbdVarA2.I("doWork");
                    cqbdVarA2.r();
                    pzs pzsVar = pzsVarF;
                    CmsInitialBackupSchedulerWorker cmsInitialBackupSchedulerWorker2 = this.a;
                    fcsu fcsuVar = cmsInitialBackupSchedulerWorker2.j;
                    int iA3 = pzsVar.a("runsCount", 0);
                    int iA4 = pzsVar.a("maxBackupKeyIndex", 1);
                    int iC = CmsInitialBackupSchedulerWorker.c(pzsVar, "maxKeyType");
                    int iC2 = CmsInitialBackupSchedulerWorker.c(pzsVar, "maxKeyIndex");
                    long jK = CmsInitialBackupSchedulerWorker.k(pzsVar, "maxParticipantId");
                    long jK2 = CmsInitialBackupSchedulerWorker.k(pzsVar, "maxConversationId");
                    long jK3 = CmsInitialBackupSchedulerWorker.k(pzsVar, "maxMessageId");
                    long jK4 = CmsInitialBackupSchedulerWorker.k(pzsVar, "maxMessageTimestamp");
                    long jB = pzsVar.b("backup_start_time_millis", -1L);
                    dzub dzubVarA = ((ajfo) fcsuVar.b()).a();
                    CmsInitialBackupSchedulerWorker.a aVar = (CmsInitialBackupSchedulerWorker.a) ehlh.a(cmsInitialBackupSchedulerWorker2.g, CmsInitialBackupSchedulerWorker.a.class, efwoVar);
                    byqj byqjVarBx = aVar.bx();
                    efwo efwoVar2 = (efwo) byqjVarBx.a.b();
                    efwoVar2.getClass();
                    bykf bykfVar = (bykf) byqjVarBx.b.b();
                    bykfVar.getClass();
                    cogw cogwVar = (cogw) byqjVarBx.c.b();
                    cogwVar.getClass();
                    byqi byqiVar = new byqi(efwoVar2, bykfVar, cogwVar, iA4, iC, iC2, jK, jK2, jK3, jK4);
                    if (iA3 % (120 / CmsInitialBackupSchedulerWorker.f.getSeconds()) == 0) {
                        byjx byjxVar = cmsInitialBackupSchedulerWorker2.h;
                        try {
                            bnbw bnbwVarA = bncb.a();
                            j3 = 0;
                            try {
                                bnbwVarA.A("CmsBackupStatusCheck#logProgress#cms");
                                bnbwVarA.e(new Function() { // from class: byjp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bnca bncaVar = (bnca) obj2;
                                        bncaVar.b();
                                        return bncaVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                iH = bnbwVarA.b().h();
                                brdr brdrVarD = MessagesTable.d();
                                brdrVarD.A("CmsBackupStatusCheck#logProgress#messages");
                                brdrVarD.h(new Function() { // from class: byjq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        brec brecVar = (brec) obj2;
                                        brecVar.h();
                                        return brecVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                iH2 = brdrVarD.b().h();
                                bsjeVarC = PartsTable.c();
                                cmsInitialBackupSchedulerWorker = cmsInitialBackupSchedulerWorker2;
                            } catch (Exception e2) {
                                e = e2;
                                cmsInitialBackupSchedulerWorker = cmsInitialBackupSchedulerWorker2;
                            }
                            try {
                                bsjeVarC.A("CmsBackupStatusCheck#logProgress#parts");
                                bsjeVarC.s();
                                bsjeVarC.h(new Function() { // from class: byjr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bsjl bsjlVar = (bsjl) obj2;
                                        bsjlVar.x();
                                        bsjlVar.e();
                                        return bsjlVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                iH3 = bsjeVarC.b().h();
                                bsbo bsboVarE = ParticipantsTable.e();
                                i = iA3;
                                try {
                                    bsboVarE.A("CmsBackupStatusCheck#logProgress#participants1");
                                    bsboVarE.h(new Function() { // from class: byjs
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            bsbx bsbxVar = (bsbx) obj2;
                                            bsbxVar.t();
                                            int iIntValue = ParticipantsTable.i().intValue();
                                            if (iIntValue < 33000) {
                                                dqru.x("profile_photo_blob_id", iIntValue);
                                            }
                                            bsbxVar.ap(new dqpn("participants.profile_photo_blob_id", 5));
                                            return bsbxVar;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    iH4 = bsboVarE.b().h();
                                    botbVarE = botm.e();
                                    j = jB;
                                } catch (Exception e3) {
                                    e = e3;
                                    j = jB;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                j = jB;
                                str = "maxMessageTimestamp";
                                i = iA3;
                                str2 = "maxConversationId";
                                j2 = jK3;
                                byjx.a.e().s(e);
                                bykf bykfVar2 = byqiVar.c;
                                iA = 20 - bykfVar2.a();
                                int i5 = byqiVar.d;
                                if (iA > 0) {
                                }
                                int i6 = byqiVar.e;
                                int i7 = byqiVar.f;
                                if (i3 > 0) {
                                }
                                int i8 = i6;
                                int i9 = i7;
                                long j5 = byqiVar.g;
                                if (i3 > 0) {
                                }
                                long j6 = byqiVar.h;
                                if (i3 > 0) {
                                }
                                long j7 = j6;
                                long j8 = byqiVar.j;
                                if (i3 > 0) {
                                }
                                byfzVar = new byfz(i3 < iA ? z : false, i2, i8, i9, j4, j7, j8);
                                pzn pznVar = new pzn();
                                pznVar.g("account_id", efwoVar.a());
                                pznVar.g("runsCount", i + 1);
                                pznVar.g("maxBackupKeyIndex", byfzVar.b);
                                pznVar.g("maxKeyType", byfzVar.c);
                                pznVar.g("maxKeyIndex", byfzVar.d);
                                pznVar.h("maxParticipantId", byfzVar.e);
                                pznVar.h(str2, byfzVar.f);
                                pznVar.h("maxMessageId", j2);
                                pznVar.h(str, byfzVar.g);
                                final long j9 = j;
                                pznVar.h("backup_start_time_millis", j9);
                                pzs pzsVarA = pznVar.a();
                                if (byfzVar.a) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            cmsInitialBackupSchedulerWorker = cmsInitialBackupSchedulerWorker2;
                            j = jB;
                            str = "maxMessageTimestamp";
                            i = iA3;
                            str2 = "maxConversationId";
                            j2 = jK3;
                            j3 = 0;
                        }
                        try {
                            botbVarE.A("CmsBackupStatusCheck#logProgress#conversations-conversations");
                            botbVarE.i(new Function() { // from class: byjt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    botl botlVar = (botl) obj2;
                                    botlVar.g();
                                    return botlVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            iH5 = botbVarE.b().h();
                            bsbo bsboVarE2 = ParticipantsTable.e();
                            bsboVarE2.A("CmsBackupStatusCheck#logProgress#participants-participants");
                            bsboVarE2.h(new Function() { // from class: byju
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    bsbx bsbxVar = (bsbx) obj2;
                                    bsbxVar.g();
                                    bsbxVar.b(new Function() { // from class: byjn
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj3) {
                                            bsbx bsbxVar2 = (bsbx) obj3;
                                            bsbxVar2.v(-1);
                                            return bsbxVar2;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }, new Function() { // from class: byjo
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj3) {
                                            bsbx bsbxVar2 = (bsbx) obj3;
                                            bsbxVar2.v(-2);
                                            return bsbxVar2;
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    });
                                    return bsbxVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            iH6 = bsboVarE2.b().h();
                            bmwxVarA = bmxa.a();
                            str = "maxMessageTimestamp";
                        } catch (Exception e6) {
                            e = e6;
                            str = "maxMessageTimestamp";
                            str2 = "maxConversationId";
                            j2 = jK3;
                            byjx.a.e().s(e);
                            bykf bykfVar22 = byqiVar.c;
                            iA = 20 - bykfVar22.a();
                            int i52 = byqiVar.d;
                            if (iA > 0) {
                            }
                            int i62 = byqiVar.e;
                            int i72 = byqiVar.f;
                            if (i3 > 0) {
                            }
                            int i82 = i62;
                            int i92 = i72;
                            long j52 = byqiVar.g;
                            if (i3 > 0) {
                            }
                            long j62 = byqiVar.h;
                            if (i3 > 0) {
                            }
                            long j72 = j62;
                            long j82 = byqiVar.j;
                            if (i3 > 0) {
                            }
                            byfzVar = new byfz(i3 < iA ? z : false, i2, i82, i92, j4, j72, j82);
                            pzn pznVar2 = new pzn();
                            pznVar2.g("account_id", efwoVar.a());
                            pznVar2.g("runsCount", i + 1);
                            pznVar2.g("maxBackupKeyIndex", byfzVar.b);
                            pznVar2.g("maxKeyType", byfzVar.c);
                            pznVar2.g("maxKeyIndex", byfzVar.d);
                            pznVar2.h("maxParticipantId", byfzVar.e);
                            pznVar2.h(str2, byfzVar.f);
                            pznVar2.h("maxMessageId", j2);
                            pznVar2.h(str, byfzVar.g);
                            final long j92 = j;
                            pznVar2.h("backup_start_time_millis", j92);
                            pzs pzsVarA2 = pznVar2.a();
                            if (byfzVar.a) {
                            }
                        }
                        try {
                            bmwxVarA.A("CmsBackupStatusCheck#logProgress#cms_notifications");
                            int iH9 = bmwxVarA.b().h();
                            bpra bpraVarA = bprf.a();
                            j2 = jK3;
                            try {
                                bpraVarA.A("CmsBackupStatusCheck#logProgress#generic_worker_queue");
                                bpraVarA.d(new Function() { // from class: byjv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bpre bpreVar = (bpre) obj2;
                                        bpreVar.k(64, 32);
                                        bpreVar.h(aypc.a());
                                        return bpreVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                iH7 = bpraVarA.b().h();
                                bpra bpraVarA2 = bprf.a();
                                bpraVarA2.A("CmsBackupStatusCheck#logProgress#generic_worker_queue2");
                                bpraVarA2.d(new Function() { // from class: byjw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        bpre bpreVar = (bpre) obj2;
                                        bpreVar.k(64, 32);
                                        bpreVar.g(aypc.a());
                                        return bpreVar;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                                iH8 = bpraVarA2.b().h();
                                iA2 = byjxVar.b.a();
                                cqbdVarC = byjx.a.c();
                                str2 = "maxConversationId";
                            } catch (Exception e7) {
                                e = e7;
                                str2 = "maxConversationId";
                            }
                            try {
                                cqbdVarC.I("Pending backup");
                                cqbdVarC.y("Keys", iH);
                                cqbdVarC.y("Participants", iH6);
                                cqbdVarC.y("Conversations", iH5);
                                cqbdVarC.y("Messages", iH2);
                                cqbdVarC.y("Media", iH3);
                                cqbdVarC.y("ProfileImages", iH4);
                                cqbdVarC.y("PendingCmsNotifications", iH9);
                                cqbdVarC.y("PendingGwqWork", iH7);
                                cqbdVarC.y("FailedGwqWork", iH8);
                                cqbdVarC.y("PendingPwqWork", iA2);
                                cqbdVarC.r();
                            } catch (Exception e8) {
                                e = e8;
                                byjx.a.e().s(e);
                                bykf bykfVar222 = byqiVar.c;
                                iA = 20 - bykfVar222.a();
                                int i522 = byqiVar.d;
                                if (iA > 0) {
                                }
                                int i622 = byqiVar.e;
                                int i722 = byqiVar.f;
                                if (i3 > 0) {
                                }
                                int i822 = i622;
                                int i922 = i722;
                                long j522 = byqiVar.g;
                                if (i3 > 0) {
                                }
                                long j622 = byqiVar.h;
                                if (i3 > 0) {
                                }
                                long j722 = j622;
                                long j822 = byqiVar.j;
                                if (i3 > 0) {
                                }
                                byfzVar = new byfz(i3 < iA ? z : false, i2, i822, i922, j4, j722, j822);
                                pzn pznVar22 = new pzn();
                                pznVar22.g("account_id", efwoVar.a());
                                pznVar22.g("runsCount", i + 1);
                                pznVar22.g("maxBackupKeyIndex", byfzVar.b);
                                pznVar22.g("maxKeyType", byfzVar.c);
                                pznVar22.g("maxKeyIndex", byfzVar.d);
                                pznVar22.h("maxParticipantId", byfzVar.e);
                                pznVar22.h(str2, byfzVar.f);
                                pznVar22.h("maxMessageId", j2);
                                pznVar22.h(str, byfzVar.g);
                                final long j922 = j;
                                pznVar22.h("backup_start_time_millis", j922);
                                pzs pzsVarA22 = pznVar22.a();
                                if (byfzVar.a) {
                                }
                            }
                        } catch (Exception e9) {
                            e = e9;
                            str2 = "maxConversationId";
                            j2 = jK3;
                            byjx.a.e().s(e);
                            bykf bykfVar2222 = byqiVar.c;
                            iA = 20 - bykfVar2222.a();
                            int i5222 = byqiVar.d;
                            if (iA > 0) {
                            }
                            int i6222 = byqiVar.e;
                            int i7222 = byqiVar.f;
                            if (i3 > 0) {
                            }
                            int i8222 = i6222;
                            int i9222 = i7222;
                            long j5222 = byqiVar.g;
                            if (i3 > 0) {
                            }
                            long j6222 = byqiVar.h;
                            if (i3 > 0) {
                            }
                            long j7222 = j6222;
                            long j8222 = byqiVar.j;
                            if (i3 > 0) {
                            }
                            byfzVar = new byfz(i3 < iA ? z : false, i2, i8222, i9222, j4, j7222, j8222);
                            pzn pznVar222 = new pzn();
                            pznVar222.g("account_id", efwoVar.a());
                            pznVar222.g("runsCount", i + 1);
                            pznVar222.g("maxBackupKeyIndex", byfzVar.b);
                            pznVar222.g("maxKeyType", byfzVar.c);
                            pznVar222.g("maxKeyIndex", byfzVar.d);
                            pznVar222.h("maxParticipantId", byfzVar.e);
                            pznVar222.h(str2, byfzVar.f);
                            pznVar222.h("maxMessageId", j2);
                            pznVar222.h(str, byfzVar.g);
                            final long j9222 = j;
                            pznVar222.h("backup_start_time_millis", j9222);
                            pzs pzsVarA222 = pznVar222.a();
                            if (byfzVar.a) {
                            }
                        }
                    } else {
                        cmsInitialBackupSchedulerWorker = cmsInitialBackupSchedulerWorker2;
                        j = jB;
                        str = "maxMessageTimestamp";
                        i = iA3;
                        str2 = "maxConversationId";
                        j2 = jK3;
                        j3 = 0;
                    }
                    bykf bykfVar22222 = byqiVar.c;
                    iA = 20 - bykfVar22222.a();
                    int i52222 = byqiVar.d;
                    if (iA > 0) {
                        if (i52222 < 0) {
                            byfyVar2 = new byfy(2, 0, iA);
                        } else {
                            bnbw bnbwVarA2 = bncb.a();
                            bnbwVarA2.A("getCmsBackupKeysToBackup");
                            bnca bncaVar = new bnca();
                            bncaVar.e(2);
                            bncaVar.d(i52222);
                            bncaVar.b();
                            bnbwVarA2.d(bncaVar);
                            bnbwVarA2.c(new bnbt(bncb.c.a));
                            bnbwVarA2.y(iA);
                            ekgb ekgbVarZ = bnbwVarA2.b().z();
                            if (ekgbVarZ.isEmpty()) {
                                byfyVar2 = new byfy(2, 0, iA);
                            } else {
                                int size = ekgbVarZ.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    bnar bnarVar = (bnar) ekgbVarZ.get(i10);
                                    byqiVar.e(7, String.valueOf(bnarVar.k()), byrx.c(bnarVar.m()));
                                }
                                cqbd cqbdVarA3 = byqi.b.a();
                                cqbdVarA3.I("Enqueued bk");
                                cqbdVarA3.y("tableType", 7);
                                cqbdVarA3.y("count", ekgbVarZ.size());
                                cqbdVarA3.r();
                                bnar bnarVar2 = (bnar) ekis.j(ekgbVarZ);
                                byfyVar2 = new byfy(bnarVar2.m(), bnarVar2.k(), iA - ekgbVarZ.size());
                            }
                        }
                        int i11 = byfyVar2.b - 1;
                        i3 = byfyVar2.c;
                        i2 = i11;
                    } else {
                        i2 = i52222;
                        i3 = iA;
                    }
                    int i62222 = byqiVar.e;
                    int i72222 = byqiVar.f;
                    if (i3 > 0) {
                        if (i72222 < 0) {
                            byfyVar = new byfy(0, 0, i3);
                        } else {
                            bnbw bnbwVarA3 = bncb.a();
                            bnbwVarA3.A("CmsInitialBackupScheduler#getCmsKeysToBackup");
                            bnbwVarA3.d(byqiVar.a());
                            bnbf bnbfVar = bncb.c;
                            bnbwVarA3.c(new bnbt(bnbfVar.c), new bnbt(bnbfVar.a));
                            bnbwVarA3.y(i3);
                            ekgb ekgbVarZ2 = bnbwVarA3.b().z();
                            if (ekgbVarZ2.isEmpty()) {
                                byfyVar = new byfy(0, 0, i3);
                            } else {
                                int size2 = ekgbVarZ2.size();
                                for (int i12 = 0; i12 < size2; i12++) {
                                    bnar bnarVar3 = (bnar) ekgbVarZ2.get(i12);
                                    byqiVar.e(7, String.valueOf(bnarVar3.k()), byrx.c(bnarVar3.m()));
                                }
                                cqbd cqbdVarA4 = byqi.b.a();
                                cqbdVarA4.I("Enqueued");
                                cqbdVarA4.y("tableType", 7);
                                cqbdVarA4.y("count", ekgbVarZ2.size());
                                cqbdVarA4.r();
                                bnar bnarVar4 = (bnar) ekis.j(ekgbVarZ2);
                                byfyVar = new byfy(bnarVar4.m(), bnarVar4.k(), i3 - ekgbVarZ2.size());
                            }
                        }
                        i72222 = byfyVar.b - 1;
                        i62222 = byfyVar.a;
                        i3 = byfyVar.c;
                    }
                    int i82222 = i62222;
                    int i92222 = i72222;
                    long j52222 = byqiVar.g;
                    if (i3 > 0) {
                        if (j52222 < j3) {
                            byfxVar3 = new byfx(j3, i3);
                        } else {
                            bsbo bsboVarE3 = ParticipantsTable.e();
                            bsboVarE3.A("+getParticipantsToBackup");
                            bsboVarE3.g(byqiVar.d());
                            bsboVarE3.d(new bsbl(ParticipantsTable.c.a, false));
                            bsboVarE3.y(i3);
                            ekgb ekgbVarZ3 = bsboVarE3.b().z();
                            if (ekgbVarZ3.isEmpty()) {
                                byfxVar3 = new byfx(0L, i3);
                            } else {
                                int size3 = ekgbVarZ3.size();
                                for (int i13 = 0; i13 < size3; i13++) {
                                    byqiVar.e(3, ((ParticipantsTable.BindData) ekgbVarZ3.get(i13)).R(), bzas.a(17));
                                }
                                i4 = 17;
                                cqbd cqbdVarA5 = byqi.b.a();
                                cqbdVarA5.I("Enqueued");
                                cqbdVarA5.y("tableType", 3);
                                cqbdVarA5.y("count", ekgbVarZ3.size());
                                cqbdVarA5.r();
                                byfxVar3 = new byfx(Long.parseLong(((ParticipantsTable.BindData) ekis.j(ekgbVarZ3)).R()), i3 - ekgbVarZ3.size());
                                j4 = byfxVar3.a - 1;
                                i3 = byfxVar3.b;
                            }
                        }
                        i4 = 17;
                        j4 = byfxVar3.a - 1;
                        i3 = byfxVar3.b;
                    } else {
                        i4 = 17;
                        j4 = j52222;
                    }
                    long j62222 = byqiVar.h;
                    if (i3 > 0) {
                        if (j62222 < 0) {
                            byfxVar2 = new byfx(0L, i3);
                        } else {
                            botb botbVarE2 = botm.e();
                            botbVarE2.A("+CmsInitialBackupScheduler#getConversationsToBackup");
                            botbVarE2.h(byqiVar.b());
                            botbVarE2.e(new bosy(botm.c.a, false));
                            botbVarE2.y(i3);
                            ekgb ekgbVarZ4 = botbVarE2.b().z();
                            if (ekgbVarZ4.isEmpty()) {
                                byfxVar2 = new byfx(0L, i3);
                            } else {
                                int size4 = ekgbVarZ4.size();
                                for (int i14 = 0; i14 < size4; i14++) {
                                    byqiVar.e(2, ((bojh) ekgbVarZ4.get(i14)).C().a(), bzas.a(i4));
                                }
                                cqbd cqbdVarA6 = byqi.b.a();
                                cqbdVarA6.I("Enqueued");
                                cqbdVarA6.y("tableType", 2);
                                cqbdVarA6.y("count", ekgbVarZ4.size());
                                cqbdVarA6.r();
                                byfxVar2 = new byfx(Long.parseLong(((bojh) ekis.j(ekgbVarZ4)).C().a()), i3 - ekgbVarZ4.size());
                            }
                        }
                        j62222 = byfxVar2.a - 1;
                        i3 = byfxVar2.b;
                    }
                    long j72222 = j62222;
                    long j82222 = byqiVar.j;
                    if (i3 > 0) {
                        if (byqiVar.i < 0) {
                            byfxVar = new byfx(0L, i3);
                        } else {
                            brdr brdrVarD2 = MessagesTable.d();
                            brdrVarD2.A("+getMessagesToBackup2");
                            brdrVarD2.g(byqiVar.c());
                            brdrVarD2.d(new brdo(MessagesTable.c.i, false));
                            brdrVarD2.y(i3);
                            ekgb ekgbVarZ5 = brdrVarD2.b().z();
                            if (ekgbVarZ5.isEmpty()) {
                                byfxVar = new byfx(0L, i3);
                            } else {
                                int size5 = ekgbVarZ5.size();
                                for (int i15 = 0; i15 < size5; i15++) {
                                    byqiVar.e(1, ((MessagesTable.BindData) ekgbVarZ5.get(i15)).E().b(), bzas.a(i4));
                                }
                                z = true;
                                cqbd cqbdVarA7 = byqi.b.a();
                                cqbdVarA7.I("Enqueued");
                                cqbdVarA7.y("tableType", 1);
                                cqbdVarA7.y("count", ekgbVarZ5.size());
                                cqbdVarA7.r();
                                byfxVar = new byfx(((MessagesTable.BindData) ekis.j(ekgbVarZ5)).w(), i3 - ekgbVarZ5.size());
                                j82222 = byfxVar.a;
                                i3 = byfxVar.b;
                            }
                        }
                        z = true;
                        j82222 = byfxVar.a;
                        i3 = byfxVar.b;
                    } else {
                        z = true;
                    }
                    byfzVar = new byfz(i3 < iA ? z : false, i2, i82222, i92222, j4, j72222, j82222);
                    pzn pznVar2222 = new pzn();
                    pznVar2222.g("account_id", efwoVar.a());
                    pznVar2222.g("runsCount", i + 1);
                    pznVar2222.g("maxBackupKeyIndex", byfzVar.b);
                    pznVar2222.g("maxKeyType", byfzVar.c);
                    pznVar2222.g("maxKeyIndex", byfzVar.d);
                    pznVar2222.h("maxParticipantId", byfzVar.e);
                    pznVar2222.h(str2, byfzVar.f);
                    pznVar2222.h("maxMessageId", j2);
                    pznVar2222.h(str, byfzVar.g);
                    final long j92222 = j;
                    pznVar2222.h("backup_start_time_millis", j92222);
                    pzs pzsVarA2222 = pznVar2222.a();
                    if (byfzVar.a) {
                        cqbd cqbdVarC2 = CmsInitialBackupSchedulerWorker.e.c();
                        cqbdVarC2.I("New work queued");
                        cqbdVarC2.y("attemptCount", i);
                        cqbdVarC2.r();
                        cmsInitialBackupSchedulerWorker.l(efwoVar, pzsVarA2222);
                        return eijx.e(new qao());
                    }
                    final CmsInitialBackupSchedulerWorker cmsInitialBackupSchedulerWorker3 = cmsInitialBackupSchedulerWorker;
                    final int i16 = i;
                    bnbw bnbwVarA4 = bncb.a();
                    bnbwVarA4.A("isInitialBackupDone#cms");
                    bnbwVarA4.d(byqiVar.a());
                    int iH10 = bnbwVarA4.b().h();
                    bsbo bsboVarE4 = ParticipantsTable.e();
                    bsboVarE4.A("isInitialBackupDone#participants");
                    bsboVarE4.g(byqiVar.d());
                    int iH11 = bsboVarE4.b().h();
                    botb botbVarE3 = botm.e();
                    botbVarE3.A("isInitialBackupDone#conversations");
                    botbVarE3.h(byqiVar.b());
                    int iH12 = botbVarE3.b().h();
                    brdr brdrVarD3 = MessagesTable.d();
                    brdrVarD3.A("isInitialBackupDone#messages");
                    brdrVarD3.g(byqiVar.c());
                    int iH13 = brdrVarD3.b().h();
                    if (iH10 == 0 && iH11 == 0 && iH12 == 0 && iH13 == 0 && bykfVar22222.a() == 0) {
                        cmsInitialBackupSchedulerWorker3.k.d();
                        ((ajfo) cmsInitialBackupSchedulerWorker3.j.b()).g(dzubVarA, ajfo.E);
                        return aVar.fu().g().h(new ejvr() { // from class: byqk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                long j10 = j92222;
                                CmsInitialBackupSchedulerWorker cmsInitialBackupSchedulerWorker4 = cmsInitialBackupSchedulerWorker3;
                                Duration durationOfMillis = j10 != -1 ? Duration.ofMillis(cmsInitialBackupSchedulerWorker4.l.f().toEpochMilli() - j10) : Duration.ZERO;
                                int i17 = i16;
                                aukz aukzVar = cmsInitialBackupSchedulerWorker4.i;
                                emec emecVar = emec.BACKUP;
                                emcw emcwVar = (emcw) emcx.a.createBuilder();
                                emec emecVarC = aukzVar.c(emecVar);
                                emcwVar.copyOnWrite();
                                emcx emcxVar = (emcx) emcwVar.instance;
                                emcxVar.c = emecVarC.s;
                                emcxVar.b |= 1;
                                long millis = durationOfMillis.toMillis();
                                emcwVar.copyOnWrite();
                                emcx emcxVar2 = (emcx) emcwVar.instance;
                                emcxVar2.b |= 8;
                                emcxVar2.f = millis;
                                emcwVar.copyOnWrite();
                                emcx emcxVar3 = (emcx) emcwVar.instance;
                                emcxVar3.d = 2;
                                emcxVar3.b = 2 | emcxVar3.b;
                                emcn emcnVar = emcn.NO_FAILURE;
                                emcwVar.copyOnWrite();
                                emcx emcxVar4 = (emcx) emcwVar.instance;
                                emcxVar4.e = emcnVar.bs;
                                emcxVar4.b |= 4;
                                emcwVar.a(aukzVar.b());
                                aukzVar.m((emcx) emcwVar.build());
                                cqbd cqbdVarC3 = CmsInitialBackupSchedulerWorker.e.c();
                                cqbdVarC3.I("Sync complete");
                                cqbdVarC3.y("attemptCount", i17);
                                cqbdVarC3.z("backupDurationInMillis", durationOfMillis.toMillis());
                                cqbdVarC3.r();
                                return new qao();
                            }
                        }, eoqg.a);
                    }
                    cqbd cqbdVarC3 = CmsInitialBackupSchedulerWorker.e.c();
                    cqbdVarC3.I("Still processing existing items");
                    cqbdVarC3.y("attemptCount", i16);
                    cqbdVarC3.r();
                    cmsInitialBackupSchedulerWorker3.l(efwoVar, pzsVarA2222);
                    return eijx.e(new qao());
                }
            }, this.n);
            ejvr ejvrVar = new ejvr() { // from class: byqm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    CmsInitialBackupSchedulerWorker.e.s("Account not linked", (axkg) obj);
                    return new qam();
                }
            };
            eoqg eoqgVar = eoqg.a;
            eiju eijuVarF = eijuVarI.e(axkg.class, ejvrVar, eoqgVar).f(Throwable.class, new eooz() { // from class: byqn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    cqce cqceVar = CmsInitialBackupSchedulerWorker.e;
                    return eijx.e(new qan());
                }
            }, eoqgVar);
            eiehVarC.close();
            return eijuVarF;
        } catch (Throwable th) {
            try {
                eiehVarC.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qaq
    public final void d() {
        cqbd cqbdVarA = e.a();
        cqbdVarA.I("Stopped.");
        cqbdVarA.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(efwo efwoVar, pzs pzsVar) {
        pzh pzhVar = new pzh();
        pzhVar.c(4);
        pzj pzjVarA = pzhVar.a();
        qau qauVar = new qau(CmsInitialBackupSchedulerWorker.class);
        qauVar.d("CmsPwqInitWorkRequest");
        qauVar.d(String.valueOf(efwoVar.a()));
        qauVar.f(pza.b, 1L, TimeUnit.SECONDS);
        qauVar.g(pzjVarA);
        qauVar.j(pzsVar);
        qauVar.h(f.getSeconds(), TimeUnit.SECONDS);
        qbq.a(this.g).g("CmsInitialWork", pzz.a, (qav) qauVar.b());
    }
}
