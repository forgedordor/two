package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwsn extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cwso d;
    final /* synthetic */ dzub e;
    final /* synthetic */ ConversationIdType f;
    final /* synthetic */ fdap g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwsn(cwso cwsoVar, dzub dzubVar, ConversationIdType conversationIdType, fdap fdapVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cwsoVar;
        this.e = dzubVar;
        this.f = conversationIdType;
        this.g = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cwsn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0013 */
    /* JADX DEBUG: Type inference failed for r7v4. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r8v0. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Can't wrap try/catch for region: R(9:63|(1:(11:5|61|6|23|28|(4:31|(2:33|65)(1:66)|34|29)|64|35|(1:37)(6:38|(1:40)|41|(6:44|(1:46)(1:47)|(1:49)(1:50)|(3:67|52|71)(1:70)|69|42)|68|53)|54|55)(1:10))(3:11|(0)|58)|13|(2:15|(1:17)(1:18))|19|59|20|(9:22|23|28|(1:29)|64|35|(0)(0)|54|55)|58) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c0, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c1, code lost:
    
        r0 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0187  */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v4, types: [fcvo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, vch] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? r1;
        Object obj2;
        List<ezgi> listAm;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
            if (i == 0) {
                fctl.b(obj);
                cwso cwsoVar = this.d;
                ConversationIdType conversationIdType = this.f;
                fcyh fcyhVarA = eicg.a(cwsoVar.b);
                cwsm cwsmVar = new cwsm(null, cwsoVar, conversationIdType);
                this.c = 1;
                obj = fdin.a(fcyhVarA, cwsmVar, this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                obj2 = this.b;
                r1 = this.a;
                try {
                    fctl.b(obj);
                    r1 = r1;
                    obj.getClass();
                    listAm = fcva.am(fcva.ab((Iterable) obj), (int) ((Number) this.d.g.b()).longValue());
                } catch (Exception e) {
                    e = e;
                    ((fdci) obj2).a = e;
                    listAm = r1;
                    final ArrayList<SmartSuggestionItemSuggestionData> arrayList = new ArrayList();
                    while (r10.hasNext()) {
                    }
                    final fdci fdciVar = (fdci) obj2;
                    obj3 = fdciVar.a;
                    if (obj3 == null) {
                    }
                    return fctx.a;
                }
                final ArrayList<SmartSuggestionItemSuggestionData> arrayList2 = new ArrayList();
                for (ezgi ezgiVar : listAm) {
                    ezgh ezghVar = (ezgh) ezgiVar.toBuilder();
                    ezgg ezggVar = ezgiVar.e;
                    if (ezggVar == null) {
                        ezggVar = ezgg.b;
                    }
                    ezgf ezgfVar = (ezgf) ezggVar.toBuilder();
                    ezan ezanVar = ezan.SMARTER_REPLY;
                    ezgfVar.copyOnWrite();
                    ((ezgg) ezgfVar.instance).l = ezanVar.a();
                    ezghVar.copyOnWrite();
                    ezgi ezgiVar2 = (ezgi) ezghVar.instance;
                    ezgg ezggVar2 = (ezgg) ezgfVar.build();
                    ezggVar2.getClass();
                    ezgiVar2.e = ezggVar2;
                    ezgiVar2.b |= 1;
                    evsn evsnVarBuild = ezghVar.build();
                    evsnVarBuild.getClass();
                    arrayList2.add(new SmartSuggestionItemSuggestionData((ezgi) evsnVarBuild));
                }
                final fdci fdciVar2 = (fdci) obj2;
                obj3 = fdciVar2.a;
                if (obj3 == null) {
                    cwso cwsoVar2 = this.d;
                    cwsoVar2.m.o("Error while retrieving smarter replies", (Throwable) obj3);
                    Object objB = cwsoVar2.j.b();
                    objB.getClass();
                    Throwable th = (Throwable) fdciVar2.a;
                    Object objE = crbf.bd.e();
                    objE.getClass();
                    uvc.c(cwsoVar2.a, (dofb) objB, th, ((Boolean) objE).booleanValue());
                    Optional optional = (Optional) cwsoVar2.h.b();
                    final fdap fdapVar = new fdap() { // from class: cwsh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj4) {
                            ((uzw) obj4).d((Throwable) fdciVar2.a);
                            return fctx.a;
                        }
                    };
                    optional.ifPresent(new Consumer() { // from class: cwsi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj4) {
                            fdapVar.invoke(obj4);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    Optional optional2 = (Optional) cwsoVar2.l.b();
                    final fdap fdapVar2 = new fdap() { // from class: cwsj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj4) {
                            ((val) obj4).b((Throwable) fdciVar2.a);
                            return fctx.a;
                        }
                    };
                    optional2.ifPresent(new Consumer() { // from class: cwsk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj4) {
                            fdapVar2.invoke(obj4);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                } else {
                    final cwso cwsoVar3 = this.d;
                    cwsoVar3.f.f(this.e, new dzfh("RequestSmarterRepliesConv2"), null, dzua.SUCCESS);
                    if (!arrayList2.isEmpty()) {
                        Optional optional3 = (Optional) cwsoVar3.l.b();
                        final fdap fdapVar3 = new fdap() { // from class: cwsl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj4) {
                                ((val) obj4).f(arrayList2.size());
                                return fctx.a;
                            }
                        };
                        optional3.ifPresent(new Consumer() { // from class: cwsa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj4) {
                                fdapVar3.invoke(obj4);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    dofb dofbVar = (dofb) cwsoVar3.j.b();
                    final fdap fdapVar4 = this.g;
                    ArrayList arrayList3 = new ArrayList();
                    for (final SmartSuggestionItemSuggestionData smartSuggestionItemSuggestionData : arrayList2) {
                        dlfg dlfgVarA = ((ztw) ((Optional) cwsoVar3.c.b()).get()).a(smartSuggestionItemSuggestionData);
                        dlfk dlfkVar = dlfgVarA instanceof dlfk ? (dlfk) dlfgVarA : null;
                        dlfk dlfkVarE = dlfkVar != null ? dlfk.e(dlfkVar, new fdae() { // from class: cwsd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                fdap fdapVar5 = fdapVar4;
                                final String strA = smartSuggestionItemSuggestionData.a();
                                fdapVar5.invoke(strA);
                                Optional optional4 = (Optional) cwsoVar3.l.b();
                                final fdap fdapVar6 = new fdap() { // from class: cwsb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj4) {
                                        val valVar = (val) obj4;
                                        valVar.e();
                                        valVar.m(strA);
                                        return fctx.a;
                                    }
                                };
                                optional4.ifPresent(new Consumer() { // from class: cwsc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj4) {
                                        fdapVar6.invoke(obj4);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                return fctx.a;
                            }
                        }) : null;
                        if (dlfkVarE != null) {
                            arrayList3.add(dlfkVarE);
                        }
                    }
                    dofbVar.n(arrayList3);
                }
                return fctx.a;
            }
            fctl.b(obj);
            obj.getClass();
            List list = (List) obj;
            MessageCoreData messageCoreData = (MessageCoreData) fcva.P(list);
            if (messageCoreData != null) {
                cwso cwsoVar4 = this.d;
                if (messageCoreData.cS()) {
                    Optional optional4 = (Optional) cwsoVar4.l.b();
                    final fdap fdapVar5 = new fdap() { // from class: cwrz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj4) {
                            ((val) obj4).p(3);
                            return fctx.a;
                        }
                    };
                    optional4.ifPresent(new Consumer() { // from class: cwse
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj4) {
                            fdapVar5.invoke(obj4);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                } else {
                    Optional optional5 = (Optional) cwsoVar4.l.b();
                    final fdap fdapVar6 = new fdap() { // from class: cwsf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj4) {
                            ((val) obj4).p(2);
                            return fctx.a;
                        }
                    };
                    optional5.ifPresent(new Consumer() { // from class: cwsg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj4) {
                            fdapVar6.invoke(obj4);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
            }
            r1 = fcvo.a;
            fdci fdciVar3 = new fdci();
            cwso cwsoVar5 = this.d;
            Optional optional6 = cwsoVar5.d;
            optional6.isPresent();
            eiju eijuVarA = optional6.get().a(list);
            ((dofb) cwsoVar5.j.b()).o(eijuVarA);
            this.a = r1;
            this.b = fdciVar3;
            this.c = 2;
            obj = fdxs.c(eijuVarA, this);
            if (obj != fcylVar) {
                obj2 = fdciVar3;
                r1 = r1;
                obj.getClass();
                listAm = fcva.am(fcva.ab((Iterable) obj), (int) ((Number) this.d.g.b()).longValue());
                final List arrayList22 = new ArrayList();
                while (r10.hasNext()) {
                }
                final fdci fdciVar22 = (fdci) obj2;
                obj3 = fdciVar22.a;
                if (obj3 == null) {
                }
                return fctx.a;
            }
            return fcylVar;
        } catch (CancellationException unused) {
            this.d.m.m("Suggested Text request was cancelled.");
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cwsn(this.d, this.e, this.f, this.g, fcxyVar);
    }
}
