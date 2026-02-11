package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akbm extends fcyz implements fdat {
    int a;
    final /* synthetic */ akbq b;
    final /* synthetic */ ConversationId c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akbm(akbq akbqVar, ConversationId conversationId, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = akbqVar;
        this.c = conversationId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akbm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8 A[PHI: r9
      0x00d8: PHI (r9v36 java.lang.Object) = (r9v31 java.lang.Object), (r9v0 java.lang.Object) binds: [B:44:0x00d5, B:9:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            akbq akbqVar = this.b;
            if (!akbqVar.h.a()) {
                return akbk.a;
            }
            cdni cdniVar = (cdni) akbqVar.e.b();
            this.a = 1;
            obj = cdniVar.a(this);
            if (obj != fcylVar) {
            }
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                if (((Boolean) obj).booleanValue()) {
                    akbq akbqVar2 = this.b;
                    ConversationId conversationId = this.c;
                    if (conversationId.a() != aklm.BUGLE) {
                        ((eksl) akbq.a.j()).q("ConversationParentSupervisionState is not supported on non Bugle conversations.");
                        return akbk.a;
                    }
                    eiju eijuVarB = ((anty) akbqVar2.f.b()).e(conversationId).b();
                    this.a = 4;
                    obj = fdxs.c(eijuVarB, this);
                    if (obj != fcylVar) {
                    }
                }
                eksl ekslVar = (eksl) akbq.a.h();
                ekslVar.X(cqnc.S, "ConversationTrustedContactsApi");
                ekslVar.q("Devices not under supervision, conversation is always trusted.");
                return akbk.b;
            }
            if (i == 3) {
                fctl.b(obj);
                int iIntValue = ((Number) obj).intValue();
                akbq akbqVar3 = this.b;
                ((dzuc) akbqVar3.m.b()).f(null, cdmd.f, null, dzua.SUCCESS);
                return iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? akbk.a : akbk.d : akbk.c : akbk.b;
            }
            fctl.b(obj);
            if (i == 4) {
                obj.getClass();
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ResolvedRecipient) it.next()).g());
                }
                Set setAv = fcva.av(arrayList);
                anvh anvhVar = (anvh) this.b.d.b();
                this.a = 5;
                obj = anvhVar.c(setAv, this);
                if (obj != fcylVar) {
                }
            }
            if (i != 5) {
                return obj;
            }
            cdml cdmlVar = (cdml) this.b.g.b();
            this.a = 6;
            Object objA = cdmlVar.a((Map) obj, this);
            return objA == fcylVar ? fcylVar : objA;
        }
        fctl.b(obj);
        if (((Boolean) obj).booleanValue()) {
            this.a = 2;
            obj = cdmc.a();
            if (obj != fcylVar) {
                if (((Boolean) obj).booleanValue()) {
                }
            }
        }
        eksl ekslVar2 = (eksl) akbq.a.h();
        ekslVar2.X(cqnc.S, "ConversationTrustedContactsApi");
        ekslVar2.q("Devices not under supervision, conversation is always trusted.");
        return akbk.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akbm(this.b, this.c, fcxyVar);
    }
}
