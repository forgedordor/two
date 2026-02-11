package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akbp extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ akbq c;
    final /* synthetic */ ConversationId d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akbp(akbq akbqVar, ConversationId conversationId, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = akbqVar;
        this.d = conversationId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akbp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0111, code lost:
    
        if (r8 == r0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015e, code lost:
    
        if (r8 == r0) goto L79;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9 A[LOOP:0: B:44:0x00d3->B:46:0x00d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0122 A[PHI: r1 r8
      0x0122: PHI (r1v8 java.util.ArrayList) = (r1v10 java.util.ArrayList), (r1v11 java.util.ArrayList) binds: [B:58:0x011f, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r8v47 java.lang.Object) = (r8v42 java.lang.Object), (r8v0 java.lang.Object) binds: [B:58:0x011f, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ArrayList arrayList;
        Iterator it;
        akbq akbqVar;
        ArrayList arrayList2;
        int iOrdinal;
        fcyl fcylVar = fcyl.a;
        switch (this.b) {
            case 0:
                fctl.b(obj);
                cdni cdniVar = (cdni) this.c.e.b();
                this.b = 1;
                obj = cdniVar.a(this);
                if (obj != fcylVar) {
                    if (((Boolean) obj).booleanValue()) {
                        this.b = 2;
                        obj = cdmc.a();
                        if (obj != fcylVar) {
                            if (((Boolean) obj).booleanValue()) {
                                akbq akbqVar2 = this.c;
                                eiju eijuVarB = ((anty) akbqVar2.f.b()).e(this.d).b();
                                this.b = 4;
                                obj = fdxs.c(eijuVarB, this);
                                if (obj != fcylVar) {
                                    obj.getClass();
                                    Iterable iterable = (Iterable) obj;
                                    arrayList = new ArrayList(fcva.p(iterable, 10));
                                    it = iterable.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((ResolvedRecipient) it.next()).g());
                                    }
                                    akbqVar = this.c;
                                    if (akbqVar.i.a() && !akbqVar.j.a() && !akbqVar.k.a()) {
                                        anvh anvhVar = (anvh) akbqVar.d.b();
                                        this.b = 7;
                                        obj = anvhVar.b(arrayList, this);
                                        break;
                                    } else {
                                        ConversationId conversationId = this.d;
                                        this.a = arrayList;
                                        this.b = 5;
                                        obj = akbqVar.h(conversationId, this);
                                        arrayList2 = arrayList;
                                        if (obj != fcylVar) {
                                            iOrdinal = ((akbk) obj).ordinal();
                                            if (iOrdinal != 0) {
                                                anvh anvhVar2 = (anvh) this.c.d.b();
                                                this.a = null;
                                                this.b = 6;
                                                obj = anvhVar2.b(arrayList2, this);
                                                break;
                                            } else {
                                                if (iOrdinal == 1) {
                                                    return akbr.b;
                                                }
                                                if (iOrdinal == 2) {
                                                    return akbr.c;
                                                }
                                                if (iOrdinal == 3) {
                                                    return this.c.e() ? akbr.d : akbr.c;
                                                }
                                                throw new fctg();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    eksl ekslVar = (eksl) akbq.a.h();
                    ekslVar.X(cqnc.S, "ConversationTrustedContactsApi");
                    ekslVar.q("Devices not under supervision, conversation notification should always be posted.");
                    return akbr.b;
                }
                return fcylVar;
            case 1:
                fctl.b(obj);
                if (((Boolean) obj).booleanValue()) {
                }
                eksl ekslVar2 = (eksl) akbq.a.h();
                ekslVar2.X(cqnc.S, "ConversationTrustedContactsApi");
                ekslVar2.q("Devices not under supervision, conversation notification should always be posted.");
                return akbr.b;
            case 2:
                fctl.b(obj);
                if (((Boolean) obj).booleanValue()) {
                }
                eksl ekslVar22 = (eksl) akbq.a.h();
                ekslVar22.X(cqnc.S, "ConversationTrustedContactsApi");
                ekslVar22.q("Devices not under supervision, conversation notification should always be posted.");
                return akbr.b;
            case 3:
                fctl.b(obj);
                int iOrdinal2 = ((akbk) obj).ordinal();
                if (iOrdinal2 == 0) {
                    throw new IllegalStateException("Trusted contacts api did not return a valid supervision state for the conversation.");
                }
                if (iOrdinal2 == 1) {
                    return akbr.b;
                }
                if (iOrdinal2 == 2) {
                    return akbr.c;
                }
                if (iOrdinal2 == 3) {
                    return this.c.e() ? akbr.d : akbr.c;
                }
                throw new fctg();
            case 4:
                fctl.b(obj);
                obj.getClass();
                Iterable iterable2 = (Iterable) obj;
                arrayList = new ArrayList(fcva.p(iterable2, 10));
                it = iterable2.iterator();
                while (it.hasNext()) {
                }
                akbqVar = this.c;
                if (akbqVar.i.a()) {
                    break;
                }
                ConversationId conversationId2 = this.d;
                this.a = arrayList;
                this.b = 5;
                obj = akbqVar.h(conversationId2, this);
                arrayList2 = arrayList;
                if (obj != fcylVar) {
                }
                return fcylVar;
            case 5:
                Object obj2 = this.a;
                fctl.b(obj);
                arrayList2 = obj2;
                iOrdinal = ((akbk) obj).ordinal();
                if (iOrdinal != 0) {
                }
                break;
            case 6:
                fctl.b(obj);
                return ((Boolean) obj).booleanValue() ? akbr.b : this.c.e() ? akbr.d : akbr.c;
            default:
                fctl.b(obj);
                return ((Boolean) obj).booleanValue() ? akbr.b : akbr.c;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akbp(this.c, this.d, fcxyVar);
    }
}
