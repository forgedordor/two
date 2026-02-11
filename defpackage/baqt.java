package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class baqt {
    private static final cqce a = cqce.g("BugleDataModel", "ConversationRecipientDatabaseOperations");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public baqt(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e A[Catch: all -> 0x00b7, TryCatch #0 {all -> 0x00b7, blocks: (B:3:0x0006, B:4:0x0022, B:6:0x0028, B:8:0x0030, B:11:0x003f, B:15:0x0052, B:17:0x0058, B:18:0x006e, B:12:0x0044, B:14:0x004e, B:19:0x0072, B:21:0x007c), top: B:31:0x0006 }] */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList a(ConversationIdType conversationIdType, boolean z) {
        String strV;
        eieu eieuVarK = eiiy.k("ConversationRecipientDatabaseOperationsImpl#getRecipientsForConversationLegacy");
        try {
            cqaz.h();
            List<ParticipantsTable.BindData> listK = ((bakt) this.e.b()).K(conversationIdType);
            ArrayList arrayList = new ArrayList(listK.size());
            for (ParticipantsTable.BindData bindData : listK) {
                if (z) {
                    int i = bbbd.a;
                    if (TextUtils.equals(bindData.V(), "ʼUNKNOWN_SENDER!ʼ")) {
                        strV = bindData.V();
                        if (TextUtils.isEmpty(strV)) {
                            strV = bindData.T();
                        }
                    } else {
                        strV = bindData.T();
                    }
                } else {
                    strV = bindData.V();
                    if (TextUtils.isEmpty(strV)) {
                    }
                }
                if (TextUtils.isEmpty(strV)) {
                    cqbd cqbdVarE = a.e();
                    cqbdVarE.I("Found participant with empty destination.");
                    cqbdVarE.f(bindData.R());
                    cqbdVarE.r();
                } else {
                    arrayList.add(strV);
                }
            }
            if (arrayList.size() < listK.size()) {
                ((ains) this.b.b()).c("Bugle.Datamodel.Operations.EmptyRecipient.Found");
                bxjb bxjbVar = (bxjb) this.c.b();
                ecem.b();
                List list = (List) bxjbVar.b(conversationIdType, listK.size(), arrayList.size()).orElse(arrayList);
                bxjbVar.c(listK, bxjbVar.a(list));
                arrayList = new ArrayList(list);
            }
            eieuVarK.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: bxjb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, java.util.List] */
    public final ekgb b(ConversationIdType conversationIdType) {
        ekgb ekgbVarN;
        eieu eieuVarK = eiiy.k("ConversationRecipientDatabaseOperationsImpl#getRecipientsForConversation");
        try {
            cqaz.h();
            List listK = ((bakt) this.e.b()).K(conversationIdType);
            int i = ekgb.d;
            ekfw ekfwVar = new ekfw();
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                alqm alqmVarQ = ((alrj) this.d.b()).q((ParticipantsTable.BindData) it.next());
                if (!dhim.d(alqmVarQ.n())) {
                    ekfwVar.h(alqmVarQ);
                }
            }
            if (((ekoe) ekfwVar.g()).c < listK.size()) {
                ((ains) this.b.b()).c("Bugle.Datamodel.Operations.EmptyRecipient.Found");
                ekfw ekfwVar2 = new ekfw();
                bxjb bxjbVar = (bxjb) this.c.b();
                ekgb ekgbVarG = ekfwVar.g();
                ecem.b();
                Optional optionalB = bxjbVar.b(conversationIdType, listK.size(), ((ekoe) ekgbVarG).c);
                if (optionalB.isPresent()) {
                    ekgbVarN = bxjbVar.a(optionalB.get());
                    bxjbVar.c(listK, ekgbVarN);
                } else {
                    ekgbVarN = ekgb.n(ekgbVarG);
                }
                ekfwVar2.j(ekgbVarN);
                ekfwVar = ekfwVar2;
            }
            ekgb ekgbVarG2 = ekfwVar.g();
            eieuVarK.close();
            return ekgbVarG2;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
