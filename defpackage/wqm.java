package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.conversation.draft.EditingData;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wqm implements wqf, aalp {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser");
    public final ConversationId b;
    public final fdpl c;
    public final ajln d;
    public final wsb e;
    public final wsf f;
    public final wre g;
    private final fdjx h;
    private final wms i;
    private final vts j;
    private final fctc k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wqm(fdjx fdjxVar, ConversationId conversationId, fdpl fdplVar, ajln ajlnVar, wms wmsVar, wsb wsbVar, wsf wsfVar, wre wreVar, vts vtsVar, final fcsu fcsuVar) {
        fdjxVar.getClass();
        conversationId.getClass();
        fdplVar.getClass();
        ajlnVar.getClass();
        wsfVar.getClass();
        wreVar.getClass();
        this.h = fdjxVar;
        this.b = conversationId;
        this.c = fdplVar;
        this.d = ajlnVar;
        this.i = wmsVar;
        this.e = wsbVar;
        this.f = wsfVar;
        this.g = wreVar;
        this.j = vtsVar;
        this.k = fctd.a(new fdae() { // from class: wqg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return (Set) fcsuVar.b();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Set c() {
        return (Set) this.k.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wqf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        wqi wqiVar;
        if (fcxyVar instanceof wqi) {
            wqiVar = (wqi) fcxyVar;
            int i = wqiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wqiVar.c = i - Integer.MIN_VALUE;
            } else {
                wqiVar = new wqi(this, fcxyVar);
            }
        }
        Object obj = wqiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wqiVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ConversationId conversationId = this.b;
            ekrz ekrzVar2 = cqnc.t;
            ekrdVar.X(ekrzVar2, conversationId);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser", "clearForSending", 66, "DraftCloser.kt")).t("Draftcloser.clearForSending clearing draft with listeners %s", c());
            Iterator it = c().iterator();
            while (it.hasNext()) {
                ((wqe) it.next()).a();
            }
            ekrw ekrwVarE = ekrgVar.e();
            ekrwVarE.X(ekrzVar, "BugleComposeRow2");
            ekrd ekrdVar2 = (ekrd) ekrwVarE;
            ekrdVar2.X(ekrzVar2, conversationId);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser", "clearForSending", 76, "DraftCloser.kt")).q("Draftcloser.clearForSending updating mutableDraftState");
            this.g.c(new fdap() { // from class: wqh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    ((vvw) obj2).getClass();
                    return new vvw((String) null, (List) null, (String) null, false, (MessageId) null, (EditingData) null, (Instant) null, false, 6, false, 1791);
                }
            });
            this.j.b();
            wsb wsbVar = this.e;
            wqiVar.c = 1;
            if (wsbVar.c(wqiVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        auvw.k(this.h, null, null, new wqj(this, null), 3);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0111, code lost:
    
        if (defpackage.fdxs.c(r13, r0) == r1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015b, code lost:
    
        if (defpackage.fdxs.c(r13, r0) != r1) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(vvw vvwVar, fcxy fcxyVar) throws Throwable {
        wql wqlVar;
        String str;
        String str2;
        Object next;
        wno wnoVar;
        String str3;
        if (fcxyVar instanceof wql) {
            wqlVar = (wql) fcxyVar;
            int i = wqlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wqlVar.c = i - Integer.MIN_VALUE;
            } else {
                wqlVar = new wql(this, fcxyVar);
            }
        }
        Object obj = wqlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wqlVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            String str4 = vvwVar.a;
            str = (str4 == null || str4.length() <= 0) ? null : str4;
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
                wms wmsVar = this.i;
                wmv wmvVarA = wmu.a();
                wqlVar.d = str;
                wqlVar.e = str2;
                wqlVar.c = 1;
                Object objA = wmsVar.a(vvrVar2, wmvVarA, null, wqlVar);
                if (objA != fcylVar) {
                    String str5 = str2;
                    obj = objA;
                    str3 = str5;
                }
                return fcylVar;
            }
            wnoVar = null;
            if (str != null && str2 == null && wnoVar == null) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ekrd ekrdVar = (ekrd) ekrwVarE;
                ConversationId conversationId = this.b;
                ekrdVar.X(cqnc.t, conversationId);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser", "updateDraftSnippet", 151, "DraftCloser.kt")).q("Clearing draft snippet");
                eiju eijuVarE = this.d.e(conversationId);
                eijuVarE.getClass();
                wqlVar.d = null;
                wqlVar.e = null;
                wqlVar.c = 3;
            } else {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleComposeRow2");
                ekrd ekrdVar2 = (ekrd) ekrwVarE2;
                ConversationId conversationId2 = this.b;
                ekrdVar2.X(cqnc.t, conversationId2);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser", "updateDraftSnippet", 138, "DraftCloser.kt")).I("Setting draft snippet %s, %s, %s", str == null ? cqcy.b(str) : null, str2 == null ? cqcy.b(str2) : null, wnoVar);
                eiju eijuVarY = this.d.y(conversationId2, str, str2, wnoVar == null ? wnoVar.a : null);
                wqlVar.d = null;
                wqlVar.e = null;
                wqlVar.c = 2;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            str3 = wqlVar.e;
            str = wqlVar.d;
            fctl.b(obj);
        }
        wno wnoVar2 = (wno) obj;
        str2 = str3;
        wnoVar = wnoVar2;
        if (str != null) {
        }
        ekrw ekrwVarE22 = a.e();
        ekrwVarE22.X(eksq.a, "BugleComposeRow2");
        ekrd ekrdVar22 = (ekrd) ekrwVarE22;
        ConversationId conversationId22 = this.b;
        ekrdVar22.X(cqnc.t, conversationId22);
        ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser", "updateDraftSnippet", 138, "DraftCloser.kt")).I("Setting draft snippet %s, %s, %s", str == null ? cqcy.b(str) : null, str2 == null ? cqcy.b(str2) : null, wnoVar);
        eiju eijuVarY2 = this.d.y(conversationId22, str, str2, wnoVar == null ? wnoVar.a : null);
        wqlVar.d = null;
        wqlVar.e = null;
        wqlVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aalp, java.lang.AutoCloseable
    public final void close() {
        auvw.k(this.h, null, null, new wqk(this, null), 3);
    }
}
