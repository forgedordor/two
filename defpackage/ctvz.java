package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctvz implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctwh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctvz(fdpm fdpmVar, ctwh ctwhVar) {
        this.a = fdpmVar;
        this.b = ctwhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v11, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r12.fO(r3, r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctvy ctvyVar;
        fdpm fdpmVar;
        eiju eijuVarL;
        fdpm fdpmVar2;
        int iA;
        fdpm fdpmVar3;
        if (fcxyVar instanceof ctvy) {
            ctvyVar = (ctvy) fcxyVar;
            int i = ctvyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctvyVar.b = i - Integer.MIN_VALUE;
            } else {
                ctvyVar = new ctvy(this, fcxyVar);
            }
        }
        Object obj2 = ctvyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctvyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpmVar = this.a;
            aoer aoerVar = (aoer) obj;
            if (aoerVar == null) {
                ekrw ekrwVarJ = ctwh.b.j();
                ekrwVarJ.X(eksq.a, "BugleContacts");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/startchat/rcs/RcsGroupChatCapabilityCollector$special$$inlined$map$1$2", "emit", 87, "RcsGroupChatCapabilityCollector.kt")).q("Self identity is not present.");
            }
            if (aoerVar != null && (eijuVarL = aoerVar.l()) != null) {
                ctvyVar.c = fdpmVar;
                ctvyVar.b = 1;
                Object objC = fdxs.c(eijuVarL, ctvyVar);
                if (objC != fcylVar) {
                    obj2 = objC;
                    fdpmVar2 = fdpmVar;
                }
                return fcylVar;
            }
            fdpm fdpmVar4 = fdpmVar;
            iA = Integer.MAX_VALUE;
            fdpmVar3 = fdpmVar4;
            ekrw ekrwVarE = ctwh.b.e();
            ekrwVarE.X(eksq.a, "BugleContacts");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/startchat/rcs/RcsGroupChatCapabilityCollector$special$$inlined$map$1$2", "emit", 91, "RcsGroupChatCapabilityCollector.kt")).r("Max group size: %d", iA);
            ctvx ctvxVar = new ctvx(this.b.g.a(-1).e(), iA - 1);
            ctvyVar.c = null;
            ctvyVar.b = 2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            Object obj3 = ctvyVar.c;
            fctl.b(obj2);
            fdpmVar2 = obj3;
        }
        aoip aoipVar = (aoip) obj2;
        if (aoipVar != null) {
            iA = aoipVar.a();
            fdpmVar3 = fdpmVar2;
            ekrw ekrwVarE2 = ctwh.b.e();
            ekrwVarE2.X(eksq.a, "BugleContacts");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/startchat/rcs/RcsGroupChatCapabilityCollector$special$$inlined$map$1$2", "emit", 91, "RcsGroupChatCapabilityCollector.kt")).r("Max group size: %d", iA);
            ctvx ctvxVar2 = new ctvx(this.b.g.a(-1).e(), iA - 1);
            ctvyVar.c = null;
            ctvyVar.b = 2;
        } else {
            fdpmVar = fdpmVar2;
            fdpm fdpmVar42 = fdpmVar;
            iA = Integer.MAX_VALUE;
            fdpmVar3 = fdpmVar42;
            ekrw ekrwVarE22 = ctwh.b.e();
            ekrwVarE22.X(eksq.a, "BugleContacts");
            ((ekrd) ekrwVarE22.h("com/google/android/apps/messaging/startchat/rcs/RcsGroupChatCapabilityCollector$special$$inlined$map$1$2", "emit", 91, "RcsGroupChatCapabilityCollector.kt")).r("Max group size: %d", iA);
            ctvx ctvxVar22 = new ctvx(this.b.g.a(-1).e(), iA - 1);
            ctvyVar.c = null;
            ctvyVar.b = 2;
        }
    }
}
