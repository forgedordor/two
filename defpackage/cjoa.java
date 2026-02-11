package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.DefaultRecipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjoa extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cjob c;
    final /* synthetic */ ConversationIdType d;
    final /* synthetic */ Recipient e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjoa(cjob cjobVar, ConversationIdType conversationIdType, Recipient recipient, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cjobVar;
        this.d = conversationIdType;
        this.e = recipient;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjoa) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ab, code lost:
    
        if (r10 == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f4  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            cjob cjobVar = this.c;
            bakt baktVar = (bakt) cjobVar.b.b();
            ConversationIdType conversationIdType = this.d;
            bojh bojhVarR = baktVar.r(conversationIdType);
            if (bojhVarR == null) {
                ekrw ekrwVarJ = cjob.a.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/rcs/participant/ConversationDraftingUpdater$updateLatchIfXmsMessageInRcsConversation$1", "invokeSuspend", 124, "ConversationDraftingUpdater.kt")).t("Could not get conversation data for conversationId: %s", conversationIdType.a());
                return fctx.a;
            }
            Recipient recipient = this.e;
            this.a = bojhVarR;
            this.b = 1;
            obj = cjobVar.e(bojhVarR, recipient, this);
            obj2 = bojhVarR;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            Object obj4 = this.a;
            fctl.b(obj);
            obj2 = obj4;
        } else {
            if (i != 2) {
                fctl.b(obj);
                if (((Boolean) obj).booleanValue()) {
                    ekrw ekrwVarH = cjob.a.h();
                    ekrwVarH.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/rcs/participant/ConversationDraftingUpdater$updateLatchIfXmsMessageInRcsConversation$1", "invokeSuspend", 144, "ConversationDraftingUpdater.kt")).t("Latch enabled due to receiving an xMS message in a RCS conversation for conversationId %s", this.d.a());
                } else {
                    ekrw ekrwVarH2 = cjob.a.h();
                    ekrwVarH2.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/rcs/participant/ConversationDraftingUpdater$updateLatchIfXmsMessageInRcsConversation$1", "invokeSuspend", 151, "ConversationDraftingUpdater.kt")).t("Latching attempt due to receiving an xMS message in a RCS conversation failed for conversationId %s", this.d.a());
                }
                return fctx.a;
            }
            Object obj5 = this.a;
            fctl.b(obj);
            obj3 = obj5;
            if (!((Boolean) obj).booleanValue()) {
                final cjob cjobVar2 = this.c;
                final ConversationIdType conversationIdType2 = this.d;
                Optional optionalE = ((DefaultRecipient) this.e).c.e();
                final fdap fdapVar = new fdap() { // from class: cjns
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj6) {
                        aubq aubqVar = (aubq) obj6;
                        aubqVar.getClass();
                        ConversationIdType conversationIdType3 = conversationIdType2;
                        cjob cjobVar3 = cjobVar2;
                        auvw.m(cjobVar3.h, null, new cjnz(conversationIdType3, cjobVar3, aubqVar, null), 3);
                        return fctx.a;
                    }
                };
                optionalE.ifPresent(new Consumer() { // from class: cjnt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj6) {
                        fdapVar.invoke(obj6);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return fctx.a;
            }
            eiju eijuVarA = ((cteb) this.c.c.b()).a(((bojh) obj3).C(), eljx.XMS_IN_RCS_CONVO);
            eijuVarA.getClass();
            this.a = null;
            this.b = 3;
            obj = fdxs.c(eijuVarA, this);
        }
        if (((Boolean) obj).booleanValue()) {
            eiju eijuVarT = this.e.t();
            eijuVarT.getClass();
            this.a = obj2;
            this.b = 2;
            obj = fdxs.c(eijuVarT, this);
            obj3 = obj2;
            if (obj != fcylVar) {
                if (!((Boolean) obj).booleanValue()) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cjoa(this.c, this.d, this.e, fcxyVar);
    }
}
