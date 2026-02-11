package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afpm implements afpi {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/multishare/editmessage/bottomcontent/composerow/draft/DraftPersistenceImpl");
    public final dlwc b;
    private final fcyh c;
    private final ajln d;
    private final wms e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afpm(fcyh fcyhVar, ajln ajlnVar, wms wmsVar, dlwc dlwcVar) {
        fcyhVar.getClass();
        ajlnVar.getClass();
        this.c = fcyhVar;
        this.d = ajlnVar;
        this.e = wmsVar;
        this.b = dlwcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afpi
    public final Object a(vvw vvwVar, ConversationId conversationId, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.c), new afpj(null, conversationId, vvwVar, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0116, code lost:
    
        if (defpackage.fdxs.c(r13, r0) == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0160, code lost:
    
        if (defpackage.fdxs.c(r13, r0) != r1) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(vvw vvwVar, ConversationId conversationId, fcxy fcxyVar) throws Throwable {
        afpl afplVar;
        String str;
        String str2;
        Object next;
        wno wnoVar;
        String str3;
        ConversationId conversationId2;
        String str4;
        if (fcxyVar instanceof afpl) {
            afplVar = (afpl) fcxyVar;
            int i = afplVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                afplVar.d = i - Integer.MIN_VALUE;
            } else {
                afplVar = new afpl(this, fcxyVar);
            }
        }
        Object obj = afplVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = afplVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            str = vvwVar.a;
            if (str == null || str.length() <= 0) {
                str = null;
            }
            str2 = vvwVar.c;
            if (str2 == null || str2.length() <= 0) {
                str2 = null;
            }
            List<vvs> list = vvwVar.b;
            ArrayList arrayList = new ArrayList();
            for (vvs vvsVar : list) {
                vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
                if (vvrVar != null) {
                    arrayList.add(vvrVar);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                dltd dltdVar = ((vvr) next).a;
                if (!(dltdVar instanceof dlto)) {
                    if (dltdVar instanceof dohs) {
                        break;
                    }
                } else {
                    if (le.p(((dlto) dltdVar).a.a())) {
                        break;
                    }
                }
            }
            vvr vvrVar2 = (vvr) next;
            if (vvrVar2 != null) {
                wms wmsVar = this.e;
                wmv wmvVarA = wmu.a();
                afplVar.a = conversationId;
                afplVar.e = str;
                afplVar.f = str2;
                afplVar.d = 1;
                Object objA = wmsVar.a(vvrVar2, wmvVarA, null, afplVar);
                if (objA != fcylVar) {
                    String str5 = str;
                    obj = objA;
                    str3 = str2;
                    conversationId2 = conversationId;
                    str4 = str5;
                }
                return fcylVar;
            }
            wnoVar = null;
            if (str != null && str2 == null && wnoVar == null) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleMultiShare");
                ekrd ekrdVar = (ekrd) ekrwVarE;
                ekrdVar.X(cqnc.t, conversationId);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/multishare/editmessage/bottomcontent/composerow/draft/DraftPersistenceImpl", "updateDraftSnippet", 104, "DraftPersistenceImpl.kt")).q("Clearing draft snippet");
                eiju eijuVarE = this.d.e(conversationId);
                eijuVarE.getClass();
                afplVar.a = null;
                afplVar.e = null;
                afplVar.f = null;
                afplVar.d = 3;
            } else {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleMultiShare");
                ekrd ekrdVar2 = (ekrd) ekrwVarE2;
                ekrdVar2.X(cqnc.t, conversationId);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/multishare/editmessage/bottomcontent/composerow/draft/DraftPersistenceImpl", "updateDraftSnippet", 91, "DraftPersistenceImpl.kt")).I("Setting draft snippet %s, %s, %s", str == null ? cqcy.b(str) : null, str2 == null ? cqcy.b(str2) : null, wnoVar);
                eiju eijuVarY = this.d.y(conversationId, str, str2, wnoVar == null ? wnoVar.a : null);
                afplVar.a = null;
                afplVar.e = null;
                afplVar.f = null;
                afplVar.d = 2;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            str3 = afplVar.f;
            str4 = afplVar.e;
            Object obj2 = afplVar.a;
            fctl.b(obj);
            conversationId2 = obj2;
        }
        ConversationId conversationId3 = conversationId2;
        str2 = str3;
        wnoVar = (wno) obj;
        str = str4;
        conversationId = conversationId3;
        if (str != null) {
        }
        ekrw ekrwVarE22 = a.e();
        ekrwVarE22.X(eksq.a, "BugleMultiShare");
        ekrd ekrdVar22 = (ekrd) ekrwVarE22;
        ekrdVar22.X(cqnc.t, conversationId);
        ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/multishare/editmessage/bottomcontent/composerow/draft/DraftPersistenceImpl", "updateDraftSnippet", 91, "DraftPersistenceImpl.kt")).I("Setting draft snippet %s, %s, %s", str == null ? cqcy.b(str) : null, str2 == null ? cqcy.b(str2) : null, wnoVar);
        eiju eijuVarY2 = this.d.y(conversationId, str, str2, wnoVar == null ? wnoVar.a : null);
        afplVar.a = null;
        afplVar.e = null;
        afplVar.f = null;
        afplVar.d = 2;
    }
}
