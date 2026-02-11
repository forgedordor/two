package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atxd {
    public final fdjx a;
    private final atya b;
    private final atxa c;
    private final asnl d;
    private final ekrg e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atxd(atya atyaVar, atxa atxaVar, asnl asnlVar, fdjx fdjxVar) {
        atyaVar.getClass();
        asnlVar.getClass();
        fdjxVar.getClass();
        this.b = atyaVar;
        this.c = atxaVar;
        this.d = asnlVar;
        this.a = fdjxVar;
        this.e = ekrg.c("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingRbmMessageProcessor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r2v16, resolved type: V */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0141, code lost:
    
        if (r2 == r4) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0195, code lost:
    
        if (r2 != r4) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aufh aufhVar, fcxy fcxyVar) throws Throwable {
        atxb atxbVar;
        String str;
        String str2;
        Optional optionalEmpty;
        Object objC;
        aufh aufhVar2 = aufhVar;
        if (fcxyVar instanceof atxb) {
            atxbVar = (atxb) fcxyVar;
            int i = atxbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atxbVar.c = i - Integer.MIN_VALUE;
            } else {
                atxbVar = new atxb(this, fcxyVar);
            }
        }
        Object objC2 = atxbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atxbVar.c;
        if (i2 == 0) {
            fctl.b(objC2);
            aubq aubqVar = aufhVar2.d;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            str = aubqVar.d;
            str.getClass();
            eyga eygaVar = aufhVar2.l;
            if (eygaVar == null) {
                eygaVar = eyga.a;
            }
            eyge eygeVar = eyge.a;
            evub evubVar = eygaVar.b;
            if (evubVar.containsKey("urn:rcs:google:")) {
                eygeVar = (eyge) evubVar.get("urn:rcs:google:");
            }
            if (eygeVar != null) {
                evub evubVar2 = eygeVar.b;
                str2 = evubVar2.containsKey("Agent-Name") ? (String) evubVar2.get("Agent-Name") : "";
            } else {
                str2 = null;
            }
            optionalEmpty = (str2 == null || str2.length() == 0) ? Optional.empty() : Optional.of(str2);
            eiju eijuVarD = this.d.d(str);
            eijuVarD.getClass();
            atxbVar.d = aufhVar2;
            atxbVar.e = str;
            atxbVar.f = optionalEmpty;
            atxbVar.c = 1;
            objC = fdxs.c(eijuVarD, atxbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objC2);
                atav atavVarA = ataw.a((cbcw) objC2);
                atavVarA.getClass();
                return atavVarA;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC2);
            objC2.getClass();
            return objC2;
        }
        Optional optional = atxbVar.f;
        str = atxbVar.e;
        aufh aufhVar3 = atxbVar.d;
        fctl.b(objC2);
        optionalEmpty = optional;
        aufhVar2 = aufhVar3;
        objC = objC2;
        ekrg ekrgVar = this.e;
        Boolean bool = (Boolean) objC;
        ekrd ekrdVar = (ekrd) ekrgVar.h();
        ekrz ekrzVar = cqnc.e;
        ekrdVar.X(ekrzVar, aufhVar2.j);
        ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingRbmMessageProcessor", "process", 51, "IncomingRbmMessageProcessor.kt");
        bool.getClass();
        ekrdVar2.H("Received RBM Message. Business Info present: %b, Agent Name present: %b", bool.booleanValue(), optionalEmpty.isPresent());
        if (bool.booleanValue() || !optionalEmpty.isEmpty()) {
            atya atyaVar = this.b;
            aufk aufkVar = (aufk) aufl.a.createBuilder();
            aufkVar.copyOnWrite();
            aufl auflVar = (aufl) aufkVar.instance;
            aufhVar2.getClass();
            auflVar.c = aufhVar2;
            auflVar.b |= 1;
            aufkVar.copyOnWrite();
            aufl auflVar2 = (aufl) aufkVar.instance;
            auflVar2.b |= 2;
            auflVar2.d = true;
            eiju eijuVarA = atyaVar.a((aufl) aufkVar.build());
            atxbVar.d = null;
            atxbVar.e = null;
            atxbVar.f = null;
            atxbVar.c = 3;
            objC2 = fdxs.c(eijuVarA, atxbVar);
        } else {
            ekrd ekrdVar3 = (ekrd) ekrgVar.h();
            ekrdVar3.X(ekrzVar, aufhVar2.j);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingRbmMessageProcessor", "process", 70, "IncomingRbmMessageProcessor.kt")).q("Queuing worker to download Business Info before processing message");
            atxa atxaVar = this.c;
            caxr caxrVar = new caxr();
            caxrVar.a = str;
            eiju eijuVarA2 = ((cazj) atxaVar.a.b()).a(cbcu.g("incoming_rbm_message_handler", aufhVar2, caxrVar.a())).a();
            eijuVarA2.getClass();
            atxbVar.d = null;
            atxbVar.e = null;
            atxbVar.f = null;
            atxbVar.c = 2;
            objC2 = fdxs.c(eijuVarA2, atxbVar);
        }
        return fcylVar;
    }
}
