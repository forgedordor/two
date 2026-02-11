package defpackage;

import com.google.android.rcs.client.messaging.MessagingOperationResult;
import com.google.android.rcs.client.messaging.MessagingResult;
import com.google.android.rcs.client.messaging.SendMessageRequest;
import com.google.android.rcs.client.messaging.data.ChatMessage;
import com.google.android.rcs.client.messaging.data.Conversation;
import com.google.android.rcs.client.messaging.data.Message;
import com.google.android.rcs.client.messaging.data.MessageClass;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfts extends eyix {
    private final eyir b;
    private final eyir c;
    private final eyir d;
    private final eyir e;
    private final eyir f;
    private final eyir g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfts(eyik eyikVar, eyik eyikVar2, eyir eyirVar, eyir eyirVar2, eyir eyirVar3, eyir eyirVar4, eyir eyirVar5, eyir eyirVar6) {
        super(eyikVar2, new eyji(dfts.class), eyikVar);
        this.b = eyje.c(eyirVar);
        this.c = eyje.c(eyirVar2);
        this.d = eyje.c(eyirVar3);
        this.e = eyje.c(eyirVar4);
        this.f = eyje.c(eyirVar5);
        this.g = eyje.c(eyirVar6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v32, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dd  */
    @Override // defpackage.eyix
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ ListenableFuture b(Object obj) {
        Optional optionalOfNullable;
        dgzu dgzuVarA;
        boolean z;
        dgyx dgyxVarA;
        List list = (List) obj;
        SendMessageRequest sendMessageRequest = (SendMessageRequest) list.get(0);
        dfuv dfuvVar = (dfuv) list.get(1);
        dfwc dfwcVar = (dfwc) list.get(2);
        dgwa dgwaVar = (dgwa) list.get(3);
        dfrr dfrrVar = (dfrr) list.get(4);
        dfny dfnyVar = dftq.a;
        Message messageC = sendMessageRequest.c();
        Conversation conversationB = sendMessageRequest.b();
        if (conversationB.c() != 1) {
            optionalOfNullable = Optional.empty();
        } else {
            String strC = dfwc.c(conversationB);
            synchronized (dfwcVar.b) {
                dfwa dfwaVar = dfwcVar.c;
                dgzn dgznVar = (dgzn) dfwaVar.get(strC);
                if (dgznVar == null) {
                    dgznVar = (dgzn) dfwaVar.get("standfw_" + strC);
                }
                optionalOfNullable = Optional.ofNullable(dgznVar);
            }
        }
        String strH = messageC.h();
        if (!optionalOfNullable.isPresent() || !((dgzn) optionalOfNullable.get()).bg()) {
            if (MessageClass.f(sendMessageRequest.d())) {
                dhja.d(dftq.c, "Sending message [%s] in pager mode", strH);
                if (((Boolean) dftq.b.a()).booleanValue()) {
                    dgzuVarA = dftq.a(dgwaVar);
                } else {
                    dgzuVarA = (dgzu) dgwaVar.a(dgzu.class);
                    dgzuVarA.getClass();
                }
                return new dftp(dgzuVarA, conversationB, messageC, dfuvVar.a(sendMessageRequest.b(), sendMessageRequest.c(), sendMessageRequest.d())).d();
            }
            effe effeVarD = MessagingResult.d();
            effeVarD.c(16);
            effeVarD.b(6);
            MessagingResult messagingResultE = effeVarD.e();
            effc effcVarE = MessagingOperationResult.e();
            effcVarE.e(messagingResultE);
            effcVarE.d(messageC.h());
            effcVarE.b(conversationB);
            return eork.i(effcVarE.a());
        }
        dgzn dgznVar2 = (dgzn) optionalOfNullable.get();
        dhja.d(dftq.c, "Sending message [%s] in existing session [%s]", strH, conversationB);
        dfto dftoVarA = dfrrVar.a(sendMessageRequest.b(), sendMessageRequest.c(), sendMessageRequest.d(), dgznVar2);
        if (((Boolean) dftq.a.a()).booleanValue()) {
            Conversation conversationB2 = sendMessageRequest.b();
            MessageClass messageClassD = sendMessageRequest.d();
            z = (conversationB2.c() != 2 && messageClassD.b().equals(efjy.CONTROL) && messageClassD.a().equals(efjx.LOW)) ? false : true;
        }
        if (!dfpc.n()) {
            if (z) {
                dgyxVarA = dfuvVar.a(sendMessageRequest.b(), sendMessageRequest.c(), sendMessageRequest.d());
            }
            return dftoVarA.d(dgyxVarA);
        }
        if (z) {
            return dftoVarA.q(dfuvVar.c(sendMessageRequest.b(), sendMessageRequest.c(), Optional.of(sendMessageRequest.d())));
        }
        Message messageC2 = sendMessageRequest.c();
        ejwl.b(messageC2.b().size() == 1, "Message should have a single content");
        ejwl.b(((Message.MessageContent) messageC2.b().get(0)).a().equals(efju.CHAT), "Type should be CHAT");
        ChatMessage chatMessageB = ((Message.MessageContent) messageC2.b().get(0)).b();
        String string = chatMessageB.a().toString();
        dgyx dgyxVar = new dgyx(dgyw.a(string));
        dgyxVar.b = "sip:anonymous@anonymous.invalid";
        dgyxVar.c = "sip:anonymous@anonymous.invalid";
        dgyxVar.j = dfuvVar.h.f().toEpochMilli();
        dgyxVar.f(string, new ebcj(chatMessageB.b(), chatMessageB.b().d()));
        dgyxVar.r = false;
        dgyxVarA = dgyxVar;
        return dftoVarA.d(dgyxVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyix
    protected final ListenableFuture c() {
        eyir eyirVar = this.g;
        eyir eyirVar2 = this.f;
        eyir eyirVar3 = this.e;
        eyir eyirVar4 = this.d;
        return eork.f(this.b.d(), this.c.d(), eyirVar4.d(), eyirVar3.d(), eyirVar2.d(), eyirVar.d());
    }
}
