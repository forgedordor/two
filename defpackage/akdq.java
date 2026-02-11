package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akdq extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ aqny c;
    final /* synthetic */ aujb d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akdq(aqny aqnyVar, aujb aujbVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = aqnyVar;
        this.d = aujbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        akdq akdqVar = new akdq(this.c, this.d, (fcxy) obj3);
        akdqVar.e = (akdu) obj;
        akdqVar.b = (cayy) obj2;
        return akdqVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        if (r1 != r7) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0115, code lost:
    
        if (r0 == r7) goto L34;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cayy cayyVar;
        Object objA;
        aujb aujbVar;
        Object objE;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i != 0) {
                if (i != 1) {
                    fctl.b(obj);
                    objA = obj;
                    return (cbcw) objA;
                }
                aujbVar = (aujb) this.b;
                cayy cayyVar2 = (cayy) this.e;
                fctl.b(obj);
                cayyVar = cayyVar2;
                objE = obj;
                return aujbVar.b((chvf) objE, cayyVar);
            }
            fctl.b(obj);
            akdu akduVar = (akdu) this.e;
            cayyVar = (cayy) this.b;
            if (this.c.a()) {
                cidt cidtVar = akduVar.d;
                if (cidtVar == null) {
                    cidtVar = cidt.a;
                }
                cidtVar.getClass();
                aufs aufsVar = (aufs) aufx.a.createBuilder();
                aufsVar.getClass();
                aufy.c(aufw.USER, aufsVar);
                aufy.b(aufu.HIGH, aufsVar);
                aufy.d(aufsVar);
                aufx aufxVarA = aufy.a(aufsVar);
                awky awkyVar = akduVar.g;
                if (awkyVar == null) {
                    awkyVar = awky.a;
                }
                awkyVar.getClass();
                awjl awjlVarA = awjj.a(awkyVar);
                boolean z = akduVar.e;
                aubq aubqVar = akduVar.f;
                if (aubqVar == null) {
                    aubqVar = aubq.a;
                }
                aubqVar.getClass();
                aubq aubqVar2 = aubqVar;
                aujbVar = this.d;
                int i2 = fdcj.a;
                chfd chfdVar = new chfd(cidtVar, new fdbi(cidt.class), aujbVar.e.b(new fdbi(cidtVar.getClass())).b);
                this.e = cayyVar;
                this.b = aujbVar;
                this.a = 1;
                objE = aujbVar.e(chfdVar, aubqVar2, awjlVarA, aufxVarA, z, this);
            } else {
                aujb aujbVar2 = this.d;
                cidt cidtVar2 = akduVar.d;
                if (cidtVar2 == null) {
                    cidtVar2 = cidt.a;
                }
                cidt cidtVar3 = cidtVar2;
                cidtVar3.getClass();
                BugleConversationId bugleConversationId = new BugleConversationId(akduVar.c);
                aufs aufsVar2 = (aufs) aufx.a.createBuilder();
                aufsVar2.getClass();
                aufy.c(aufw.USER, aufsVar2);
                aufy.b(aufu.HIGH, aufsVar2);
                aufy.d(aufsVar2);
                fcyh fcyhVar = aujbVar2.b;
                aufx aufxVarA2 = aufy.a(aufsVar2);
                fcyh fcyhVarA = eicg.a(fcyhVar);
                akdp akdpVar = new akdp(null, bugleConversationId, aujbVar2, cidtVar3, aufxVarA2, cayyVar);
                this.e = null;
                this.a = 2;
                objA = fdin.a(fcyhVarA, akdpVar, this);
            }
            return fcylVar;
        } catch (Exception e) {
            ((ekrd) ((ekrd) aujb.a.j()).g(e).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleWorkForDestination", 92, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send failed.");
            return cbcw.k();
        }
    }
}
