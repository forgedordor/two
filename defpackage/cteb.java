package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cteb {
    private static final cqce d = cqce.g("Bugle", "ConversationXmsLatchUpdater");
    public final fcsu a;
    public final cogw b;
    public final eosc c;
    private final ajhd e;
    private final bxlc f;
    private final dqsn g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cteb(fcsu fcsuVar, ajhd ajhdVar, bxlc bxlcVar, dqsn dqsnVar, cogw cogwVar, eosc eoscVar) {
        this.a = fcsuVar;
        this.e = ajhdVar;
        this.f = bxlcVar;
        this.g = dqsnVar;
        this.b = cogwVar;
        this.c = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean d(boolean z, final ConversationIdType conversationIdType) {
        if (conversationIdType.b()) {
            cqbd cqbdVarD = d.d();
            cqbdVarD.I("Conversation ID empty, Failed to ");
            cqbdVarD.I(true == z ? "latch to" : "unlatch from");
            cqbdVarD.I("xMS.");
            cqbdVarD.r();
            return false;
        }
        bojh bojhVarR = ((bakt) this.a.b()).r(conversationIdType);
        if (bojhVarR == null) {
            cqbd cqbdVarE = d.e();
            cqbdVarE.I("Found conversation is null, failed to ");
            cqbdVarE.I(true == z ? "latch to" : "unlatch from");
            cqbdVarE.I("xMS.");
            cqbdVarE.r();
            return false;
        }
        if (bojhVarR.k() != 0) {
            d.q("xMS latching disabled for group conversations.");
            return false;
        }
        final int i = true != z ? 0 : 2;
        int iR = bojhVarR.r();
        if (iR == 2) {
            if (iR != i && ((Boolean) this.g.c("UpdateConversationXmsLatchAction#executeAction", new ejxr() { // from class: ctdz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejxr
                public final Object get() {
                    cteb ctebVar = this.a;
                    bakt baktVar = (bakt) ctebVar.a.b();
                    String[] strArr = botm.a;
                    bote boteVar = new bote();
                    boteVar.ap("updateLatch");
                    boteVar.V(i);
                    boteVar.Z(ctebVar.b.f().toEpochMilli());
                    return Boolean.valueOf(baktVar.aj(conversationIdType, boteVar));
                }
            })).booleanValue()) {
                cqbd cqbdVarC = d.c();
                cqbdVarC.I("Conversation");
                cqbdVarC.I(true == z ? "unlatched from" : "latched to");
                cqbdVarC.I("xMS.");
                cqbdVarC.r();
                this.f.d(conversationIdType);
                return true;
            }
        } else if (iR == 0) {
            iR = 0;
            if (iR != i) {
                cqbd cqbdVarC2 = d.c();
                cqbdVarC2.I("Conversation");
                cqbdVarC2.I(true == z ? "unlatched from" : "latched to");
                cqbdVarC2.I("xMS.");
                cqbdVarC2.r();
                this.f.d(conversationIdType);
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final ConversationIdType conversationIdType, final eljx eljxVar) {
        return eijx.g(new Callable() { // from class: ctdy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.a.b(conversationIdType, eljxVar));
            }
        }, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(ConversationIdType conversationIdType, eljx eljxVar) {
        ecem.b();
        cqbd cqbdVarD = d.d();
        cqbdVarD.I("Attempting to latch the conversation to XMS.");
        cqbdVarD.A("conversationId", conversationIdType);
        cqbdVarD.r();
        boolean zD = d(true, conversationIdType);
        if (zD) {
            this.e.p(conversationIdType, eljxVar);
        }
        return zD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(ConversationIdType conversationIdType, int i) {
        ecem.b();
        cqbd cqbdVarD = d.d();
        cqbdVarD.I("Attempting to unlatch the XMS conversation.");
        cqbdVarD.A("conversationId", conversationIdType);
        cqbdVarD.r();
        boolean zD = d(false, conversationIdType);
        if (zD) {
            this.e.af(conversationIdType, i);
        }
        return zD;
    }
}
