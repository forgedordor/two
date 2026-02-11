package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjoe extends cayv {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcs/participant/ConversationLatcherHandler");
    private final fdjx b;
    private final cteb c;
    private final awjh d;
    private final awjd e;
    private final aszp f;
    private final aqnx g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjoe(fdjx fdjxVar, cteb ctebVar, awjh awjhVar, awjd awjdVar, aszp aszpVar, aqnx aqnxVar) {
        fdjxVar.getClass();
        ctebVar.getClass();
        awjhVar.getClass();
        awjdVar.getClass();
        this.b = fdjxVar;
        this.c = ctebVar;
        this.d = awjhVar;
        this.e = awjdVar;
        this.f = aszpVar;
        this.g = aqnxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("ConversationLatcherHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = cjog.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "conversation_latcher_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        cjog cjogVar = (cjog) evuhVar;
        cjogVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new cjoc(this, cjogVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (r14 != r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        if (r14 == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0107, code lost:
    
        if (r14 != r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f0 A[PHI: r13 r14
      0x00f0: PHI (r13v6 com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType) = 
      (r13v4 com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType)
      (r13v18 com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType)
     binds: [B:39:0x00ee, B:18:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x00f0: PHI (r14v23 java.lang.Object) = (r14v20 java.lang.Object), (r14v1 java.lang.Object) binds: [B:39:0x00ee, B:18:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(cjog cjogVar, fcxy fcxyVar) {
        cjod cjodVar;
        aubq aubqVar;
        ConversationIdType conversationIdType;
        if (fcxyVar instanceof cjod) {
            cjodVar = (cjod) fcxyVar;
            int i = cjodVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjodVar.d = i - Integer.MIN_VALUE;
            } else {
                cjodVar = new cjod(this, fcxyVar);
            }
        }
        Object objE = cjodVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cjodVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/rcs/participant/ConversationLatcherHandler", "unlatchIfOffline", 67, "ConversationLatcherHandler.kt")).q("ConversationLatcherHandler: unlatchIfOffline");
            if (this.g.a()) {
                awjh awjhVar = this.d;
                awky awkyVar = cjogVar.c;
                if (awkyVar == null) {
                    awkyVar = awky.a;
                }
                awkyVar.getClass();
                awjl awjlVarA = awjj.a(awkyVar);
                cjodVar.a = cjogVar;
                cjodVar.d = 1;
                objE = awjhVar.i(awjlVarA, cjodVar);
            } else {
                awjh awjhVar2 = this.d;
                awky awkyVar2 = cjogVar.c;
                if (awkyVar2 == null) {
                    awkyVar2 = awky.a;
                }
                awkyVar2.getClass();
                awjl awjlVarA2 = awjj.a(awkyVar2);
                cjodVar.a = cjogVar;
                cjodVar.d = 2;
                objE = awjhVar2.e(awjlVarA2, cjodVar);
                if (objE != fcylVar) {
                    awjf awjfVarA = this.e.a((awjb) objE);
                    cjodVar.a = cjogVar;
                    cjodVar.d = 3;
                    objE = awjfVarA.a(cjodVar);
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            cjogVar = (cjog) cjodVar.a;
            fctl.b(objE);
            aubqVar = (aubq) objE;
            conversationIdType = new ConversationIdType(cjogVar.d);
            eiju eijuVarD = this.f.d(aubqVar);
            eijuVarD.getClass();
            cjodVar.a = conversationIdType;
            cjodVar.d = 4;
            objE = fdxs.c(eijuVarD, cjodVar);
            if (objE != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 2) {
            cjogVar = (cjog) cjodVar.a;
            fctl.b(objE);
            awjf awjfVarA2 = this.e.a((awjb) objE);
            cjodVar.a = cjogVar;
            cjodVar.d = 3;
            objE = awjfVarA2.a(cjodVar);
        } else {
            if (i2 == 3) {
                cjogVar = (cjog) cjodVar.a;
                fctl.b(objE);
                aubqVar = (aubq) objE;
                conversationIdType = new ConversationIdType(cjogVar.d);
                eiju eijuVarD2 = this.f.d(aubqVar);
                eijuVarD2.getClass();
                cjodVar.a = conversationIdType;
                cjodVar.d = 4;
                objE = fdxs.c(eijuVarD2, cjodVar);
                if (objE != fcylVar) {
                    if (objE != aszo.ONLINE) {
                    }
                }
                return fcylVar;
            }
            if (i2 == 4) {
                conversationIdType = (ConversationIdType) cjodVar.a;
                fctl.b(objE);
                if (objE != aszo.ONLINE) {
                    eiju eijuVarA = this.c.a(conversationIdType, eljx.XMS_IN_RCS_CONVO);
                    eijuVarA.getClass();
                    cjodVar.a = conversationIdType;
                    cjodVar.d = 5;
                    objE = fdxs.c(eijuVarA, cjodVar);
                }
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                conversationIdType = (ConversationIdType) cjodVar.a;
                fctl.b(objE);
                if (((Boolean) objE).booleanValue()) {
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/rcs/participant/ConversationLatcherHandler", "unlatchIfOffline", 88, "ConversationLatcherHandler.kt")).t("ConversationLatcherHandler: Latch enabled due to receiving an xMS message in a RCS conversation for conversationId %s", conversationIdType.a());
                } else {
                    ekrw ekrwVarH3 = a.h();
                    ekrwVarH3.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/rcs/participant/ConversationLatcherHandler", "unlatchIfOffline", 95, "ConversationLatcherHandler.kt")).t("ConversationLatcherHandler: Latching attempt due to receiving an xMS message in a RCS conversation failed for conversationId %s", conversationIdType.a());
                }
            }
        }
        return cbcw.i();
    }
}
