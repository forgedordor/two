package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ajtq implements anpj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/BugleConversationLocalIdentitiesSupplier");
    public static final ekrz b = new ekrz("local_self_identities", String.class, false, false);
    public final BugleConversationId c;
    private final fdjx d;
    private final anpj e;
    private final anpj f;
    private final anpj g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajtq(fdjx fdjxVar, anpj anpjVar, anpj anpjVar2, anpj anpjVar3, BugleConversationId bugleConversationId) {
        fdjxVar.getClass();
        anpjVar.getClass();
        anpjVar2.getClass();
        anpjVar3.getClass();
        this.d = fdjxVar;
        this.e = anpjVar;
        this.f = anpjVar2;
        this.g = anpjVar3;
        this.c = bugleConversationId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(anpi anpiVar) {
        return cqty.b(this.g.a(anpiVar), this.e.a(anpiVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new ajtp(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new fcth("An operation is not implemented: Can't be implemented until BugleConversationPropertiesSupplier#getBlocking");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r7 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) {
        ajtn ajtnVar;
        if (fcxyVar instanceof ajtn) {
            ajtnVar = (ajtn) fcxyVar;
            int i = ajtnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajtnVar.c = i - Integer.MIN_VALUE;
            } else {
                ajtnVar = new ajtn(this, fcxyVar);
            }
        }
        Object objC = ajtnVar.a;
        Object obj = fcyl.a;
        int i2 = ajtnVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.f.b();
            eijuVarB.getClass();
            ajtnVar.c = 1;
            objC = fdxs.c(eijuVarB, ajtnVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objC);
                objC.getClass();
                return objC;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        fctl.b(objC);
        if (bvdi.d(((ajts) objC).A())) {
            ajtnVar.c = 3;
            Object objE = e(ajtnVar);
            if (objE != obj) {
                return objE;
            }
        } else {
            eiju eijuVarB2 = this.g.b();
            eijuVarB2.getClass();
            ajtnVar.c = 2;
            objC = fdxs.c(eijuVarB2, ajtnVar);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x00ee */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:48:0x00c7 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bd, code lost:
    
        if (r13 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ed, code lost:
    
        r13 = true;
        r7 = r7;
        r8 = r8;
        r9 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:33:0x00c7, B:34:0x00c9], limit reached: 49 */
    /* JADX WARN: Path cross not found for [B:33:0x00c7, B:37:0x00d3], limit reached: 49 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x009f -> B:33:0x00c7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00bd -> B:31:0x00bf). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ajto ajtoVar;
        ekgb ekgbVar;
        ekgb ekgbVar2;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof ajto) {
            ajtoVar = (ajto) fcxyVar;
            int i = ajtoVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajtoVar.h = i - Integer.MIN_VALUE;
            } else {
                ajtoVar = new ajto(this, fcxyVar);
            }
        }
        Object objC = ajtoVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = ajtoVar.h;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.g.b();
            eijuVarB.getClass();
            ajtoVar.h = 1;
            objC = fdxs.c(eijuVarB, ajtoVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
        } else if (i2 == 2) {
            Object obj = ajtoVar.a;
            fctl.b(objC);
            ekgbVar = obj;
            ekgbVar.getClass();
            ArrayList arrayList2 = new ArrayList();
            ekgbVar2 = (ekgb) objC;
            it = ekgbVar.iterator();
            arrayList = arrayList2;
            if (!it.hasNext()) {
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = ajtoVar.e;
            Object next = ajtoVar.d;
            Object obj3 = ajtoVar.c;
            Object obj4 = ajtoVar.b;
            Object obj5 = ajtoVar.a;
            fctl.b(objC);
            it = obj3;
            arrayList = obj4;
            ekgbVar2 = obj5;
            if (((aoio) objC).a()) {
                ekgbVar2.getClass();
                if (!ekgbVar2.isEmpty()) {
                    Iterator<E> it2 = ekgbVar2.iterator();
                    while (it2.hasNext()) {
                        if (fdbq.f(((ResolvedRecipient) it2.next()).g(), obj2)) {
                            break;
                        }
                    }
                }
            }
            boolean z = false;
            it = it;
            arrayList = arrayList;
            ekgbVar2 = ekgbVar2;
            if (z) {
                arrayList.add(next);
            }
            if (!it.hasNext()) {
                next = it.next();
                aoer aoerVar = (aoer) next;
                obj2 = (alqm) fdct.b(aoerVar.o());
                if (obj2 != null) {
                    eiju eijuVarB2 = aoerVar.f().b();
                    eijuVarB2.getClass();
                    ajtoVar.a = ekgbVar2;
                    ajtoVar.b = arrayList;
                    ajtoVar.c = it;
                    ajtoVar.d = next;
                    ajtoVar.e = obj2;
                    ajtoVar.h = 3;
                    objC = fdxs.c(eijuVarB2, ajtoVar);
                    it = it;
                    arrayList = arrayList;
                    ekgbVar2 = ekgbVar2;
                }
                boolean z2 = false;
                it = it;
                arrayList = arrayList;
                ekgbVar2 = ekgbVar2;
                if (z2) {
                }
                if (!it.hasNext()) {
                    return ekfv.a(arrayList);
                }
            }
        }
        ekgb ekgbVar3 = (ekgb) objC;
        eiju eijuVarB3 = this.e.b();
        eijuVarB3.getClass();
        ajtoVar.a = ekgbVar3;
        ajtoVar.h = 2;
        Object objC2 = fdxs.c(eijuVarB3, ajtoVar);
        if (objC2 != fcylVar) {
            ekgbVar = ekgbVar3;
            objC = objC2;
            ekgbVar.getClass();
            ArrayList arrayList22 = new ArrayList();
            ekgbVar2 = (ekgb) objC;
            it = ekgbVar.iterator();
            arrayList = arrayList22;
            if (!it.hasNext()) {
            }
        }
        return fcylVar;
    }
}
