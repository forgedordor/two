package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvuo implements bakg {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/E2eeConversationActiveIdentityChangedListener");
    public final fcsu a;
    private final ajvr c;
    private final fdjx d;
    private final fcyh e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvuo(ajvr ajvrVar, fcsu fcsuVar, fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar2) {
        ajvrVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar2.getClass();
        this.c = ajvrVar;
        this.a = fcsuVar;
        this.d = fdjxVar;
        this.e = fcyhVar;
        this.f = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakg
    public final eieu a() {
        return new cohf("E2eeConversationActiveIdentityChangedListener::onActiveIdentityChanged").a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakg
    public final eiju b(ConversationIdType conversationIdType, aoer aoerVar) {
        aoerVar.getClass();
        return auvw.i(this.d, new bvuk(this, conversationIdType, aoerVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ajlk ajlkVar, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        bvuj bvujVar;
        boolean zT;
        if (fcxyVar instanceof bvuj) {
            bvujVar = (bvuj) fcxyVar;
            int i = bvujVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvujVar.d = i - Integer.MIN_VALUE;
            } else {
                bvujVar = new bvuj(this, fcxyVar);
            }
        }
        Object objC = bvujVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bvujVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            zT = ajlkVar.t();
            eiju eijuVarB = aoerVar.g().b();
            eijuVarB.getClass();
            bvujVar.a = zT;
            bvujVar.d = 1;
            objC = fdxs.c(eijuVarB, bvujVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zT = bvujVar.a;
            fctl.b(objC);
        }
        return Boolean.valueOf(fdbq.f(Boolean.valueOf(zT), (Boolean) objC));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0117, code lost:
    
        if (r10 == r1) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ConversationIdType conversationIdType, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        bvul bvulVar;
        aoer aoerVar2;
        ConversationIdType conversationIdType2;
        aoer aoerVar3;
        if (fcxyVar instanceof bvul) {
            bvulVar = (bvul) fcxyVar;
            int i = bvulVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvulVar.d = i - Integer.MIN_VALUE;
            } else {
                bvulVar = new bvul(this, fcxyVar);
            }
        }
        Object objE = bvulVar.b;
        Object obj = fcyl.a;
        int i2 = bvulVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            bvulVar.e = conversationIdType;
            bvulVar.a = aoerVar;
            bvulVar.d = 1;
            objE = e(conversationIdType, bvulVar);
            aoerVar2 = aoerVar;
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objE);
                return fctx.a;
            }
            Object obj2 = bvulVar.a;
            conversationIdType2 = bvulVar.e;
            fctl.b(objE);
            aoerVar3 = obj2;
            if (!((Boolean) objE).booleanValue()) {
                Optional optionalO = aoerVar3.o();
                final fdap fdapVar = new fdap() { // from class: bvuh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        return ((alqm) obj3).e();
                    }
                };
                Optional optionalFlatMap = optionalO.flatMap(new Function() { // from class: bvui
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj3) {
                        return fdapVar.invoke(obj3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                optionalFlatMap.getClass();
                aubq aubqVar = (aubq) fdct.b(optionalFlatMap);
                if (aubqVar == null) {
                    ekrw ekrwVarJ = b.j();
                    ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.X(cqnc.s, conversationIdType2);
                    ekrdVar.X(cqnc.y, aoerVar3.h());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/E2eeConversationActiveIdentityChangedListener", "onActiveIdentityChangedInternal", 94, "E2eeConversationActiveIdentityChangedListener.kt")).q("Self identity does not have an RCS identifier.");
                    return fctx.a;
                }
                ((ains) this.f.b()).c("Bugle.Etouffee.OpenConversation.EncryptionMismatchStatus.Count");
                bvvs bvvsVar = (bvvs) bvvt.a.createBuilder();
                bvvsVar.getClass();
                String strA = conversationIdType2.a();
                strA.getClass();
                bvvsVar.copyOnWrite();
                bvvt bvvtVar = (bvvt) bvvsVar.instance;
                bvvtVar.b = strA;
                DesugarCollections.unmodifiableList(bvvtVar.c).getClass();
                bvvsVar.a(aubqVar);
                evsn evsnVarBuild = bvvsVar.build();
                evsnVarBuild.getClass();
                fcyh fcyhVar = this.e;
                bvum bvumVar = new bvum(this, (bvvt) evsnVarBuild, null);
                bvulVar.e = null;
                bvulVar.a = null;
                bvulVar.d = 3;
                objE = fdin.a(fcyhVar, bvumVar, bvulVar);
            }
            return fctx.a;
        }
        Object obj3 = bvulVar.a;
        conversationIdType = bvulVar.e;
        fctl.b(objE);
        aoerVar2 = obj3;
        ajlk ajlkVar = (ajlk) objE;
        if (ajlkVar.c() == ajlj.ONE_ON_ONE) {
            bvulVar.e = conversationIdType;
            bvulVar.a = aoerVar2;
            bvulVar.d = 2;
            objE = c(ajlkVar, aoerVar2, bvulVar);
            if (objE != obj) {
                aoer aoerVar4 = aoerVar2;
                conversationIdType2 = conversationIdType;
                aoerVar3 = aoerVar4;
                if (!((Boolean) objE).booleanValue()) {
                }
            }
            return obj;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        bvun bvunVar;
        if (fcxyVar instanceof bvun) {
            bvunVar = (bvun) fcxyVar;
            int i = bvunVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvunVar.c = i - Integer.MIN_VALUE;
            } else {
                bvunVar = new bvun(this, fcxyVar);
            }
        }
        Object objC = bvunVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvunVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((DefaultConversation) this.c.L(new BugleConversationId(conversationIdType), false)).f.b();
            eijuVarB.getClass();
            bvunVar.c = 1;
            objC = fdxs.c(eijuVarB, bvunVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
