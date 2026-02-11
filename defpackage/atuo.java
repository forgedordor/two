package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atuo {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/chatapi/groups/icon/RcsGroupIconUpdater");
    public final fcsu a;
    public final fcsu b;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atuo(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcyhVar.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar3;
        this.d = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v16, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e6, code lost:
    
        if (defpackage.fdin.a(r13, r6, r0) == r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(atrj atrjVar, audr audrVar, fcxy fcxyVar) throws Throwable {
        atum atumVar;
        Uri uri;
        Object objA;
        if (fcxyVar instanceof atum) {
            atumVar = (atum) fcxyVar;
            int i = atumVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                atumVar.e = i - Integer.MIN_VALUE;
            } else {
                atumVar = new atum(this, fcxyVar);
            }
        }
        Object obj = atumVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = atumVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            uri = Uri.parse(audrVar.c);
            ConversationIdType conversationIdTypeF = atrjVar.f();
            uri.getClass();
            atumVar.a = atrjVar;
            atumVar.f = audrVar;
            atumVar.b = uri;
            atumVar.e = 1;
            objA = fdin.a(eicg.a(this.d), new atun(null, uri, conversationIdTypeF), atumVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        Object obj2 = atumVar.b;
        audrVar = atumVar.f;
        Object obj3 = atumVar.a;
        fctl.b(obj);
        uri = obj2;
        atrjVar = obj3;
        objA = obj;
        audr audrVar2 = audrVar;
        if (!((Boolean) objA).booleanValue()) {
            ekrw ekrwVarH = c.h();
            ekrwVarH.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.s, atrjVar.f());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/groups/icon/RcsGroupIconUpdater", "update", 49, "RcsGroupIconUpdater.kt")).q("No icon URL update applicable");
            return fctx.a;
        }
        ekrw ekrwVarH2 = c.h();
        ekrwVarH2.X(eksq.a, "BugleGroupManagement");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2;
        atrj atrjVar2 = atrjVar;
        ekrdVar2.X(cqnc.s, atrjVar2.f());
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/groups/icon/RcsGroupIconUpdater", "update", 55, "RcsGroupIconUpdater.kt")).q("Updated icon URL on conversation table");
        fcyh fcyhVarA = eicg.a(this.d);
        atul atulVar = new atul(null, this, atrjVar2, audrVar2, uri);
        atumVar.a = null;
        atumVar.f = null;
        atumVar.b = null;
        atumVar.e = 2;
    }
}
