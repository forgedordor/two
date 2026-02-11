package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wro implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ wrt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wro(fdci fdciVar, wrt wrtVar) {
        this.a = fdciVar;
        this.b = wrtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if (r2.d(r18, r3) == r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r2.c(r3) == r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0156, code lost:
    
        if (r2 == r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0158, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0159, code lost:
    
        r1 = r18;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(vvw vvwVar, fcxy fcxyVar) throws Throwable {
        wrn wrnVar;
        Object objD;
        vvw vvwVar2;
        if (fcxyVar instanceof wrn) {
            wrnVar = (wrn) fcxyVar;
            int i = wrnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wrnVar.c = i - Integer.MIN_VALUE;
            } else {
                wrnVar = new wrn(this, fcxyVar);
            }
        }
        Object obj = wrnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wrnVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            vvw vvwVar3 = (vvw) this.a.a;
            if (vvwVar3 != null) {
                wrt wrtVar = this.b;
                final wsa wsaVar = new wsa(vvwVar, vvwVar3);
                wrnVar.d = vvwVar;
                wrnVar.c = 3;
                ekrg ekrgVar = wrt.a;
                ekrw ekrwVarG = ekrgVar.g();
                ekrz ekrzVar = eksq.a;
                ekrwVarG.X(ekrzVar, "BugleComposeRow2");
                ekrd ekrdVar = (ekrd) ekrwVarG;
                ekrz ekrzVar2 = cqnc.t;
                ConversationId conversationId = wrtVar.b;
                ekrdVar.X(ekrzVar2, conversationId);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/ConversationDraftPersistence", "saveDiff", 142, "ConversationDraftPersistence.kt")).t("Persistence saving draft diff %s", wsaVar);
                vvw vvwVar4 = wsaVar.a;
                vvw vvwVar5 = wsaVar.b;
                if (fdbq.f(vvwVar4, vvwVar5)) {
                    objD = fctx.a;
                } else if (!vvwVar4.a()) {
                    objD = wrtVar.c(wrnVar);
                    if (objD != fcylVar) {
                        objD = fctx.a;
                    }
                } else if (vvwVar5.a()) {
                    Set set = wrtVar.e;
                    final ArrayList arrayList = new ArrayList();
                    for (Object obj2 : set) {
                        ekrg ekrgVar2 = ekrgVar;
                        if (((wsl) obj2).e(wsaVar)) {
                            arrayList.add(obj2);
                        }
                        ekrgVar = ekrgVar2;
                    }
                    ekrg ekrgVar3 = ekrgVar;
                    if (arrayList.isEmpty()) {
                        ekrw ekrwVarE = ekrgVar3.e();
                        ekrwVarE.X(ekrzVar, "BugleComposeRow2");
                        ekrd ekrdVar2 = (ekrd) ekrwVarE;
                        ekrdVar2.X(ekrzVar2, conversationId);
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/ConversationDraftPersistence", "saveDiff", 155, "ConversationDraftPersistence.kt")).q("Skipping draft diff persistence. No projections to update.");
                        objD = fctx.a;
                    } else {
                        ekrw ekrwVarF = ekrgVar3.f();
                        ekrwVarF.X(ekrzVar, "BugleComposeRow2");
                        ekrd ekrdVar3 = (ekrd) ekrwVarF;
                        ekrdVar3.X(ekrzVar2, conversationId);
                        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/ConversationDraftPersistence", "saveDiff", 161, "ConversationDraftPersistence.kt")).t("Draft projections to update %s", arrayList);
                        Object objA = fdin.a(eicg.a(wrtVar.c), new wrr(null, wrtVar, new fdap() { // from class: wrg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                bpcv bpcvVar = (bpcv) obj3;
                                bpcvVar.getClass();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((wsl) it.next()).d(bpcvVar, wsaVar.a);
                                }
                                return fctx.a;
                            }
                        }, new fdap() { // from class: wrh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                bpbl bpblVar = (bpbl) obj3;
                                bpblVar.getClass();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((wsl) it.next()).c(bpblVar, wsaVar.a);
                                }
                                return fctx.a;
                            }
                        }), wrnVar);
                        if (objA != fcylVar) {
                            objA = fctx.a;
                        }
                        objD = objA;
                        if (objD != fcylVar) {
                            objD = fctx.a;
                        }
                    }
                } else {
                    objD = wrtVar.d(vvwVar4, wrnVar);
                    if (objD != fcylVar) {
                        objD = fctx.a;
                    }
                }
            } else if (vvwVar.a()) {
                wrt wrtVar2 = this.b;
                wrnVar.d = vvwVar;
                wrnVar.c = 1;
            } else {
                wrt wrtVar3 = this.b;
                wrnVar.d = vvwVar;
                wrnVar.c = 2;
            }
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vvwVar2 = wrnVar.d;
            fctl.b(obj);
        }
        this.a.a = vvwVar2;
        return fctx.a;
    }
}
