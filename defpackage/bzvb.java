package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.time.Instant;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzvb implements caar {
    public final aurx b;
    private final Context d;
    private final fcsu e;
    private final fcsu f;
    private final dqsn g;
    private final bzsn h;
    private final bahv i;
    private final aukz j;
    private final cogw k;
    private final apou l;
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor");
    public static final List a = fcva.g(cpyi.SUCCEED_VIA_BATCH_BACKUP, cpyi.MERGED_FROM_CMS);

    /* compiled from: PG */
    public interface a {
        bzrq cd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzvb(Context context, fcsu fcsuVar, fcsu fcsuVar2, dqsn dqsnVar, aurx aurxVar, bzsn bzsnVar, bahv bahvVar, aukz aukzVar, cogw cogwVar, apou apouVar) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        dqsnVar.getClass();
        aurxVar.getClass();
        bahvVar.getClass();
        aukzVar.getClass();
        cogwVar.getClass();
        apouVar.getClass();
        this.d = context;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = dqsnVar;
        this.b = aurxVar;
        this.h = bzsnVar;
        this.i = bahvVar;
        this.j = aukzVar;
        this.k = cogwVar;
        this.l = apouVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object h() {
        emcy emcyVar = (emcy) emcz.a.createBuilder();
        emcyVar.getClass();
        emly.g(2, emcyVar);
        emly.d(0L, emcyVar);
        emly.c(0.0d, emcyVar);
        emly.e(emec.MEDIA_BACKUP, emcyVar);
        emly.b(true, emcyVar);
        this.j.o(emly.a(emcyVar));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((bzzx) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        bzvd bzvdVar;
        Object obj;
        Class cls;
        if (fcxyVar instanceof bzvd) {
            bzvdVar = (bzvd) fcxyVar;
            int i2 = bzvdVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzvdVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bzvdVar = new bzvd(this, fcxyVar);
            }
        }
        Object obj2 = bzvdVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = bzvdVar.d;
        if (i3 == 0) {
            fctl.b(obj2);
            Context context = this.d;
            eiju eijuVarB = ((axlf) this.f.b()).b(i);
            bzvdVar.a = context;
            bzvdVar.e = a.class;
            bzvdVar.d = 1;
            Object objC = fdxs.c(eijuVarB, bzvdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = context;
            obj2 = objC;
            cls = a.class;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cls = bzvdVar.e;
            obj = bzvdVar.a;
            fctl.b(obj2);
        }
        return ((a) ehlh.a((Context) obj, cls, (efwo) obj2)).cd();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessagesTable.BindData bindData, int i, evvp evvpVar, fcxy fcxyVar) throws Throwable {
        bzvf bzvfVar;
        MessageIdType messageIdType;
        MessageIdType messageIdType2;
        evvp evvpVar2;
        MessageCoreData messageCoreData;
        MessageCoreData messageCoreData2;
        evvp evvpVar3;
        int i2 = i;
        if (fcxyVar instanceof bzvf) {
            bzvfVar = (bzvf) fcxyVar;
            int i3 = bzvfVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bzvfVar.e = i3 - Integer.MIN_VALUE;
            } else {
                bzvfVar = new bzvf(this, fcxyVar);
            }
        }
        Object objB = bzvfVar.c;
        Object obj = fcyl.a;
        int i4 = bzvfVar.e;
        if (i4 == 0) {
            fctl.b(objB);
            MessageIdType messageIdTypeE = bindData.E();
            MessageCoreData messageCoreDataW = ((baxe) this.e.b()).w(messageIdTypeE);
            ekrw ekrwVarH = c.h();
            ekrwVarH.X(eksq.a, "BugleCmsMediaBackup");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "queueMediaUpload", 284, "CmsMediaUploadQueuerWorkItemProcessor.kt")).C("%s Queuing message ID = %s for media upload", "CmsMediaUploadQueuerWorkItemProcessor:", messageIdTypeE.a);
            try {
                bzvfVar.f = evvpVar;
                bzvfVar.g = messageIdTypeE;
                bzvfVar.b = messageCoreDataW;
                bzvfVar.a = i2;
                bzvfVar.e = 1;
                Object objB2 = b(i2, bzvfVar);
                if (objB2 != obj) {
                    messageIdType2 = messageIdTypeE;
                    objB = objB2;
                    evvpVar2 = evvpVar;
                    messageCoreData = messageCoreDataW;
                }
                return obj;
            } catch (Exception e) {
                e = e;
                messageIdType = messageIdTypeE;
                ekrw ekrwVarJ = c.j();
                ekrwVarJ.X(eksq.a, "BugleCmsMediaBackup");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "queueMediaUpload", 302, "CmsMediaUploadQueuerWorkItemProcessor.kt")).C("%s Exception when queuing media upload for message ID = %s", "CmsMediaUploadQueuerWorkItemProcessor:", messageIdType.a);
                return false;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = bzvfVar.b;
            messageIdType = bzvfVar.g;
            evvpVar3 = bzvfVar.f;
            try {
                fctl.b(objB);
                messageCoreData2 = obj2;
                ((bzrq) objB).f(messageCoreData2, true, evvpVar3);
                return true;
            } catch (Exception e2) {
                e = e2;
                ekrw ekrwVarJ2 = c.j();
                ekrwVarJ2.X(eksq.a, "BugleCmsMediaBackup");
                ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "queueMediaUpload", 302, "CmsMediaUploadQueuerWorkItemProcessor.kt")).C("%s Exception when queuing media upload for message ID = %s", "CmsMediaUploadQueuerWorkItemProcessor:", messageIdType.a);
                return false;
            }
        }
        i2 = bzvfVar.a;
        Object obj3 = bzvfVar.b;
        messageIdType2 = bzvfVar.g;
        evvpVar2 = bzvfVar.f;
        try {
            fctl.b(objB);
            messageCoreData = obj3;
        } catch (Exception e3) {
            e = e3;
            messageIdType = messageIdType2;
            ekrw ekrwVarJ22 = c.j();
            ekrwVarJ22.X(eksq.a, "BugleCmsMediaBackup");
            ((ekrd) ((ekrd) ekrwVarJ22).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "queueMediaUpload", 302, "CmsMediaUploadQueuerWorkItemProcessor.kt")).C("%s Exception when queuing media upload for message ID = %s", "CmsMediaUploadQueuerWorkItemProcessor:", messageIdType.a);
            return false;
        }
        ((bzrq) objB).g(messageCoreData, true, evvpVar2);
        bzvfVar.f = evvpVar2;
        bzvfVar.g = messageIdType2;
        bzvfVar.b = messageCoreData;
        bzvfVar.e = 2;
        objB = b(i2, bzvfVar);
        if (objB != obj) {
            messageCoreData2 = messageCoreData;
            messageIdType = messageIdType2;
            evvpVar3 = evvpVar2;
            ((bzrq) objB).f(messageCoreData2, true, evvpVar3);
            return true;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return f((bzzx) obj2, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(String str, cpyj cpyjVar, aumq aumqVar, bzrq bzrqVar, evvp evvpVar) {
        try {
            ekrw ekrwVarH = c.h();
            ekrwVarH.X(eksq.a, "BugleCmsMediaBackup");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "enqueueSinglePartIdForMediaBackup", 236, "CmsMediaUploadQueuerWorkItemProcessor.kt")).I("%s Queuing part ID = %s of type %s for media upload", "CmsMediaUploadQueuerWorkItemProcessor:", str, cpyjVar);
            if (this.l.a()) {
                bzrqVar.d(str, cpyjVar, true, aumqVar.d, bzvc.a(aumqVar), 0, evvpVar);
                return true;
            }
            bzrqVar.c(str, cpyjVar, true, aumqVar.d, bzvc.a(aumqVar), 0);
            return true;
        } catch (Exception e) {
            ekrw ekrwVarI = c.i();
            ekrwVarI.X(eksq.a, "BugleCmsMediaBackup");
            ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "enqueueSinglePartIdForMediaBackup", 271, "CmsMediaUploadQueuerWorkItemProcessor.kt")).D("%s Exception when queuing media upload for part ID = %s", "CmsMediaUploadQueuerWorkItemProcessor:", str);
            return false;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x02c8, code lost:
    
        if (h() == r8) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0307, code lost:
    
        if (r0 == r8) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0337, code lost:
    
        if (g(3, r3, r4, true, r6, r7) != r8) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a9 A[Catch: all -> 0x035d, LOOP:2: B:62:0x02a3->B:64:0x02a9, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x035d, blocks: (B:61:0x02a0, B:62:0x02a3, B:64:0x02a9), top: B:111:0x02a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x033a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0307 -> B:83:0x030a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bzzx bzzxVar, fcxy fcxyVar) throws Throwable {
        bzve bzveVar;
        bzve bzveVar2;
        Object obj;
        String str;
        bzzx bzzxVar2;
        evvp evvpVarC;
        evvp evvpVar;
        ArrayList arrayList;
        dqqj dqqjVarP;
        brap brapVar;
        bzzx bzzxVar3;
        ArrayList arrayList2;
        final evvp evvpVar2;
        fdcg fdcgVar;
        String str2;
        fdcg fdcgVar2;
        fdcg fdcgVar3;
        bzzx bzzxVar4;
        evvp evvpVar3;
        int i;
        int i2;
        int i3;
        bzzx bzzxVar5;
        evvp evvpVar4;
        Iterator it;
        int i4;
        int i5;
        if (fcxyVar instanceof bzve) {
            bzveVar = (bzve) fcxyVar;
            int i6 = bzveVar.g;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bzveVar.g = i6 - Integer.MIN_VALUE;
            } else {
                bzveVar = new bzve(this, fcxyVar);
            }
        }
        bzve bzveVar3 = bzveVar;
        Object objC = bzveVar3.e;
        Object obj2 = fcyl.a;
        String str3 = "CmsMediaUploadQueuerWorkItemProcessor:";
        String str4 = "processCmsWorkItem";
        switch (bzveVar3.g) {
            case 0:
                bzveVar2 = bzveVar3;
                obj = "CmsMediaUploadQueuerWorkItemProcessor:";
                str = "processCmsWorkItem";
                fctl.b(objC);
                eiju eijuVarB = this.b.B(new Function() { // from class: auoh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        aumg aumgVar = (aumg) obj3;
                        aumgVar.copyOnWrite();
                        aumq aumqVar = (aumq) aumgVar.instance;
                        aumq aumqVar2 = aumq.a;
                        aumqVar.P = null;
                        aumqVar.c &= -1025;
                        return aumgVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bzzxVar2 = bzzxVar;
                bzveVar2.a = bzzxVar2;
                bzveVar2.g = 1;
                if (fdxs.c(eijuVarB, bzveVar2) != obj2) {
                    if (this.l.a()) {
                        evvpVarC = evxc.c(this.k.f().toEpochMilli());
                    } else {
                        Instant instantF = this.k.f();
                        instantF.getClass();
                        evvpVarC = evxd.b(instantF);
                    }
                    evvpVar = evvpVarC;
                    brdr brdrVarD = MessagesTable.d();
                    brdrVarD.A("getNonUploadedMediaQueryBuilder");
                    brdrVarD.h(new Function() { // from class: bzuy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            brec brecVar = (brec) obj3;
                            brecVar.j(bzvb.a);
                            return brecVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bsje bsjeVarC = PartsTable.c();
                    bsjeVarC.A("getNonUploadedMediaQueryBuilder");
                    bsjeVarC.h(new Function() { // from class: bzuz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            bsjl bsjlVar = (bsjl) obj3;
                            List list = bzvb.a;
                            bsjlVar.h(le.f);
                            bsjlVar.x();
                            bsjlVar.z(Uri.EMPTY);
                            bsjlVar.b(new Function() { // from class: bzuw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj4) {
                                    bsjl bsjlVar2 = (bsjl) obj4;
                                    List list2 = bzvb.a;
                                    bsjlVar2.e();
                                    return bsjlVar2;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            }, new Function() { // from class: bzux
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj4) {
                                    bsjl bsjlVar2 = (bsjl) obj4;
                                    List list2 = bzvb.a;
                                    bsjlVar2.c();
                                    return bsjlVar2;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            return bsjlVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brdr brdrVar = (brdr) brdrVarD.j(dqts.i(bsjeVarC.b(), PartsTable.d.b, MessagesTable.c.a));
                    brdrVar.s();
                    brdrVar.f(new Function() { // from class: bzva
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            bran branVar = (bran) obj3;
                            List list = bzvb.a;
                            branVar.getClass();
                            return branVar.a;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brdrVar.A("CmsMediaUploadQueuerWorkItemProcessor#getNonUploadedMediaQueryBuilder");
                    brdp brdpVarB = brdrVar.b();
                    arrayList = new ArrayList();
                    dqqjVarP = brdpVarB.p();
                    try {
                        brapVar = (brap) dqqjVarP;
                        while (brapVar.moveToNext()) {
                            arrayList.add(brapVar.cQ());
                        }
                        fczl.a(dqqjVarP, null);
                        if (!arrayList.isEmpty()) {
                            bzveVar2.a = bzzxVar2;
                            bzveVar2.b = evvpVar;
                            bzveVar2.c = arrayList;
                            bzveVar2.g = 5;
                            break;
                        }
                        bzzxVar3 = bzzxVar2;
                        arrayList2 = arrayList;
                        int i7 = 0;
                        if (!(arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
                            bzveVar3 = bzveVar2;
                            if (i7 <= 0) {
                            }
                            i5 = i4;
                            ekrw ekrwVarH = c.h();
                            ekrwVarH.X(eksq.a, "BugleCmsMediaBackup");
                            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", str, 221, "CmsMediaUploadQueuerWorkItemProcessor.kt")).B("%s %s media messages were queued for upload.", obj, i5);
                            return cbcw.i();
                        }
                        Iterator it2 = arrayList2.iterator();
                        i3 = 0;
                        bzveVar3 = bzveVar2;
                        bzzxVar5 = bzzxVar3;
                        evvpVar4 = evvpVar;
                        it = it2;
                        if (!it.hasNext()) {
                            MessagesTable.BindData bindData = (MessagesTable.BindData) it.next();
                            int i8 = bzzxVar5.c;
                            evvpVar4.getClass();
                            bzveVar3.a = bzzxVar5;
                            bzveVar3.b = evvpVar4;
                            bzveVar3.c = it;
                            bzveVar3.d = i3;
                            bzveVar3.g = 6;
                            objC = c(bindData, i8, evvpVar4, bzveVar3);
                            break;
                        } else {
                            evvpVar = evvpVar4;
                            bzzxVar3 = bzzxVar5;
                            i7 = i3;
                            if (i7 <= 0) {
                                evvpVar.getClass();
                                int i9 = bzzxVar3.c;
                                bzveVar3.a = null;
                                bzveVar3.b = null;
                                bzveVar3.c = null;
                                bzveVar3.d = i7;
                                bzveVar3.g = 7;
                                i4 = i7;
                                break;
                            } else {
                                i4 = i7;
                            }
                            i5 = i4;
                            ekrw ekrwVarH2 = c.h();
                            ekrwVarH2.X(eksq.a, "BugleCmsMediaBackup");
                            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", str, 221, "CmsMediaUploadQueuerWorkItemProcessor.kt")).B("%s %s media messages were queued for upload.", obj, i5);
                            return cbcw.i();
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return obj2;
            case 1:
                bzveVar2 = bzveVar3;
                obj = "CmsMediaUploadQueuerWorkItemProcessor:";
                str = "processCmsWorkItem";
                bzzxVar2 = (bzzx) bzveVar2.a;
                fctl.b(objC);
                if (this.l.a()) {
                }
                evvpVar = evvpVarC;
                brdr brdrVarD2 = MessagesTable.d();
                brdrVarD2.A("getNonUploadedMediaQueryBuilder");
                brdrVarD2.h(new Function() { // from class: bzuy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        brec brecVar = (brec) obj3;
                        brecVar.j(bzvb.a);
                        return brecVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bsje bsjeVarC2 = PartsTable.c();
                bsjeVarC2.A("getNonUploadedMediaQueryBuilder");
                bsjeVarC2.h(new Function() { // from class: bzuz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        bsjl bsjlVar = (bsjl) obj3;
                        List list = bzvb.a;
                        bsjlVar.h(le.f);
                        bsjlVar.x();
                        bsjlVar.z(Uri.EMPTY);
                        bsjlVar.b(new Function() { // from class: bzuw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj4) {
                                bsjl bsjlVar2 = (bsjl) obj4;
                                List list2 = bzvb.a;
                                bsjlVar2.e();
                                return bsjlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: bzux
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj4) {
                                bsjl bsjlVar2 = (bsjl) obj4;
                                List list2 = bzvb.a;
                                bsjlVar2.c();
                                return bsjlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        return bsjlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                brdr brdrVar2 = (brdr) brdrVarD2.j(dqts.i(bsjeVarC2.b(), PartsTable.d.b, MessagesTable.c.a));
                brdrVar2.s();
                brdrVar2.f(new Function() { // from class: bzva
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        bran branVar = (bran) obj3;
                        List list = bzvb.a;
                        branVar.getClass();
                        return branVar.a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                brdrVar2.A("CmsMediaUploadQueuerWorkItemProcessor#getNonUploadedMediaQueryBuilder");
                brdp brdpVarB2 = brdrVar2.b();
                arrayList = new ArrayList();
                dqqjVarP = brdpVarB2.p();
                brapVar = (brap) dqqjVarP;
                while (brapVar.moveToNext()) {
                }
                fczl.a(dqqjVarP, null);
                if (!arrayList.isEmpty()) {
                }
                bzzxVar3 = bzzxVar2;
                arrayList2 = arrayList;
                int i72 = 0;
                if (!(arrayList2 instanceof Collection)) {
                    break;
                }
                Iterator it22 = arrayList2.iterator();
                i3 = 0;
                bzveVar3 = bzveVar2;
                bzzxVar5 = bzzxVar3;
                evvpVar4 = evvpVar;
                it = it22;
                if (!it.hasNext()) {
                }
                break;
            case 2:
                evvpVar2 = (evvp) bzveVar3.b;
                bzzx bzzxVar6 = (bzzx) bzveVar3.a;
                fctl.b(objC);
                bzrq bzrqVar = (bzrq) objC;
                final fdcg fdcgVar4 = new fdcg();
                fdcgVar = new fdcg();
                bsje bsjeVarC3 = PartsTable.c();
                bsjeVarC3.A("getNonUploadedMediaQuery");
                bsjeVarC3.h(new Function() { // from class: bzur
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        bsjl bsjlVar = (bsjl) obj3;
                        List list = bzvb.a;
                        bsjlVar.h(le.f);
                        bsjlVar.x();
                        bsjlVar.z(Uri.EMPTY);
                        bsjlVar.b(new Function() { // from class: bzut
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj4) {
                                bsjl bsjlVar2 = (bsjl) obj4;
                                List list2 = bzvb.a;
                                bsjlVar2.e();
                                return bsjlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Function() { // from class: bzuu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj4) {
                                bsjl bsjlVar2 = (bsjl) obj4;
                                List list2 = bzvb.a;
                                bsjlVar2.c();
                                return bsjlVar2;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        return bsjlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                brdr brdrVarD3 = MessagesTable.d();
                brdrVarD3.h(new Function() { // from class: bzus
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        brec brecVar = (brec) obj3;
                        brecVar.j(bzvb.a);
                        return brecVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                bzrq bzrqVar2 = bzrqVar;
                bsje bsjeVar = (bsje) bsjeVarC3.j(dqts.i(brdrVarD3.b(), MessagesTable.c.a, PartsTable.d.b));
                bsjeVar.s();
                bsjeVar.A("CmsMediaUploadQueuerWorkItemProcessor#getNonUploadedMediaQuery");
                dqqjVarP = bsjeVar.b().p();
                try {
                    bsgt bsgtVar = (bsgt) dqqjVarP;
                    while (true) {
                        ArrayList arrayList3 = new ArrayList();
                        final ArrayList arrayList4 = new ArrayList();
                        while (true) {
                            str2 = str3;
                            if (arrayList3.size() + arrayList4.size() < 1000 && bsgtVar.moveToNext()) {
                                String strP = bsgtVar.p();
                                strP.getClass();
                                arrayList3.add(strP);
                                ArrayList arrayList5 = arrayList3;
                                if (this.h.a(this.i.e((PartsTable.BindData) bsgtVar.cQ()))) {
                                    String strP2 = bsgtVar.p();
                                    strP2.getClass();
                                    arrayList4.add(strP2);
                                }
                                str3 = str2;
                                arrayList3 = arrayList5;
                            }
                        }
                        final ArrayList arrayList6 = arrayList3;
                        if (arrayList6.isEmpty() && arrayList4.isEmpty()) {
                            fczl.a(dqqjVarP, null);
                            if (fdcgVar4.a + fdcgVar.a <= 0) {
                                fdcgVar2 = fdcgVar4;
                                ekrw ekrwVarH3 = c.h();
                                ekrwVarH3.X(eksq.a, "BugleCmsMediaBackup");
                                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", str4, 183, "CmsMediaUploadQueuerWorkItemProcessor.kt")).I("%s queued %s full-size and %s compressed blob Ids for upload.", str2, new Integer(fdcgVar2.a), new Integer(fdcgVar.a));
                                return cbcw.i();
                            }
                            bzveVar3.a = bzzxVar6;
                            bzveVar3.b = evvpVar2;
                            bzveVar3.c = fdcgVar4;
                            bzveVar3.h = fdcgVar;
                            bzveVar3.g = 3;
                            if (h() != obj2) {
                                fdcgVar3 = fdcgVar4;
                                bzzxVar4 = bzzxVar6;
                                fdcg fdcgVar5 = fdcgVar;
                                evvpVar3 = evvpVar2;
                                evvpVar3.getClass();
                                i = fdcgVar5.a + fdcgVar3.a;
                                i2 = bzzxVar4.c;
                                bzveVar3.a = fdcgVar3;
                                bzveVar3.b = fdcgVar5;
                                bzveVar3.c = null;
                                bzveVar3.h = null;
                                bzveVar3.g = 4;
                                if (g(3, evvpVar3, i, true, i2, bzveVar3) != obj2) {
                                    fdcgVar = fdcgVar5;
                                    fdcgVar2 = fdcgVar3;
                                    ekrw ekrwVarH32 = c.h();
                                    ekrwVarH32.X(eksq.a, "BugleCmsMediaBackup");
                                    ((ekrd) ekrwVarH32.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", str4, 183, "CmsMediaUploadQueuerWorkItemProcessor.kt")).I("%s queued %s full-size and %s compressed blob Ids for upload.", str2, new Integer(fdcgVar2.a), new Integer(fdcgVar.a));
                                    return cbcw.i();
                                }
                            }
                            return obj2;
                        }
                        bzzx bzzxVar7 = bzzxVar6;
                        bzve bzveVar4 = bzveVar3;
                        final fdcg fdcgVar6 = fdcgVar;
                        String str5 = str4;
                        final bzrq bzrqVar3 = bzrqVar2;
                        this.g.d("CmsMediaDownloadQueuerWorkItemProcessor batch enqueue.", new Runnable() { // from class: bzuv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                evvp evvpVar5;
                                bzrq bzrqVar4;
                                List list = arrayList6;
                                bzvb bzvbVar = this.a;
                                aumq aumqVarC = bzvbVar.b.c();
                                Iterator it3 = list.iterator();
                                while (true) {
                                    evvpVar5 = evvpVar2;
                                    bzrqVar4 = bzrqVar3;
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    String str6 = (String) it3.next();
                                    cpyj cpyjVar = cpyj.MEDIA;
                                    evvpVar5.getClass();
                                    if (bzvbVar.e(str6, cpyjVar, aumqVarC, bzrqVar4, evvpVar5)) {
                                        fdcgVar4.a++;
                                    }
                                }
                                for (String str7 : arrayList4) {
                                    cpyj cpyjVar2 = cpyj.COMPRESSED_IMAGE;
                                    evvpVar5.getClass();
                                    if (bzvbVar.e(str7, cpyjVar2, aumqVarC, bzrqVar4, evvpVar5)) {
                                        fdcgVar6.a++;
                                    }
                                }
                            }
                        });
                        bzrqVar2 = bzrqVar3;
                        fdcgVar = fdcgVar6;
                        bzveVar3 = bzveVar4;
                        str3 = str2;
                        bzzxVar6 = bzzxVar7;
                        str4 = str5;
                    }
                } finally {
                }
                break;
            case 3:
                fdcgVar = bzveVar3.h;
                fdcg fdcgVar7 = (fdcg) bzveVar3.c;
                evvpVar2 = (evvp) bzveVar3.b;
                bzzxVar4 = (bzzx) bzveVar3.a;
                fctl.b(objC);
                str2 = "CmsMediaUploadQueuerWorkItemProcessor:";
                fdcgVar3 = fdcgVar7;
                fdcg fdcgVar52 = fdcgVar;
                evvpVar3 = evvpVar2;
                evvpVar3.getClass();
                i = fdcgVar52.a + fdcgVar3.a;
                i2 = bzzxVar4.c;
                bzveVar3.a = fdcgVar3;
                bzveVar3.b = fdcgVar52;
                bzveVar3.c = null;
                bzveVar3.h = null;
                bzveVar3.g = 4;
                if (g(3, evvpVar3, i, true, i2, bzveVar3) != obj2) {
                }
                return obj2;
            case 4:
                fdcgVar = (fdcg) bzveVar3.b;
                fdcgVar2 = (fdcg) bzveVar3.a;
                fctl.b(objC);
                str2 = "CmsMediaUploadQueuerWorkItemProcessor:";
                ekrw ekrwVarH322 = c.h();
                ekrwVarH322.X(eksq.a, "BugleCmsMediaBackup");
                ((ekrd) ekrwVarH322.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", str4, 183, "CmsMediaUploadQueuerWorkItemProcessor.kt")).I("%s queued %s full-size and %s compressed blob Ids for upload.", str2, new Integer(fdcgVar2.a), new Integer(fdcgVar.a));
                return cbcw.i();
            case 5:
                arrayList2 = (ArrayList) bzveVar3.c;
                evvpVar = (evvp) bzveVar3.b;
                bzzxVar3 = (bzzx) bzveVar3.a;
                fctl.b(objC);
                bzveVar2 = bzveVar3;
                obj = "CmsMediaUploadQueuerWorkItemProcessor:";
                str = "processCmsWorkItem";
                int i722 = 0;
                if (!(arrayList2 instanceof Collection)) {
                }
                Iterator it222 = arrayList2.iterator();
                i3 = 0;
                bzveVar3 = bzveVar2;
                bzzxVar5 = bzzxVar3;
                evvpVar4 = evvpVar;
                it = it222;
                if (!it.hasNext()) {
                }
                break;
            case 6:
                i3 = bzveVar3.d;
                it = (Iterator) bzveVar3.c;
                evvpVar4 = (evvp) bzveVar3.b;
                bzzxVar5 = (bzzx) bzveVar3.a;
                fctl.b(objC);
                obj = "CmsMediaUploadQueuerWorkItemProcessor:";
                str = "processCmsWorkItem";
                if (((Boolean) objC).booleanValue() && (i3 = i3 + 1) < 0) {
                    fcva.l();
                }
                if (!it.hasNext()) {
                }
                break;
            case 7:
                i5 = bzveVar3.d;
                fctl.b(objC);
                obj = "CmsMediaUploadQueuerWorkItemProcessor:";
                str = "processCmsWorkItem";
                ekrw ekrwVarH22 = c.h();
                ekrwVarH22.X(eksq.a, "BugleCmsMediaBackup");
                ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", str, 221, "CmsMediaUploadQueuerWorkItemProcessor.kt")).B("%s %s media messages were queued for upload.", obj, i5);
                return cbcw.i();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (defpackage.fdxs.c(r0, r3) == r4) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i, evvp evvpVar, int i2, boolean z, int i3, fcxy fcxyVar) throws Throwable {
        bzvg bzvgVar;
        int i4;
        int i5;
        evvp evvpVar2;
        boolean z2;
        if (fcxyVar instanceof bzvg) {
            bzvgVar = (bzvg) fcxyVar;
            int i6 = bzvgVar.e;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bzvgVar.e = i6 - Integer.MIN_VALUE;
            } else {
                bzvgVar = new bzvg(this, fcxyVar);
            }
        }
        Object obj = bzvgVar.c;
        Object obj2 = fcyl.a;
        int i7 = bzvgVar.e;
        try {
        } catch (Exception e) {
            e = e;
            i4 = i;
        }
        if (i7 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = c.h();
            ekrwVarH.X(eksq.a, "BugleCmsMediaBackup");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "queueMediaUploadStageEvent", 322, "CmsMediaUploadQueuerWorkItemProcessor.kt");
            String strA = byja.a(i);
            if (i == 0) {
                throw null;
            }
            ekrdVar.D("%s Queuing request to log media upload stage: %s", "CmsMediaUploadQueuerWorkItemProcessor:", strA);
            bzvgVar.g = i;
            bzvgVar.f = evvpVar;
            i5 = i2;
            bzvgVar.a = i5;
            bzvgVar.b = z;
            bzvgVar.e = 1;
            Object objB = b(i3, bzvgVar);
            if (objB != obj2) {
                evvpVar2 = evvpVar;
                obj = objB;
                i4 = i;
                z2 = z;
            }
            return obj2;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = bzvgVar.g;
            fctl.b(obj);
            return fctx.a;
        }
        z2 = bzvgVar.b;
        i5 = bzvgVar.a;
        evvpVar2 = bzvgVar.f;
        i4 = bzvgVar.g;
        try {
            fctl.b(obj);
        } catch (Exception e2) {
            e = e2;
            ekrw ekrwVarJ = c.j();
            ekrwVarJ.X(eksq.a, "BugleCmsMediaBackup");
            ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/media/queuer/CmsMediaUploadQueuerWorkItemProcessor", "queueMediaUploadStageEvent", 340, "CmsMediaUploadQueuerWorkItemProcessor.kt");
            if (i4 == 0) {
                throw null;
            }
            ekrdVar2.D("%s Exception when queuing request to log media upload stage: %s", "CmsMediaUploadQueuerWorkItemProcessor:", byja.a(i4));
            return fctx.a;
        }
        eiju eijuVarI = ((bzrq) obj).i(i4, evvpVar2, i5, z2);
        bzvgVar.g = i4;
        bzvgVar.f = null;
        bzvgVar.e = 2;
    }
}
