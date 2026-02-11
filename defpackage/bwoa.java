package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwoa extends cayv {
    public static final cqce a = cqce.g("BugleE2eeEtouffee", "SyncGroupThenEncryptionStatusWorkHandler");
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/groupsync/SyncGroupThenEncryptionStatusWorkHandler");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fdjx j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwoa(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fdjx fdjxVar, fdjx fdjxVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.g = fcsuVar;
        this.h = fcsuVar2;
        this.b = fcsuVar3;
        this.c = fcsuVar4;
        this.i = fcsuVar5;
        this.d = fcsuVar6;
        this.e = fcsuVar7;
        this.j = fdjxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("SyncGroupThenEncryptionStatusWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = bwnv.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        bwnv bwnvVar = (bwnv) evuhVar;
        bwnvVar.getClass();
        cqbd cqbdVarC = a.c();
        cqbdVarC.I("Begin sync for group and conversation etouffee status");
        cqbdVarC.r();
        return auvw.c(this.j, fcyi.a, fdjz.a, new bwny(this, bwnvVar, barn.b(bwnvVar.c), null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(ConversationIdType conversationIdType, aubq aubqVar, fcxy fcxyVar) {
        bwnx bwnxVar;
        if (fcxyVar instanceof bwnx) {
            bwnxVar = (bwnx) fcxyVar;
            int i = bwnxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwnxVar.c = i - Integer.MIN_VALUE;
            } else {
                bwnxVar = new bwnx(this, fcxyVar);
            }
        }
        Object obj = bwnxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwnxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (aubqVar == null || fdbq.f(aubqVar, aubq.a)) {
                ekrw ekrwVarJ = f.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.s, conversationIdType);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/groupsync/SyncGroupThenEncryptionStatusWorkHandler", "kickOffEncryptionStatusUpdater", 152, "SyncGroupThenEncryptionStatusWorkHandler.kt")).q("selfChatEndpoint not available, not syncing etouffee status");
                return cbcw.k();
            }
            eiju eijuVarA = ((bvvb) this.h.b()).a(aubqVar, conversationIdType).a();
            bwnxVar.c = 1;
            if (fdxs.c(eijuVarA, bwnxVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(aubq aubqVar, String str, fcxy fcxyVar) {
        bwnz bwnzVar;
        aubq aubqVar2;
        cnas cnasVar;
        if (fcxyVar instanceof bwnz) {
            bwnzVar = (bwnz) fcxyVar;
            int i = bwnzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwnzVar.d = i - Integer.MIN_VALUE;
            } else {
                bwnzVar = new bwnz(this, fcxyVar);
            }
        }
        Object obj = bwnzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bwnzVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            cnas cnasVar2 = (cnas) this.g.b();
            cnlh cnlhVar = (cnlh) this.i.b();
            bwnzVar.e = aubqVar;
            bwnzVar.f = str;
            bwnzVar.a = cnasVar2;
            bwnzVar.d = 1;
            Object objE = cnlhVar.e(aubqVar, null, bwnzVar);
            if (objE != fcylVar) {
                aubqVar2 = aubqVar;
                cnasVar = cnasVar2;
                obj = objE;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        Object obj2 = bwnzVar.a;
        str = bwnzVar.f;
        aubqVar2 = bwnzVar.e;
        fctl.b(obj);
        cnasVar = obj2;
        cnaz cnazVarA = cnasVar.a((eqfb) obj);
        bwnzVar.e = null;
        bwnzVar.f = null;
        bwnzVar.a = null;
        bwnzVar.d = 2;
        Object objB = cnazVarA.b(str, aubqVar2, bwnzVar);
        return objB == fcylVar ? fcylVar : objB;
    }
}
