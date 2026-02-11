package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import j$.util.DesugarCollections;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgxh implements bayk {
    public static final fctc a = fctd.a(new fdae() { // from class: cgwz
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = cgxh.a;
            return eksp.c("BugleHqms");
        }
    });
    public final cden b;
    public final cgwb c;
    public final cgvb d;
    public final cgvm e;
    private final fdjx f;
    private final fdjx g;
    private final egir h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgxh(cgvm cgvmVar, fdjx fdjxVar, fdjx fdjxVar2, cden cdenVar, cgwb cgwbVar, egir egirVar, cgvb cgvbVar) {
        cgvmVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        cdenVar.getClass();
        egirVar.getClass();
        this.e = cgvmVar;
        this.f = fdjxVar;
        this.g = fdjxVar2;
        this.b = cdenVar;
        this.c = cgwbVar;
        this.h = egirVar;
        this.d = cgvbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bayk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        cgxe cgxeVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cgxe) {
            cgxeVar = (cgxe) fcxyVar;
            int i = cgxeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgxeVar.c = i - Integer.MIN_VALUE;
            } else {
                cgxeVar = new cgxe(this, fcxyVar);
            }
        }
        Object obj = cgxeVar.a;
        Object obj2 = fcyl.a;
        int i2 = cgxeVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cgxeVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("GooglePhotosOutgoingMessageInsertionListener::onBeforeInsertion");
        try {
            cgxeVar.d = eieuVarH;
            cgxeVar.c = 1;
            Object objC = c(messageCoreData, cgxeVar);
            if (objC == obj2) {
                return obj2;
            }
            obj = objC;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0031 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:? */
    /* JADX DEBUG: Type inference failed for r10v0. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r14v26. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v5. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r7v3. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e2 A[Catch: Exception -> 0x0031, LOOP:0: B:38:0x00dc->B:40:0x00e2, LOOP_END, TryCatch #1 {Exception -> 0x0031, blocks: (B:13:0x002c, B:37:0x00b0, B:38:0x00dc, B:40:0x00e2, B:41:0x00ec, B:42:0x011c, B:44:0x0122, B:46:0x0139, B:50:0x0144, B:51:0x0162, B:53:0x0171, B:54:0x0177), top: B:67:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0122 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:13:0x002c, B:37:0x00b0, B:38:0x00dc, B:40:0x00e2, B:41:0x00ec, B:42:0x011c, B:44:0x0122, B:46:0x0139, B:50:0x0144, B:51:0x0162, B:53:0x0171, B:54:0x0177), top: B:67:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0171 A[Catch: Exception -> 0x0031, TryCatch #1 {Exception -> 0x0031, blocks: (B:13:0x002c, B:37:0x00b0, B:38:0x00dc, B:40:0x00e2, B:41:0x00ec, B:42:0x011c, B:44:0x0122, B:46:0x0139, B:50:0x0144, B:51:0x0162, B:53:0x0171, B:54:0x0177), top: B:67:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData] */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        cgxf cgxfVar;
        Object obj;
        ?? r13;
        Object obj2;
        Iterator it;
        evtg evtgVar;
        if (fcxyVar instanceof cgxf) {
            cgxfVar = (cgxf) fcxyVar;
            int i = cgxfVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgxfVar.e = i - Integer.MIN_VALUE;
            } else {
                cgxfVar = new cgxf(this, fcxyVar);
            }
        }
        Object objC = cgxfVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cgxfVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            cgvx cgvxVarR = messageCoreData.R();
            if (cgvxVarR != null) {
                cgvw cgvwVar = cgvxVarR.b == 101 ? (cgvw) cgvxVarR.c : cgvw.a;
                if (cgvwVar != null) {
                    int i3 = cgvwVar.c;
                    cgxfVar.a = messageCoreData;
                    cgxfVar.b = messageCoreData;
                    cgxfVar.e = 1;
                    eiju eijuVarG = eiju.g(this.h.a(i3));
                    eijuVarG.getClass();
                    objC = fdxs.c(eijuVarG, cgxfVar);
                    if (objC != fcylVar) {
                        obj = messageCoreData;
                        r13 = messageCoreData;
                    }
                    return fcylVar;
                }
            }
            return messageCoreData;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r13 = cgxfVar.b;
            obj2 = cgxfVar.a;
            try {
                fctl.b(objC);
                r13 = r13;
                doqi doqiVar = (doqi) objC;
                cgxc.a().n().t("Requesting link share, requestId=%s", doqiVar);
                r13.bw(cgwb.a.b(doqiVar));
                r13.bU(10);
                cgvb cgvbVar = this.d;
                List listM = r13.M();
                ArrayList<MessagePartCoreData> arrayList = new ArrayList();
                it = listM.iterator();
                while (it.hasNext()) {
                    ((MessagePartCoreData) it.next()).bK();
                }
                enrd enrdVar = (enrd) enrp.a.createBuilder();
                enrdVar.getClass();
                enrg enrgVar = (enrg) enrh.a.createBuilder();
                enrgVar.getClass();
                DesugarCollections.unmodifiableList(((enrh) enrgVar.instance).b).getClass();
                ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                for (MessagePartCoreData messagePartCoreData : arrayList) {
                    enre enreVar = (enre) enrf.a.createBuilder();
                    enreVar.getClass();
                    String strR = messagePartCoreData.R();
                    if (strR == null) {
                        strR = messagePartCoreData.bx() ? "video/*" : "image/*";
                    }
                    enreVar.copyOnWrite();
                    enrf enrfVar = (enrf) enreVar.instance;
                    enrfVar.b |= 8;
                    enrfVar.f = strR;
                    messagePartCoreData.bK();
                    evsn evsnVarBuild = enreVar.build();
                    evsnVarBuild.getClass();
                    arrayList2.add((enrf) evsnVarBuild);
                }
                enrgVar.copyOnWrite();
                enrh enrhVar = (enrh) enrgVar.instance;
                evtgVar = enrhVar.b;
                if (!evtgVar.c()) {
                    enrhVar.b = evsn.mutableCopy(evtgVar);
                }
                evpz.addAll(arrayList2, enrhVar.b);
                evsn evsnVarBuild2 = enrgVar.build();
                evsnVarBuild2.getClass();
                enrdVar.copyOnWrite();
                enrp enrpVar = (enrp) enrdVar.instance;
                enrpVar.c = (enrh) evsnVarBuild2;
                enrpVar.b = 1;
                cgvbVar.a(enrq.a(enrdVar));
                return obj2;
            } catch (Exception e) {
                e = e;
                ((eksl) ((eksl) cgxc.a().i()).g(e)).q("Requesting link share failed");
                fdin.b(this.g, eicg.a(fcyi.a), fdjz.a, new cgxg(null, this, e));
                cgwa cgwaVar = cgwb.a;
                r13.bw(cgwa.b);
                r13.bU(8);
                return obj2;
            }
        }
        Object obj3 = cgxfVar.b;
        obj = cgxfVar.a;
        fctl.b(objC);
        r13 = obj3;
        efwo efwoVar = (efwo) objC;
        if (efwoVar == null) {
            return obj;
        }
        List listG = fdey.g(fdey.j(new fdeq(fcva.ax(r13.M()), true, new fdap() { // from class: cgxa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj4) {
                fctc fctcVar = cgxh.a;
                return Boolean.valueOf(((MessagePartCoreData) obj4).bi());
            }
        }), new fdap() { // from class: cgxb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj4) {
                MessagePartCoreData messagePartCoreData2 = (MessagePartCoreData) obj4;
                fctc fctcVar = cgxh.a;
                messagePartCoreData2.aE(bvdt.PENDING);
                return String.valueOf(messagePartCoreData2.t());
            }
        }));
        if (listG.isEmpty()) {
            throw new IllegalStateException("Check failed.");
        }
        try {
            cgvm cgvmVar = this.e;
            cgxfVar.a = obj;
            cgxfVar.b = r13;
            cgxfVar.e = 2;
            objC = cgvmVar.b(efwoVar, listG, cgxfVar);
            if (objC != fcylVar) {
                obj2 = obj;
                r13 = r13;
                doqi doqiVar2 = (doqi) objC;
                cgxc.a().n().t("Requesting link share, requestId=%s", doqiVar2);
                r13.bw(cgwb.a.b(doqiVar2));
                r13.bU(10);
                cgvb cgvbVar2 = this.d;
                List listM2 = r13.M();
                ArrayList<MessagePartCoreData> arrayList3 = new ArrayList();
                it = listM2.iterator();
                while (it.hasNext()) {
                }
                enrd enrdVar2 = (enrd) enrp.a.createBuilder();
                enrdVar2.getClass();
                enrg enrgVar2 = (enrg) enrh.a.createBuilder();
                enrgVar2.getClass();
                DesugarCollections.unmodifiableList(((enrh) enrgVar2.instance).b).getClass();
                ArrayList arrayList22 = new ArrayList(fcva.p(arrayList3, 10));
                while (r14.hasNext()) {
                }
                enrgVar2.copyOnWrite();
                enrh enrhVar2 = (enrh) enrgVar2.instance;
                evtgVar = enrhVar2.b;
                if (!evtgVar.c()) {
                }
                evpz.addAll(arrayList22, enrhVar2.b);
                evsn evsnVarBuild22 = enrgVar2.build();
                evsnVarBuild22.getClass();
                enrdVar2.copyOnWrite();
                enrp enrpVar2 = (enrp) enrdVar2.instance;
                enrpVar2.c = (enrh) evsnVarBuild22;
                enrpVar2.b = 1;
                cgvbVar2.a(enrq.a(enrdVar2));
                return obj2;
            }
            return fcylVar;
        } catch (Exception e2) {
            e = e2;
            obj2 = obj;
            ((eksl) ((eksl) cgxc.a().i()).g(e)).q("Requesting link share failed");
            fdin.b(this.g, eicg.a(fcyi.a), fdjz.a, new cgxg(null, this, e));
            cgwa cgwaVar2 = cgwb.a;
            r13.bw(cgwa.b);
            r13.bU(8);
            return obj2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final void f(MessageCoreData messageCoreData, MessageIdType messageIdType) {
        messageCoreData.getClass();
        messageIdType.getClass();
        cgvx cgvxVarR = messageCoreData.R();
        if (cgvxVarR != null) {
            cgvu cgvuVar = cgvxVarR.b == 102 ? (cgvu) cgvxVarR.c : cgvu.a;
            if (cgvuVar != null) {
                fdin.b(this.f, eicg.a(fcyi.a), fdjz.a, new cgxd(null, cgvuVar, this, messageCoreData));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final void h(MessageCoreData messageCoreData) {
        cgvx cgvxVarR = messageCoreData.R();
        if (cgvxVarR != null) {
            MessageIdType messageIdTypeC = messageCoreData.C();
            messageIdTypeC.getClass();
            String[] strArr = bqik.a;
            bqhp bqhpVar = new bqhp();
            bqhpVar.b(messageIdTypeC);
            bqhpVar.c(cgvxVarR);
            bqhm bqhmVarA = bqhpVar.a();
            final dqsy dqsyVarA = bqik.a();
            dqru.b(bqik.a(), "message_photos_sharing", bqhmVarA, new Function() { // from class: bqhj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(dqsyVarA.P("message_photos_sharing", (dqst) obj));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Consumer() { // from class: bqhk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final boolean j() {
        Object objE = cgwx.a.e();
        objE.getClass();
        return ((Boolean) objE).booleanValue();
    }

    @Override // defpackage.bayk
    public final /* synthetic */ void i(MessageCoreData messageCoreData) {
    }

    @Override // defpackage.bayk
    public final /* synthetic */ Object b(MessageCoreData messageCoreData, List list, fcxy fcxyVar) {
        return messageCoreData;
    }
}
