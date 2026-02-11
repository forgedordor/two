package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Instant;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwny extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bwoa c;
    final /* synthetic */ bwnv d;
    final /* synthetic */ ConversationIdType e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwny(bwoa bwoaVar, bwnv bwnvVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bwoaVar;
        this.d = bwnvVar;
        this.e = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwny) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v34, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0126 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        aubq aubqVar;
        aubq aubqVar2;
        Object objK;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            bwoa bwoaVar = this.c;
            bbca bbcaVar = (bbca) bwoaVar.b.b();
            bwnv bwnvVar = this.d;
            if (bbcaVar.b(bwnvVar.e) == null) {
                bwoa.a.r("Found null participant, only syncing etouffee status");
                ConversationIdType conversationIdType = this.e;
                aubq aubqVar3 = bwnvVar.f;
                if (aubqVar3 == null) {
                    aubqVar3 = aubq.a;
                }
                this.b = 1;
                Object objK2 = bwoaVar.k(conversationIdType, aubqVar3, this);
                if (objK2 != fcylVar) {
                    return objK2;
                }
            } else {
                if ((bwnvVar.b & 1) == 0) {
                    throw new IllegalStateException("Check failed.");
                }
                alrj alrjVar = (alrj) bwoaVar.d.b();
                aubq aubqVar4 = bwnvVar.f;
                if (aubqVar4 == null) {
                    aubqVar4 = aubq.a;
                }
                Optional optionalOf = Optional.of(alrjVar.b(aubqVar4));
                if ((1 & bwnvVar.b) == 0) {
                    throw new IllegalStateException("Check failed.");
                }
                aubqVar = bwnvVar.f;
                if (aubqVar == null) {
                    aubqVar = aubq.a;
                }
                aubqVar.getClass();
                if (optionalOf.isEmpty() || fdbq.f(aubqVar, aubq.a)) {
                    bwoa.a.r("RCS msisdn not available, only syncing etouffee status");
                    ConversationIdType conversationIdType2 = this.e;
                    this.b = 2;
                    Object objK3 = bwoaVar.k(conversationIdType2, aubqVar, this);
                    if (objK3 != fcylVar) {
                        return objK3;
                    }
                } else {
                    bakt baktVar = (bakt) bwoaVar.c.b();
                    ConversationIdType conversationIdType3 = this.e;
                    bojh bojhVar = (bojh) baktVar.C(ekgb.r(conversationIdType3)).get(conversationIdType3);
                    if (bojhVar == null) {
                        bwoa.a.r("found null conversation, skipping sync");
                        return cbcw.i();
                    }
                    Optional optionalP = bojhVar.P();
                    optionalP.getClass();
                    Long l = (Long) bwbt.x.e();
                    if (!optionalP.isEmpty()) {
                        Instant instant = (Instant) optionalP.get();
                        l.getClass();
                        if (!instant.plusMillis(l.longValue()).isBefore(((cogw) bwoaVar.e.b()).f())) {
                            bwoa bwoaVar2 = this.c;
                            ConversationIdType conversationIdType4 = this.e;
                            this.a = null;
                            this.b = 4;
                            objK = bwoaVar2.k(conversationIdType4, aubqVar, this);
                            if (objK != fcylVar) {
                                return objK;
                            }
                        }
                    }
                    String str = bwnvVar.d;
                    str.getClass();
                    this.a = aubqVar;
                    this.b = 3;
                    obj = bwoaVar.l(aubqVar, str, this);
                    if (obj != fcylVar) {
                        aubqVar2 = aubqVar;
                    }
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            return obj;
        }
        if (i == 2) {
            fctl.b(obj);
            return obj;
        }
        if (i != 3) {
            fctl.b(obj);
            return obj;
        }
        Object obj2 = this.a;
        fctl.b(obj);
        aubqVar2 = obj2;
        cqbd cqbdVarC = bwoa.a.c();
        cqbdVarC.c(this.e);
        cqbdVarC.A("groupSyncResult", (cnar) obj);
        cqbdVarC.r();
        aubqVar = aubqVar2;
        bwoa bwoaVar22 = this.c;
        ConversationIdType conversationIdType42 = this.e;
        this.a = null;
        this.b = 4;
        objK = bwoaVar22.k(conversationIdType42, aubqVar, this);
        if (objK != fcylVar) {
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bwny(this.c, this.d, this.e, fcxyVar);
    }
}
