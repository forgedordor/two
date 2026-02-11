package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akdo {
    public static final akdo a = new akdo();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private akdo() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        if (r8 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008c -> B:24:0x008d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Conversation conversation, fcxy fcxyVar) throws Throwable {
        akdn akdnVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof akdn) {
            akdnVar = (akdn) fcxyVar;
            int i = akdnVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                akdnVar.f = i - Integer.MIN_VALUE;
            } else {
                akdnVar = new akdn(this, fcxyVar);
            }
        }
        Object objC = akdnVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = akdnVar.f;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((DefaultConversation) conversation).d.b();
            eijuVarB.getClass();
            akdnVar.f = 1;
            objC = fdxs.c(eijuVarB, akdnVar);
        } else if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r7 = akdnVar.c;
            ?? r2 = akdnVar.b;
            ?? r5 = akdnVar.a;
            fctl.b(objC);
            Iterator it2 = r2;
            ArrayList arrayList2 = r7;
            arrayList2.add((anyy) objC);
            arrayList = r5;
            it = it2;
            if (it.hasNext()) {
                eiju eijuVarB2 = ((ResolvedRecipient) it.next()).E(2).b();
                eijuVarB2.getClass();
                akdnVar.a = arrayList;
                akdnVar.b = it;
                akdnVar.c = arrayList;
                akdnVar.f = 2;
                objC = fdxs.c(eijuVarB2, akdnVar);
                if (objC != fcylVar) {
                    r5 = arrayList;
                    it2 = it;
                    arrayList2 = arrayList;
                    arrayList2.add((anyy) objC);
                    arrayList = r5;
                    it = it2;
                    if (it.hasNext()) {
                        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                            Iterator it3 = arrayList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                if (!((anyy) it3.next()).b()) {
                                    z = false;
                                    break;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                }
                return fcylVar;
            }
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList3 = new ArrayList(fcva.p(iterable, 10));
        it = iterable.iterator();
        arrayList = arrayList3;
        if (it.hasNext()) {
        }
    }
}
