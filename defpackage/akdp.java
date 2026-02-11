package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akdp extends fcyz implements fdat {
    int a;
    Object b;
    final /* synthetic */ BugleConversationId c;
    final /* synthetic */ aujb d;
    final /* synthetic */ evuh e;
    final /* synthetic */ aufx f;
    final /* synthetic */ cayy g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akdp(fcxy fcxyVar, BugleConversationId bugleConversationId, aujb aujbVar, evuh evuhVar, aufx aufxVar, cayy cayyVar) {
        super(2, fcxyVar);
        this.c = bugleConversationId;
        this.d = aujbVar;
        this.e = evuhVar;
        this.f = aufxVar;
        this.g = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akdp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010d, code lost:
    
        if (r1 == r7) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cd  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        ajts ajtsVar;
        Object objA;
        Object objD;
        ajts ajtsVar2;
        Object obj2;
        aujb aujbVar;
        Object objG;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            try {
                if (i == 0) {
                    fctl.b(obj);
                    ekrd ekrdVar = (ekrd) aujb.a.e().h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler$handleWorkWithConversationId$$inlined$withLegacyPropagatingContext$1", "invokeSuspend$$forInline", 110, "RcsProtoMessageSenderHandler.kt");
                    BugleConversationId bugleConversationId = this.c;
                    ekrdVar.t("Preparing to send RCS proto message for conversation %s.", bugleConversationId);
                    aujb aujbVar2 = this.d;
                    this.a = 1;
                    objC = aujbVar2.c(bugleConversationId, this);
                    if (objC == fcylVar) {
                    }
                    return fcylVar;
                }
                if (i == 1) {
                    fctl.b(obj);
                    objC = obj;
                } else {
                    if (i == 2) {
                        ajtsVar = (ajts) this.h;
                        fctl.b(obj);
                        objA = obj;
                        asrg asrgVar = (asrg) objA;
                        aujb aujbVar3 = this.d;
                        BugleConversationId bugleConversationId2 = this.c;
                        this.h = ajtsVar;
                        this.b = asrgVar;
                        this.a = 3;
                        objD = aujbVar3.d(bugleConversationId2, this);
                        if (objD != fcylVar) {
                            ajtsVar2 = ajtsVar;
                            obj2 = asrgVar;
                            aubq aubqVar = (aubq) objD;
                            boolean zT = ajtsVar2.t();
                            Object obj3 = obj2;
                            aujbVar = this.d;
                            efnn efnnVar = aujbVar.e;
                            evuh evuhVar = this.e;
                            Class<?> cls = evuhVar.getClass();
                            int i2 = fdcj.a;
                            chfd chfdVar = new chfd(evuhVar, new fdbi(cidt.class), efnnVar.b(new fdbi(cls)).b);
                            aufx aufxVar = this.f;
                            this.h = aujbVar;
                            this.b = null;
                            this.a = 4;
                            objG = aujbVar.g(chfdVar, (asrg) obj3, aubqVar, aufxVar, zT, this);
                        }
                        return fcylVar;
                    }
                    if (i != 3) {
                        aujbVar = (aujb) this.h;
                        fctl.b(obj);
                        objG = obj;
                        return aujbVar.b((chvf) objG, this.g);
                    }
                    obj2 = this.b;
                    ajts ajtsVar3 = (ajts) this.h;
                    fctl.b(obj);
                    ajtsVar2 = ajtsVar3;
                    objD = obj;
                    aubq aubqVar2 = (aubq) objD;
                    boolean zT2 = ajtsVar2.t();
                    Object obj32 = obj2;
                    aujbVar = this.d;
                    efnn efnnVar2 = aujbVar.e;
                    evuh evuhVar2 = this.e;
                    Class<?> cls2 = evuhVar2.getClass();
                    int i22 = fdcj.a;
                    chfd chfdVar2 = new chfd(evuhVar2, new fdbi(cidt.class), efnnVar2.b(new fdbi(cls2)).b);
                    aufx aufxVar2 = this.f;
                    this.h = aujbVar;
                    this.b = null;
                    this.a = 4;
                    objG = aujbVar.g(chfdVar2, (asrg) obj32, aubqVar2, aufxVar2, zT2, this);
                }
                ajtsVar = (ajts) objC;
                aujb aujbVar4 = this.d;
                this.h = ajtsVar;
                this.a = 2;
                Object objC2 = ((anty) aujbVar4.c.b()).e(ajtsVar.d()).c();
                objC2.getClass();
                Iterable iterable = (Iterable) objC2;
                ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ResolvedRecipient) it.next()).g());
                }
                objA = aujbVar4.a(ajtsVar, ekfv.a(arrayList));
                if (objA != fcylVar) {
                    asrg asrgVar2 = (asrg) objA;
                    aujb aujbVar32 = this.d;
                    BugleConversationId bugleConversationId22 = this.c;
                    this.h = ajtsVar;
                    this.b = asrgVar2;
                    this.a = 3;
                    objD = aujbVar32.d(bugleConversationId22, this);
                    if (objD != fcylVar) {
                    }
                }
                return fcylVar;
            } catch (Exception e) {
                ((ekrd) ((ekrd) aujb.a.j()).g(e).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler$handleWorkWithConversationId$$inlined$withLegacyPropagatingContext$1", "invokeSuspend$$forInline", 232, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send failed.");
                return cbcw.k();
            }
        } catch (Exception e2) {
            ((ekrd) ((ekrd) aujb.a.j()).g(e2).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler$handleWorkWithConversationId$$inlined$withLegacyPropagatingContext$1", "invokeSuspend$$forInline", 126, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send for conversation failed.");
            return cbcw.k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        akdp akdpVar = new akdp(fcxyVar, this.c, this.d, this.e, this.f, this.g);
        akdpVar.h = obj;
        return akdpVar;
    }
}
