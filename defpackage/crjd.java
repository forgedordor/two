package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crjd {
    public final crks a;
    private final fcyh b;
    private final fcyh c;
    private final cogw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crjd(fcyh fcyhVar, fcyh fcyhVar2, crks crksVar, cogw cogwVar) {
        fcyhVar.getClass();
        fcyhVar2.getClass();
        cogwVar.getClass();
        this.b = fcyhVar;
        this.c = fcyhVar2;
        this.a = crksVar;
        this.d = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b5, code lost:
    
        if (defpackage.fdin.a(r10, r0, r6) == r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, ezan ezanVar, ezaj ezajVar, fcxy fcxyVar) throws Throwable {
        crjc crjcVar;
        ConversationIdType conversationIdType2;
        ezan ezanVar2;
        if (fcxyVar instanceof crjc) {
            crjcVar = (crjc) fcxyVar;
            int i = crjcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crjcVar.c = i - Integer.MIN_VALUE;
            } else {
                crjcVar = new crjc(this, fcxyVar);
            }
        }
        crjc crjcVar2 = crjcVar;
        Object obj = crjcVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crjcVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            brmz brmzVarC = crjq.c(conversationIdType, ezanVar, ezajVar);
            fcyh fcyhVarA = eicg.a(this.c);
            crja crjaVar = new crja(null, brmzVarC);
            crjcVar2.d = conversationIdType;
            crjcVar2.e = ezanVar;
            crjcVar2.c = 1;
            Object objA = fdin.a(fcyhVarA, crjaVar, crjcVar2);
            if (objA != fcylVar) {
                conversationIdType2 = conversationIdType;
                ezanVar2 = ezanVar;
                obj = objA;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            int i3 = ekgb.d;
            ekgb ekgbVar = ekoe.a;
            ekgbVar.getClass();
            return ekgbVar;
        }
        ezan ezanVar3 = crjcVar2.e;
        ConversationIdType conversationIdType3 = crjcVar2.d;
        fctl.b(obj);
        ezanVar2 = ezanVar3;
        conversationIdType2 = conversationIdType3;
        ekgb ekgbVar2 = (ekgb) obj;
        ekgbVar2.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(ekgbVar2, 10));
        Iterator<E> it = ekgbVar2.iterator();
        while (it.hasNext()) {
            arrayList.add(bbez.a((brlo) it.next()));
        }
        ekgb ekgbVarA = ekfv.a(arrayList);
        ekgb ekgbVarA2 = crhk.a(ekgbVarA, this.d);
        if (ekgbVarA.isEmpty() || ekgbVarA2.isEmpty()) {
            return ekgbVarA;
        }
        fcyh fcyhVarA2 = eicg.a(this.b);
        crjb crjbVar = new crjb(null, ekgbVarA, this, ezanVar2, conversationIdType2);
        crjcVar2.d = null;
        crjcVar2.e = null;
        crjcVar2.c = 2;
    }
}
