package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.util.Optional;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfra {
    public final fcsu a;
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfra(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.a = fcsuVar5;
        this.e = fcsuVar6;
        this.f = fcsuVar7;
        this.g = fcsuVar8;
        this.h = fcsuVar9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final efnd l(String str, String str2, evqs evqsVar) {
        efmx efmxVar = new efmx();
        efmxVar.b(evqsVar);
        efil efilVarD = ContentType.d();
        efilVarD.f(str);
        efilVarD.e(str2);
        efmxVar.c(efilVarD.g());
        return efmxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object m(cfra cfraVar, ezol ezolVar, String str, emfy emfyVar, emfv emfvVar, fcxy fcxyVar, int i) {
        if ((i & 4) != 0) {
            emfyVar = emfy.BASIC_MESSAGE;
        }
        emfy emfyVar2 = emfyVar;
        if ((i & 8) != 0) {
            emfvVar = emfv.UNKNOWN_CONTENT_TYPE;
        }
        return cfraVar.a(ezolVar, str, emfyVar2, emfvVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object o(cfra cfraVar, String str, ezol ezolVar, emfy emfyVar, emfv emfvVar, fcxy fcxyVar, int i) {
        if ((i & 4) != 0) {
            emfyVar = emfy.BASIC_MESSAGE;
        }
        emfy emfyVar2 = emfyVar;
        if ((i & 8) != 0) {
            emfvVar = emfv.UNKNOWN_CONTENT_TYPE;
        }
        return cfraVar.j(str, ezolVar, emfyVar2, emfvVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ezol ezolVar, String str, emfy emfyVar, emfv emfvVar, fcxy fcxyVar) throws Throwable {
        cfqq cfqqVar;
        Exception exc;
        String str2;
        emfy emfyVar2;
        emfv emfvVar2;
        if (fcxyVar instanceof cfqq) {
            cfqqVar = (cfqq) fcxyVar;
            int i = cfqqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqqVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqqVar = new cfqq(this, fcxyVar);
            }
        }
        cfqq cfqqVar2 = cfqqVar;
        Object objB = cfqqVar2.a;
        Object obj = fcyl.a;
        int i2 = cfqqVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (((Boolean) cbpz.m.e()).booleanValue()) {
                cfqqVar2.c = 1;
                Object objC = c(ezolVar, str, emfyVar, emfvVar, cfqqVar2);
                if (objC != obj) {
                    return objC;
                }
            } else {
                try {
                    cfqqVar2.d = str;
                    cfqqVar2.e = emfyVar;
                    cfqqVar2.f = emfvVar;
                    cfqqVar2.c = 2;
                    objB = b(ezolVar, cfqqVar2);
                    if (objB != obj) {
                        str2 = str;
                        emfyVar2 = emfyVar;
                        emfvVar2 = emfvVar;
                        return (alza) objB;
                    }
                } catch (Exception e) {
                    exc = e;
                    str2 = str;
                    emfyVar2 = emfyVar;
                    emfvVar2 = emfvVar;
                }
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objB);
            return objB;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        emfvVar2 = cfqqVar2.f;
        emfyVar2 = cfqqVar2.e;
        str2 = cfqqVar2.d;
        try {
            fctl.b(objB);
            try {
                return (alza) objB;
            } catch (Exception e2) {
                exc = e2;
            }
        } catch (Exception e3) {
            exc = e3;
        }
        p(str2, emfyVar2, emfvVar2, 7);
        throw new cfpt("Find message repository failed.", exc);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        if (r0 != r3) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezol ezolVar, fcxy fcxyVar) throws Throwable {
        cfqr cfqrVar;
        if (fcxyVar instanceof cfqr) {
            cfqrVar = (cfqr) fcxyVar;
            int i = cfqrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqrVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqrVar = new cfqr(this, fcxyVar);
            }
        }
        Object objG = cfqrVar.a;
        Object obj = fcyl.a;
        int i2 = cfqrVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objG);
                cfqrVar.c = 1;
                objG = g(ezolVar, cfqrVar);
                if (objG != obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
                ekgb ekgbVar = (ekgb) objG;
                if (ekgbVar.isEmpty()) {
                    throw new cfpt("ConversationIds cannot be empty.");
                }
                ajmh ajmhVarC = ((ajln) this.d.b()).a((ConversationId) ekgbVar.get(0), ajlm.MINIMAL).c();
                alza alzaVar = ajmhVarC instanceof alza ? (alza) ajmhVarC : null;
                if (alzaVar != null) {
                    return alzaVar;
                }
                throw new cfpt("MessageRepository needs to be BugleMessageRepository.");
            }
            fctl.b(objG);
            ekgb ekgbVarR = ekgb.r((Recipient) objG);
            ekgbVarR.getClass();
            eiju eijuVarH = ((ajln) this.d.b()).h(new akzk(ekgbVarR, null, null, 4, false, null, false, false, 246));
            eijuVarH.getClass();
            cfqrVar.c = 2;
            objG = fdxs.c(eijuVarH, cfqrVar);
        } catch (Exception e) {
            throw new cfpt("Find conversation failed.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0027 */
    /* JADX DEBUG: Multi-variable search result rejected for r20v0, resolved type: cfra */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: emfv */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: emfy */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: java.lang.String */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a1, code lost:
    
        if (r0 != r7) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9, types: [emfv] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v6, types: [emfy] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ezol ezolVar, String str, emfy emfyVar, emfv emfvVar, fcxy fcxyVar) throws Throwable {
        cfqs cfqsVar;
        String str2;
        String str3;
        emfy emfyVar2;
        emfv emfvVar2;
        if (fcxyVar instanceof cfqs) {
            cfqsVar = (cfqs) fcxyVar;
            int i = cfqsVar.c;
            str2 = -2147483648;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqsVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqsVar = new cfqs(this, fcxyVar);
            }
        }
        cfqs cfqsVar2 = cfqsVar;
        Object objH = cfqsVar2.a;
        fcyl fcylVar = fcyl.a;
        emfv emfvVar3 = cfqsVar2.c;
        emfy emfyVar3 = 1;
        try {
            if (emfvVar3 == 0) {
                fctl.b(objH);
                cfqsVar2.d = str;
                cfqsVar2.e = emfyVar;
                cfqsVar2.f = emfvVar;
                cfqsVar2.c = 1;
                objH = h(ezolVar, str, emfyVar, emfvVar, cfqsVar2);
                if (objH != fcylVar) {
                    str3 = str;
                    emfyVar2 = emfyVar;
                    emfvVar2 = emfvVar;
                }
                return fcylVar;
            }
            if (emfvVar3 != 1) {
                if (emfvVar3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                emfv emfvVar4 = cfqsVar2.f;
                emfy emfyVar4 = cfqsVar2.e;
                String str4 = cfqsVar2.d;
                fctl.b(objH);
                emfvVar3 = emfvVar4;
                emfyVar3 = emfyVar4;
                str2 = str4;
                ekgb ekgbVar = (ekgb) objH;
                if (ekgbVar.isEmpty()) {
                    p(str2, emfyVar3, emfvVar3, 10);
                    throw new cfpt("ConversationIds cannot be empty.");
                }
                Conversation conversationA = ((ajln) this.d.b()).a((ConversationId) ekgbVar.get(0), ajlm.MINIMAL);
                if (!(conversationA.c() instanceof alza)) {
                    p(str2, emfyVar3, emfvVar3, 7);
                    throw new cfpt("MessageRepository needs to be BugleMessageRepository.");
                }
                ajmh ajmhVarC = conversationA.c();
                ajmhVarC.getClass();
                return (alza) ajmhVarC;
            }
            emfv emfvVar5 = cfqsVar2.f;
            emfy emfyVar5 = cfqsVar2.e;
            String str5 = cfqsVar2.d;
            fctl.b(objH);
            emfvVar2 = emfvVar5;
            emfyVar2 = emfyVar5;
            str3 = str5;
            ekgb ekgbVarR = ekgb.r((Recipient) objH);
            ekgbVarR.getClass();
            eiju eijuVarH = ((ajln) this.d.b()).h(new akzk(ekgbVarR, null, null, 4, false, null, false, false, 246));
            eijuVarH.getClass();
            cfqsVar2.d = str3;
            cfqsVar2.e = emfyVar2;
            cfqsVar2.f = emfvVar2;
            cfqsVar2.c = 2;
            objH = fdxs.c(eijuVarH, cfqsVar2);
            emfvVar3 = emfvVar2;
            emfyVar3 = emfyVar2;
            str2 = str3;
        } catch (Exception e) {
            p(str2, emfyVar3, emfvVar3, 10);
            throw new cfpt("Find conversation failed.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(aoer aoerVar, ezol ezolVar, String str, emfy emfyVar, emfv emfvVar, fcxy fcxyVar) throws Throwable {
        cfqt cfqtVar;
        Exception exc;
        String str2;
        emfy emfyVar2;
        emfv emfvVar2;
        if (fcxyVar instanceof cfqt) {
            cfqtVar = (cfqt) fcxyVar;
            int i = cfqtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqtVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqtVar = new cfqt(this, fcxyVar);
            }
        }
        cfqt cfqtVar2 = cfqtVar;
        Object objE = cfqtVar2.a;
        Object obj = fcyl.a;
        int i2 = cfqtVar2.c;
        if (i2 == 0) {
            fctl.b(objE);
            if (((Boolean) cbpz.m.e()).booleanValue()) {
                cfqtVar2.c = 1;
                Object objF = f(aoerVar, ezolVar, str, emfyVar, emfvVar, cfqtVar2);
                if (objF != obj) {
                    return objF;
                }
            } else {
                try {
                    cfqtVar2.d = str;
                    cfqtVar2.e = emfyVar;
                    cfqtVar2.f = emfvVar;
                    cfqtVar2.c = 2;
                    objE = e(aoerVar, ezolVar, cfqtVar2);
                    if (objE != obj) {
                        str2 = str;
                        emfyVar2 = emfyVar;
                        emfvVar2 = emfvVar;
                        return (alza) objE;
                    }
                } catch (Exception e) {
                    exc = e;
                    str2 = str;
                    emfyVar2 = emfyVar;
                    emfvVar2 = emfvVar;
                }
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objE);
            return objE;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        emfvVar2 = cfqtVar2.f;
        emfyVar2 = cfqtVar2.e;
        str2 = cfqtVar2.d;
        try {
            fctl.b(objE);
            try {
                return (alza) objE;
            } catch (Exception e2) {
                exc = e2;
            }
        } catch (Exception e3) {
            exc = e3;
        }
        p(str2, emfyVar2, emfvVar2, 7);
        throw new cfpt("Get or create message repository failed.", exc);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(aoer aoerVar, ezol ezolVar, fcxy fcxyVar) throws Throwable {
        cfqu cfquVar;
        Object obj;
        if (fcxyVar instanceof cfqu) {
            cfquVar = (cfqu) fcxyVar;
            int i = cfquVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfquVar.d = i - Integer.MIN_VALUE;
            } else {
                cfquVar = new cfqu(this, fcxyVar);
            }
        }
        Object objG = cfquVar.b;
        Object obj2 = fcyl.a;
        int i2 = cfquVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objG);
                cfquVar.a = aoerVar;
                cfquVar.d = 1;
                objG = g(ezolVar, cfquVar);
                obj = aoerVar;
                if (objG == obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
                ajmh ajmhVarC = ((Conversation) objG).c();
                alza alzaVar = ajmhVarC instanceof alza ? (alza) ajmhVarC : null;
                if (alzaVar != null) {
                    return alzaVar;
                }
                throw new cfpt("Handling reflection message. MessageRepository is not BugleMessageRepository.");
            }
            Object obj3 = cfquVar.a;
            fctl.b(objG);
            obj = obj3;
            eiju eijuVarO = ((ajln) this.d.b()).o(Optional.of(obj), ekgb.r((Recipient) objG), null);
            eijuVarO.getClass();
            cfquVar.a = null;
            cfquVar.d = 2;
            objG = fdxs.c(eijuVarO, cfquVar);
        } catch (Exception e) {
            throw new cfpt("Handling reflection message. Get or create conversation Failed.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(aoer aoerVar, ezol ezolVar, String str, emfy emfyVar, emfv emfvVar, fcxy fcxyVar) throws Throwable {
        cfqv cfqvVar;
        cfra cfraVar;
        String str2;
        emfy emfyVar2;
        emfv emfvVar2;
        emfy emfyVar3;
        Exception exc;
        emfv emfvVar3;
        Conversation conversation;
        if (fcxyVar instanceof cfqv) {
            cfqvVar = (cfqv) fcxyVar;
            int i = cfqvVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqvVar.f = i - Integer.MIN_VALUE;
            } else {
                cfqvVar = new cfqv(this, fcxyVar);
            }
        }
        cfqv cfqvVar2 = cfqvVar;
        Object objH = cfqvVar2.d;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqvVar2.f;
        try {
            if (i2 == 0) {
                fctl.b(objH);
                cfqvVar2.a = aoerVar;
                cfqvVar2.b = str;
                cfqvVar2.c = emfyVar;
                cfqvVar2.g = emfvVar;
                cfqvVar2.f = 1;
                cfraVar = this;
                objH = cfraVar.h(ezolVar, str, emfyVar, emfvVar, cfqvVar2);
                if (objH != fcylVar) {
                    str2 = str;
                    emfyVar2 = emfyVar;
                    emfvVar2 = emfvVar;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                emfvVar3 = (emfv) cfqvVar2.c;
                emfyVar3 = (emfy) cfqvVar2.b;
                str2 = (String) cfqvVar2.a;
                try {
                    fctl.b(objH);
                } catch (Exception e) {
                    exc = e;
                    p(str2, emfyVar3, emfvVar3, 10);
                    throw new cfpt("Handling reflection message. Get or create conversation Failed.", exc);
                }
                try {
                    conversation = (Conversation) objH;
                    if (conversation.c() instanceof alza) {
                        p(str2, emfyVar3, emfvVar3, 7);
                        throw new cfpt("Handling reflection message. MessageRepository is not BugleMessageRepository.");
                    }
                    ajmh ajmhVarC = conversation.c();
                    ajmhVarC.getClass();
                    return (alza) ajmhVarC;
                } catch (Exception e2) {
                    exc = e2;
                    p(str2, emfyVar3, emfvVar3, 10);
                    throw new cfpt("Handling reflection message. Get or create conversation Failed.", exc);
                }
            }
            emfvVar2 = cfqvVar2.g;
            emfyVar2 = (emfy) cfqvVar2.c;
            str2 = (String) cfqvVar2.b;
            aoerVar = (aoer) cfqvVar2.a;
            fctl.b(objH);
            cfraVar = this;
            eiju eijuVarO = ((ajln) cfraVar.d.b()).o(Optional.of(aoerVar), ekgb.r((Recipient) objH), null);
            eijuVarO.getClass();
            cfqvVar2.a = str2;
            cfqvVar2.b = emfyVar2;
            cfqvVar2.c = emfvVar2;
            cfqvVar2.g = null;
            cfqvVar2.f = 2;
            objH = fdxs.c(eijuVarO, cfqvVar2);
            if (objH != fcylVar) {
                emfyVar3 = emfyVar2;
                emfvVar3 = emfvVar2;
                conversation = (Conversation) objH;
                if (conversation.c() instanceof alza) {
                }
            }
            return fcylVar;
        } catch (Exception e3) {
            emfyVar3 = emfyVar2;
            exc = e3;
            emfvVar3 = emfvVar2;
            p(str2, emfyVar3, emfvVar3, 10);
            throw new cfpt("Handling reflection message. Get or create conversation Failed.", exc);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (r8 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ezol ezolVar, fcxy fcxyVar) throws Throwable {
        cfqw cfqwVar;
        if (fcxyVar instanceof cfqw) {
            cfqwVar = (cfqw) fcxyVar;
            int i = cfqwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqwVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqwVar = new cfqw(this, fcxyVar);
            }
        }
        Object objG = cfqwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqwVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awjh awjhVar = (awjh) this.g.b();
            cfqwVar.c = 1;
            objG = awjhVar.g(ezolVar, cfqwVar);
            if (objG != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objG);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) objG;
                if (resolvedRecipient != null) {
                    return resolvedRecipient;
                }
                throw new cfpt("Recipient cannot be null.");
            }
            fctl.b(objG);
            eiju eijuVarP = ((anty) this.c.b()).p(((alfq) this.h.b()).b((aubq) objG));
            cfqwVar.c = 3;
            objG = fdxs.c(eijuVarP, cfqwVar);
        }
        awjh awjhVar2 = (awjh) this.g.b();
        cfqwVar.c = 2;
        objG = awjhVar2.i((awjl) objG, cfqwVar);
        if (objG != fcylVar) {
            eiju eijuVarP2 = ((anty) this.c.b()).p(((alfq) this.h.b()).b((aubq) objG));
            cfqwVar.c = 3;
            objG = fdxs.c(eijuVarP2, cfqwVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
    
        if (r11 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ezol ezolVar, String str, emfy emfyVar, emfv emfvVar, fcxy fcxyVar) throws Throwable {
        cfqx cfqxVar;
        String str2;
        emfy emfyVar2;
        emfv emfvVar2;
        if (fcxyVar instanceof cfqx) {
            cfqxVar = (cfqx) fcxyVar;
            int i = cfqxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqxVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqxVar = new cfqx(this, fcxyVar);
            }
        }
        Object objG = cfqxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqxVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awjh awjhVar = (awjh) this.g.b();
            cfqxVar.d = str;
            cfqxVar.e = emfyVar;
            cfqxVar.f = emfvVar;
            cfqxVar.c = 1;
            objG = awjhVar.g(ezolVar, cfqxVar);
            if (objG != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            emfvVar = cfqxVar.f;
            emfyVar = cfqxVar.e;
            str = cfqxVar.d;
            fctl.b(objG);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                emfvVar2 = cfqxVar.f;
                emfyVar2 = cfqxVar.e;
                str2 = cfqxVar.d;
                fctl.b(objG);
                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) objG;
                if (resolvedRecipient != null) {
                    return resolvedRecipient;
                }
                p(str2, emfyVar2, emfvVar2, 20);
                throw new cfpt("Recipient cannot be null.");
            }
            emfvVar2 = cfqxVar.f;
            emfyVar2 = cfqxVar.e;
            str2 = cfqxVar.d;
            fctl.b(objG);
            eiju eijuVarP = ((anty) this.c.b()).p(((alfq) this.h.b()).b((aubq) objG));
            cfqxVar.d = str2;
            cfqxVar.e = emfyVar2;
            cfqxVar.f = emfvVar2;
            cfqxVar.c = 3;
            objG = fdxs.c(eijuVarP, cfqxVar);
        }
        awjh awjhVar2 = (awjh) this.g.b();
        cfqxVar.d = str;
        cfqxVar.e = emfyVar;
        cfqxVar.f = emfvVar;
        cfqxVar.c = 2;
        objG = awjhVar2.i((awjl) objG, cfqxVar);
        if (objG != fcylVar) {
            emfy emfyVar3 = emfyVar;
            str2 = str;
            emfyVar2 = emfyVar3;
            emfvVar2 = emfvVar;
            eiju eijuVarP2 = ((anty) this.c.b()).p(((alfq) this.h.b()).b((aubq) objG));
            cfqxVar.d = str2;
            cfqxVar.e = emfyVar2;
            cfqxVar.f = emfvVar2;
            cfqxVar.c = 3;
            objG = fdxs.c(eijuVarP2, cfqxVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, String str2, emfy emfyVar, emfv emfvVar, fcxy fcxyVar) throws Throwable {
        cfqy cfqyVar;
        Object next;
        if (fcxyVar instanceof cfqy) {
            cfqyVar = (cfqy) fcxyVar;
            int i = cfqyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqyVar.c = i - Integer.MIN_VALUE;
            } else {
                cfqyVar = new cfqy(this, fcxyVar);
            }
        }
        Object objC = cfqyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfqyVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarB = ((aofc) this.b.b()).a().b();
                eijuVarB.getClass();
                cfqyVar.d = str;
                cfqyVar.e = str2;
                cfqyVar.f = emfyVar;
                cfqyVar.g = emfvVar;
                cfqyVar.c = 1;
                objC = fdxs.c(eijuVarB, cfqyVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                emfvVar = cfqyVar.g;
                emfyVar = cfqyVar.f;
                str2 = cfqyVar.e;
                str = cfqyVar.d;
                fctl.b(objC);
            }
            ekgb ekgbVar = (ekgb) objC;
            ekgbVar.getClass();
            Iterator<E> it = ekgbVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (fdbq.f(((alqm) ((aoer) next).o().get()).j(), str2)) {
                    break;
                }
            }
            next.getClass();
            return (aoer) next;
        } catch (Exception e) {
            p(str, emfyVar, emfvVar, 6);
            throw new cfpt("Find selfIdentity failed.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4 A[Catch: Exception -> 0x006f, PHI: r10 r12 r13 r14
      0x00d4: PHI (r10v7 java.lang.String) = (r10v6 java.lang.String), (r10v13 java.lang.String) binds: [B:43:0x00d2, B:25:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r12v6 emfy) = (r12v5 emfy), (r12v9 emfy) binds: [B:43:0x00d2, B:25:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r13v5 emfv) = (r13v4 emfv), (r13v8 emfv) binds: [B:43:0x00d2, B:25:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r14v18 java.lang.Object) = (r14v17 java.lang.Object), (r14v1 java.lang.Object) binds: [B:43:0x00d2, B:25:0x0056] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:25:0x0056, B:44:0x00d4, B:28:0x0061, B:42:0x00b8, B:31:0x006b, B:40:0x009c, B:37:0x0084), top: B:60:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b A[Catch: Exception -> 0x0049, TryCatch #1 {Exception -> 0x0049, blocks: (B:20:0x0044, B:48:0x0103, B:50:0x010b, B:52:0x010f, B:53:0x0116), top: B:62:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f A[Catch: Exception -> 0x0049, TryCatch #1 {Exception -> 0x0049, blocks: (B:20:0x0044, B:48:0x0103, B:50:0x010b, B:52:0x010f, B:53:0x0116), top: B:62:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, ezol ezolVar, emfy emfyVar, emfv emfvVar, fcxy fcxyVar) throws Throwable {
        cfqz cfqzVar;
        Exception exc;
        Object obj;
        if (fcxyVar instanceof cfqz) {
            cfqzVar = (cfqz) fcxyVar;
            int i = cfqzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqzVar.d = i - Integer.MIN_VALUE;
            } else {
                cfqzVar = new cfqz(this, fcxyVar);
            }
        }
        cfqz cfqzVar2 = cfqzVar;
        Object objH = cfqzVar2.b;
        Object obj2 = fcyl.a;
        int i2 = cfqzVar2.d;
        try {
            if (i2 == 0) {
                fctl.b(objH);
                if (((Boolean) cbpz.g.e()).booleanValue()) {
                    awxo awxoVar = (awxo) this.e.b();
                    cfqzVar2.e = str;
                    cfqzVar2.f = emfyVar;
                    cfqzVar2.g = emfvVar;
                    cfqzVar2.d = 1;
                    objH = awxoVar.h(ezolVar, cfqzVar2);
                    if (objH == obj2) {
                    }
                } else {
                    String str2 = ezolVar.c;
                    str2.getClass();
                    cfqzVar2.d = 5;
                    Object objI = i(str, str2, emfyVar, emfvVar, cfqzVar2);
                    if (objI != obj2) {
                        return objI;
                    }
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    emfvVar = cfqzVar2.g;
                    emfyVar = cfqzVar2.f;
                    str = cfqzVar2.e;
                    fctl.b(objH);
                    eiju eijuVarE = ((aofc) this.b.b()).e((SelfIdentityId) objH);
                    cfqzVar2.e = str;
                    cfqzVar2.f = emfyVar;
                    cfqzVar2.g = emfvVar;
                    cfqzVar2.d = 3;
                    objH = fdxs.c(eijuVarE, cfqzVar2);
                    if (objH != obj2) {
                        aoer aoerVar = (aoer) ((Optional) objH).orElseThrow();
                        eiju eijuVarB = ((aofc) this.b.b()).a().b();
                        eijuVarB.getClass();
                        cfqzVar2.e = str;
                        cfqzVar2.f = emfyVar;
                        cfqzVar2.g = emfvVar;
                        cfqzVar2.a = aoerVar;
                        cfqzVar2.d = 4;
                        objH = fdxs.c(eijuVarB, cfqzVar2);
                        if (objH != obj2) {
                        }
                    }
                    return obj2;
                }
                if (i2 == 3) {
                    emfvVar = cfqzVar2.g;
                    emfyVar = cfqzVar2.f;
                    str = cfqzVar2.e;
                    fctl.b(objH);
                    aoer aoerVar2 = (aoer) ((Optional) objH).orElseThrow();
                    eiju eijuVarB2 = ((aofc) this.b.b()).a().b();
                    eijuVarB2.getClass();
                    cfqzVar2.e = str;
                    cfqzVar2.f = emfyVar;
                    cfqzVar2.g = emfvVar;
                    cfqzVar2.a = aoerVar2;
                    cfqzVar2.d = 4;
                    objH = fdxs.c(eijuVarB2, cfqzVar2);
                    if (objH != obj2) {
                        obj = aoerVar2;
                        if (((ekgb) objH).contains(obj)) {
                        }
                    }
                    return obj2;
                }
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objH);
                    return objH;
                }
                obj = cfqzVar2.a;
                emfvVar = cfqzVar2.g;
                emfyVar = cfqzVar2.f;
                String str3 = cfqzVar2.e;
                try {
                    fctl.b(objH);
                    if (((ekgb) objH).contains(obj)) {
                        throw new cfpt("selfIdentity is not active.");
                    }
                    obj.getClass();
                    return obj;
                } catch (Exception e) {
                    exc = e;
                    str = str3;
                    p(str, emfyVar, emfvVar, 6);
                    throw new cfpt("Find selfIdentity failed.", exc);
                }
            }
            emfvVar = cfqzVar2.g;
            emfyVar = cfqzVar2.f;
            str = cfqzVar2.e;
            fctl.b(objH);
            aoew aoewVar = (aoew) this.f.b();
            axcm axcmVarB = ((awxn) objH).b();
            cfqzVar2.e = str;
            cfqzVar2.f = emfyVar;
            cfqzVar2.g = emfvVar;
            cfqzVar2.d = 2;
            objH = aoewVar.a(axcmVarB, cfqzVar2);
            if (objH != obj2) {
                eiju eijuVarE2 = ((aofc) this.b.b()).e((SelfIdentityId) objH);
                cfqzVar2.e = str;
                cfqzVar2.f = emfyVar;
                cfqzVar2.g = emfvVar;
                cfqzVar2.d = 3;
                objH = fdxs.c(eijuVarE2, cfqzVar2);
                if (objH != obj2) {
                }
            }
            return obj2;
        } catch (Exception e2) {
            exc = e2;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: emmq.a(emfs):emga */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(String str, emfy emfyVar, emfv emfvVar) {
        emfyVar.getClass();
        emfvVar.getClass();
        if (((Boolean) cbpz.i.e()).booleanValue()) {
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellgVar.getClass();
            elgr.g(ellf.RCS_REFLECTION_EVENT, ellgVar);
            emfs emfsVar = (emfs) emga.a.createBuilder();
            emfsVar.getClass();
            emmq.b(str, emfsVar);
            emmq.d(emfyVar, emfsVar);
            emmq.c(emfvVar, emfsVar);
            emmq.e(4, emfsVar);
            emmq.f(2, emfsVar);
            elgr.h(emmq.a(emfsVar), ellgVar);
            fcsu fcsuVar = this.a;
            ((cfpv) fcsuVar.b()).a(elgr.a(ellgVar));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(String str, emfy emfyVar, emfv emfvVar, int i) {
        str.getClass();
        emfyVar.getClass();
        emfvVar.getClass();
        if (((Boolean) cbpz.i.e()).booleanValue()) {
            ellg ellgVar = (ellg) ellh.a.createBuilder();
            ellgVar.getClass();
            elgr.g(ellf.RCS_REFLECTION_EVENT, ellgVar);
            emfs emfsVar = (emfs) emga.a.createBuilder();
            emfsVar.getClass();
            emmq.b(str, emfsVar);
            emmq.d(emfyVar, emfsVar);
            emmq.c(emfvVar, emfsVar);
            emmq.e(3, emfsVar);
            emmq.f(3, emfsVar);
            emfsVar.copyOnWrite();
            emga emgaVar = (emga) emfsVar.instance;
            emgaVar.g = i - 1;
            emgaVar.b |= 16;
            elgr.h(emmq.a(emfsVar), ellgVar);
            ((cfpv) this.a.b()).a(elgr.a(ellgVar));
        }
    }
}
