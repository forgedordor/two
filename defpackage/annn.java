package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Instant;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class annn implements annz {
    public final fdjx a;
    public final bydb b;
    public final anpj c;
    public final anpj d;
    public final anpj e;
    private final fdjx g;
    private final fcsu h;
    private cquc j;
    public final AtomicBoolean f = new AtomicBoolean(false);
    private final Object i = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public annn(fdjx fdjxVar, fdjx fdjxVar2, bydb bydbVar, fcsu fcsuVar, anpj anpjVar, anpj anpjVar2, anpj anpjVar3) {
        this.a = fdjxVar;
        this.g = fdjxVar2;
        this.b = bydbVar;
        this.h = fcsuVar;
        this.c = anpjVar;
        this.d = anpjVar2;
        this.e = anpjVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.annz
    public final eiju a(Instant instant) {
        instant.getClass();
        return auvw.c(this.g, fcyi.a, fdjz.a, new annl(this, instant, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Instant instant, fcxy fcxyVar) throws Throwable {
        annm annmVar;
        cquc cqucVarA;
        Throwable th;
        cquc cqucVar;
        Instant instant2;
        Object obj;
        ?? r1;
        ajts ajtsVar;
        if (fcxyVar instanceof annm) {
            annmVar = (annm) fcxyVar;
            int i = annmVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                annmVar.e = i - Integer.MIN_VALUE;
            } else {
                annmVar = new annm(this, fcxyVar);
            }
        }
        Object objC = annmVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = annmVar.e;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            anpj anpjVar = this.e;
            cqucVarA = anpjVar.a(new anpi() { // from class: annj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.anpi
                public final eiju a() {
                    return eijx.e(null);
                }
            });
            try {
                eiju eijuVarB = anpjVar.b();
                eijuVarB.getClass();
                annmVar.f = instant;
                annmVar.a = cqucVarA;
                annmVar.e = 1;
                objC = fdxs.c(eijuVarB, annmVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            } catch (Throwable th2) {
                th = th2;
                cqucVar = cqucVarA;
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = annmVar.b;
            r1 = annmVar.a;
            Instant instant3 = annmVar.f;
            try {
                fctl.b(objC);
                instant2 = instant3;
                r1 = r1;
                ajtsVar = (ajts) objC;
                ConversationId conversationIdD = ajtsVar.d();
                conversationIdD.getClass();
                ConversationIdType conversationIdType = ((BugleConversationId) conversationIdD).a;
                bycy bycyVar = (bycy) this.h.b();
                if (!ajtsVar.S() && !((amlm) obj).e().g) {
                    z = false;
                }
                bycyVar.f(conversationIdType, z, ((amlm) obj).s(), instant2, ajtsVar.h());
                fczl.a(r1, null);
                return fctx.a;
            } catch (Throwable th3) {
                th = th3;
                cqucVar = r1;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(cqucVar, th);
                    throw th4;
                }
            }
        }
        ?? r13 = annmVar.a;
        Instant instant4 = annmVar.f;
        try {
            fctl.b(objC);
            cqucVarA = r13;
            instant = instant4;
        } catch (Throwable th5) {
            cqucVar = r13;
            th = th5;
            throw th;
        }
        objC.getClass();
        amlm amlmVar = (amlm) objC;
        eiju eijuVarB2 = this.c.b();
        eijuVarB2.getClass();
        annmVar.f = instant;
        annmVar.a = cqucVarA;
        annmVar.b = amlmVar;
        annmVar.e = 2;
        Object objC2 = fdxs.c(eijuVarB2, annmVar);
        if (objC2 != fcylVar) {
            instant2 = instant;
            obj = amlmVar;
            objC = objC2;
            r1 = cqucVarA;
            ajtsVar = (ajts) objC;
            ConversationId conversationIdD2 = ajtsVar.d();
            conversationIdD2.getClass();
            ConversationIdType conversationIdType2 = ((BugleConversationId) conversationIdD2).a;
            bycy bycyVar2 = (bycy) this.h.b();
            if (!ajtsVar.S()) {
                z = false;
            }
            bycyVar2.f(conversationIdType2, z, ((amlm) obj).s(), instant2, ajtsVar.h());
            fczl.a(r1, null);
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.annz
    public final void c() {
        synchronized (this.i) {
            if (this.j != null) {
                throw new IllegalStateException("Check failed.");
            }
            if (!this.f.compareAndSet(false, true)) {
                throw new IllegalStateException("Check failed.");
            }
            this.j = this.e.a(new anpi() { // from class: anni
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.anpi
                public final eiju a() {
                    annn annnVar = this.a;
                    return auvw.c(annnVar.a, fcyi.a, fdjz.a, new annk(annnVar, null));
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.annz
    public final void d() {
        cquc cqucVar;
        synchronized (this.i) {
            this.f.set(false);
            cqucVar = this.j;
            this.j = null;
        }
        if (cqucVar != null) {
            cqucVar.a();
        }
    }
}
