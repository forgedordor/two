package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.ims.rcsservice.businessinfo.AgentUseCase;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xqu implements xqj {
    public final Context a;
    public final fdjx b;
    public final Conversation c;
    public final ConversationId d;
    public final fcsu e;
    public final fcsu f;
    public final ahax g;
    public final fcsu h;
    public final fduf i;
    public final fdvc j;
    private final fdjx k;
    private final fdpl l;
    private final fdpl m;
    private final fcsu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xqu(Context context, fdjx fdjxVar, fdjx fdjxVar2, fdpl fdplVar, fdpl fdplVar2, Conversation conversation, ConversationId conversationId, fcsu fcsuVar, fcsu fcsuVar2, ahax ahaxVar, fcsu fcsuVar3, fcsu fcsuVar4) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fdplVar.getClass();
        fdplVar2.getClass();
        conversation.getClass();
        conversationId.getClass();
        fcsuVar.getClass();
        ahaxVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.a = context;
        this.k = fdjxVar;
        this.b = fdjxVar2;
        this.l = fdplVar;
        this.m = fdplVar2;
        this.c = conversation;
        this.d = conversationId;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = ahaxVar;
        this.h = fcsuVar3;
        this.n = fcsuVar4;
        fduf fdufVarA = fdvf.a(false);
        this.i = fdufVarA;
        this.j = fdtg.b(fdud.a(fdplVar, fdplVar2, fdufVarA, new xqr(this, null)), fdjxVar, fdur.a(0L, 3), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r10 == com.google.android.ims.rcsservice.businessinfo.AgentUseCase.TRANSACTIONAL) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00db, code lost:
    
        if (r11 == r1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e4, code lost:
    
        if (((java.lang.Boolean) r11).booleanValue() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0125, code lost:
    
        if (r9.fO(true, r0) != r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013e, code lost:
    
        if (r9.fO(r11, r0) != r1) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ResolvedRecipient resolvedRecipient, Optional optional, fcxy fcxyVar) throws Throwable {
        xqt xqtVar;
        ResolvedRecipient resolvedRecipient2;
        ResolvedRecipient resolvedRecipient3;
        ResolvedRecipient resolvedRecipient4;
        crwh crwhVar;
        if (fcxyVar instanceof xqt) {
            xqtVar = (xqt) fcxyVar;
            int i = xqtVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xqtVar.d = i - Integer.MIN_VALUE;
            } else {
                xqtVar = new xqt(this, fcxyVar);
            }
        }
        Object objC = xqtVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = xqtVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (resolvedRecipient.B()) {
                if (!resolvedRecipient.D()) {
                    Conversation conversation = this.c;
                    resolvedRecipient2 = resolvedRecipient;
                    if (conversation.c() instanceof alza) {
                        ajmh ajmhVarC = conversation.c();
                        ajmhVarC.getClass();
                        Object objE = crvx.j.e();
                        objE.getClass();
                        eiju eijuVarZ = ((alza) ajmhVarC).Z(((Number) objE).intValue());
                        xqtVar.a = resolvedRecipient;
                        xqtVar.d = 1;
                        objC = fdxs.c(eijuVarZ, xqtVar);
                        resolvedRecipient3 = resolvedRecipient;
                    }
                    return fcylVar;
                }
                if (!optional.isPresent() || !((ewto) this.n.b()).b.contains(((anvx) optional.get()).b())) {
                    final fdap fdapVar = new fdap() { // from class: xqk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(((anvx) obj) != null);
                        }
                    };
                    Optional optionalFilter = optional.filter(new Predicate() { // from class: xql
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        /* renamed from: negate */
                        public final /* synthetic */ Predicate mo538negate() {
                            return Predicate$CC.$default$negate(this);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return ((Boolean) fdapVar.invoke(obj)).booleanValue();
                        }
                    });
                    final fdap fdapVar2 = new fdap() { // from class: xqm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            return ((anvx) obj).a();
                        }
                    };
                    AgentUseCase agentUseCase = (AgentUseCase) optionalFilter.map(new Function() { // from class: xqn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return fdapVar2.invoke(obj);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse(AgentUseCase.AGENT_USE_CASE_UNSPECIFIED);
                    if (agentUseCase != AgentUseCase.OTP) {
                        resolvedRecipient2 = resolvedRecipient;
                    }
                }
                crwr crwrVar = (crwr) this.e.b();
                anue anueVarF = resolvedRecipient2.F();
                xqtVar.a = resolvedRecipient2;
                xqtVar.d = 2;
                objC = crwrVar.e(anueVarF, xqtVar);
                resolvedRecipient4 = resolvedRecipient2;
                if (objC != fcylVar) {
                    crwhVar = (crwh) objC;
                    if (crwhVar != null) {
                    }
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i2 == 1) {
            Object obj = xqtVar.a;
            fctl.b(objC);
            resolvedRecipient3 = obj;
            resolvedRecipient2 = resolvedRecipient3;
        } else {
            if (i2 == 2) {
                Object obj2 = xqtVar.a;
                fctl.b(objC);
                resolvedRecipient4 = obj2;
                crwhVar = (crwh) objC;
                if (crwhVar != null) {
                    crwr crwrVar2 = (crwr) this.e.b();
                    anue anueVarF2 = resolvedRecipient4.F();
                    crws crwsVar = crws.SHOW;
                    xqtVar.a = null;
                    xqtVar.d = 3;
                    if (crwrVar2.f(anueVarF2, crwsVar, crwi.CONVERSATION_SUBSCRIPTION_STATE_UNSPECIFIED, xqtVar) != fcylVar) {
                        fduf fdufVar = this.i;
                        xqtVar.d = 4;
                    }
                } else {
                    fduf fdufVar2 = this.i;
                    Boolean boolValueOf = Boolean.valueOf(crwhVar.b != crws.HIDE);
                    xqtVar.a = null;
                    xqtVar.d = 5;
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4 && i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            fctl.b(objC);
            fduf fdufVar3 = this.i;
            xqtVar.d = 4;
        }
    }
}
