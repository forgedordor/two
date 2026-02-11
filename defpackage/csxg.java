package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.gms.duokit.DuoId;
import com.google.android.gms.duokit.LookupSingleRemoteReachabilityRequest;
import com.google.android.gms.duokit.LookupSingleRemoteReachabilityResponse;
import com.google.android.gms.duokit.RemoteUserReachability;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csxg implements csyy {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/video/BugleVideoCallingReachabilityUpdater");
    public final fcsu b;
    private final dcsx c;
    private final fdjx d;
    private final fcsu e;
    private final fcsu f;
    private final cogw g;
    private final aqcf h;
    private final aqcg i;
    private final fcsu j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csxg(dcsx dcsxVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cogw cogwVar, aqcf aqcfVar, aqcg aqcgVar, fcsu fcsuVar4, fcsu fcsuVar5) {
        dcsxVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        cogwVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.c = dcsxVar;
        this.d = fdjxVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.b = fcsuVar3;
        this.g = cogwVar;
        this.h = aqcfVar;
        this.i = aqcgVar;
        this.j = fcsuVar4;
        this.k = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void d(List list, int i, final Iterable iterable) {
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ParticipantsTable.BindData) it.next()).R());
        }
        final Set setAv = fcva.av(arrayList);
        bsbs bsbsVarF = ParticipantsTable.f();
        bsbsVarF.ap("updateAvailabilityInDb");
        bsbsVarF.S(i);
        bsbsVarF.U(new Function() { // from class: csxa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsbx bsbxVar = (bsbx) obj;
                bsbxVar.m(setAv);
                int iIntValue = ParticipantsTable.i().intValue();
                if (iIntValue < 13050) {
                    dqru.x("video_reachability", iIntValue);
                }
                bsbxVar.ap(new dqpm("participants.video_reachability", 4, bsbx.as(iterable), true));
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        bsbsVarF.b().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r9 != r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, fcxy fcxyVar) throws Throwable {
        csxc csxcVar;
        List list2;
        List list3;
        if (fcxyVar instanceof csxc) {
            csxcVar = (csxc) fcxyVar;
            int i = csxcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                csxcVar.d = i - Integer.MIN_VALUE;
            } else {
                csxcVar = new csxc(this, fcxyVar);
            }
        }
        Object objA = csxcVar.b;
        Object obj = fcyl.a;
        int i2 = csxcVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            dcsx dcsxVar = this.c;
            csxcVar.a = list;
            csxcVar.d = 1;
            objA = csye.a(dcsxVar, csxcVar);
            list2 = list;
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = csxcVar.a;
            fctl.b(objA);
            list3 = obj2;
            d(list3, 7, fcva.g(new Integer(11), new Integer(12), new Integer(7)));
            return fcvo.a;
        }
        Object obj3 = csxcVar.a;
        fctl.b(objA);
        list2 = obj3;
        int iIntValue = ((Number) objA).intValue();
        if (iIntValue == 0) {
            return list2;
        }
        if (iIntValue == 1 || iIntValue == 2) {
            d(list2, 8, fcva.g(new Integer(10), new Integer(8)));
            return fcvo.a;
        }
        csxcVar.a = list2;
        csxcVar.d = 2;
        Object objB = b(list2, csxcVar);
        list3 = list2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:39:0x00b9, B:41:0x00bd], limit reached: 64 */
    /* JADX WARN: Path cross not found for [B:41:0x00bd, B:39:0x00b9], limit reached: 64 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9 A[Catch: Exception -> 0x002e, TRY_LEAVE, TryCatch #0 {Exception -> 0x002e, blocks: (B:12:0x0029, B:37:0x00b0, B:39:0x00b9, B:34:0x0085), top: B:58:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:37:0x00b0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        csxf csxfVar;
        Iterator it;
        MessageCoreData messageCoreDataS;
        MessageIdType messageIdTypeC;
        if (fcxyVar instanceof csxf) {
            csxfVar = (csxf) fcxyVar;
            int i = csxfVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                csxfVar.e = i - Integer.MIN_VALUE;
            } else {
                csxfVar = new csxf(this, fcxyVar);
            }
        }
        Object objA = csxfVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = csxfVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            if (this.h.a() || this.i.a()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj;
                    if (csxb.a(bindData) || bindData.t() == 7) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = csxfVar.b;
        Object obj3 = csxfVar.a;
        try {
            fctl.b(objA);
            Iterator it2 = obj3;
            Object obj4 = obj2;
            RemoteUserReachability remoteUserReachability = ((LookupSingleRemoteReachabilityResponse) objA).a;
            if (remoteUserReachability.b != 2) {
                it = it2;
                if (remoteUserReachability.c == 2) {
                }
                if (it.hasNext()) {
                    ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) it.next();
                    dcsx dcsxVar = this.c;
                    LookupSingleRemoteReachabilityRequest lookupSingleRemoteReachabilityRequest = new LookupSingleRemoteReachabilityRequest();
                    DuoId duoId = new DuoId();
                    duoId.b = bindData2.T();
                    lookupSingleRemoteReachabilityRequest.a = duoId;
                    lookupSingleRemoteReachabilityRequest.b = csyh.c.d;
                    defn defnVarB = dcsxVar.b(lookupSingleRemoteReachabilityRequest);
                    csxfVar.a = it;
                    csxfVar.b = bindData2;
                    csxfVar.e = 1;
                    objA = febo.a(defnVarB, csxfVar);
                    it2 = it;
                    obj4 = bindData2;
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    RemoteUserReachability remoteUserReachability2 = ((LookupSingleRemoteReachabilityResponse) objA).a;
                    if (remoteUserReachability2.b != 2) {
                    }
                }
                return fctx.a;
            }
            if (this.h.a()) {
                final ParticipantsTable.BindData bindData3 = (ParticipantsTable.BindData) obj4;
                if (csxb.a(bindData3)) {
                    ((csyz) this.e.b()).b(bindData3);
                    obj4.getClass();
                    botb botbVarE = botm.e();
                    bopq bopqVar = botm.c.a;
                    botbVarE.c(bopqVar);
                    botbVarE.i(new Function() { // from class: cswy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj5) {
                            botl botlVar = (botl) obj5;
                            botlVar.j(0);
                            return botlVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    boca bocaVarA = bocg.a();
                    bocaVarA.d(new Function() { // from class: cswz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj5) {
                            bocf bocfVar = (bocf) obj5;
                            String strR = bindData3.R();
                            strR.getClass();
                            bocfVar.c(Long.parseLong(strR));
                            return bocfVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    ekgb ekgbVarG = ((botb) botbVarE.j(dqts.i(bocaVarA.b(), bocg.c.b, bopqVar))).b().g();
                    ekgbVarG.getClass();
                    ConversationIdType conversationIdType = (ConversationIdType) fcva.P(ekgbVarG);
                    if (conversationIdType != null && (messageCoreDataS = ((baxe) this.k.b()).s(conversationIdType)) != null && (messageIdTypeC = messageCoreDataS.C()) != null) {
                        ezgh ezghVar = (ezgh) ezgi.a.createBuilder();
                        ezghVar.getClass();
                        ezcm ezcmVar = (ezcm) ezcn.a.createBuilder();
                        ezcmVar.getClass();
                        ezcmVar.copyOnWrite();
                        ((ezcn) ezcmVar.instance).b = 1;
                        evsn evsnVarBuild = ezcmVar.build();
                        evsnVarBuild.getClass();
                        ezghVar.copyOnWrite();
                        ezgi ezgiVar = (ezgi) ezghVar.instance;
                        ezgiVar.d = (ezcn) evsnVarBuild;
                        ezgiVar.c = 14;
                        ezgf ezgfVar = (ezgf) ezgg.b.createBuilder();
                        ezgfVar.getClass();
                        ezat.b(ezan.DUO_CALL, ezgfVar);
                        ezau.c(ezat.a(ezgfVar), ezghVar);
                        ((crif) this.j.b()).j(fcva.b(ezau.a(ezghVar)), conversationIdType, messageIdTypeC, this.g.f().toEpochMilli());
                    }
                }
            }
            bsbs bsbsVarF = ParticipantsTable.f();
            bsbsVarF.ap("updateReachabilityAddTombstoneIfNeeded");
            bsbsVarF.S(12);
            bsbsVarF.e(((ParticipantsTable.BindData) obj4).R());
            it = it2;
            if (it.hasNext()) {
            }
            return fctx.a;
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/video/BugleVideoCallingReachabilityUpdater", "updateReachabilityAddTombstoneIfNeeded", 175, "BugleVideoCallingReachabilityUpdater.kt")).t("lookupSingleReachability failed", e);
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.csyy
    public final void c(List list) {
        list.getClass();
        if (((Boolean) csym.a.e()).booleanValue()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((alrj) this.f.b()).q((ParticipantsTable.BindData) obj).r()) {
                    arrayList.add(obj);
                }
            }
            auvw.k(this.d, null, null, new csxe(arrayList, this, null), 3);
        }
    }
}
