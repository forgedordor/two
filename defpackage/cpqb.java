package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpqb {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final dqsn d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpqb(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, dqsn dqsnVar) {
        this.e = fcsuVar;
        this.a = fcsuVar2;
        this.f = fcsuVar3;
        this.b = fcsuVar4;
        this.c = fcsuVar5;
        this.d = dqsnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParticipantsTable.BindData a() {
        return ((bbca) this.e.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cppb b(bojh bojhVar, ParticipantsTable.BindData bindData, ekgp ekgpVar, final ConversationIdType conversationIdType) {
        bojh bojhVar2;
        ekgb ekgbVar;
        ekgp ekgpVar2;
        cplp cplpVar = new cplp();
        cplpVar.a(0L);
        if (bojhVar == null) {
            throw new NullPointerException("Null conversation");
        }
        cplpVar.a = bojhVar;
        ekgb ekgbVarN = ekgb.n(((bakt) this.a.b()).K(conversationIdType));
        if (ekgbVarN == null) {
            throw new NullPointerException("Null participantsList");
        }
        cplpVar.b = ekgbVarN;
        cplpVar.c = bindData;
        fcsu fcsuVar = this.f;
        List listM = ((baxe) fcsuVar.b()).M(conversationIdType, 1);
        cplpVar.d = listM.size() > 0 ? (MessageCoreData) listM.get(0) : null;
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("hasUnreadIncomingMessagesForConversation");
        brdrVarD.h(new Function() { // from class: cpqa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                brec brecVar = (brec) obj;
                brecVar.m(conversationIdType);
                brecVar.A(false);
                brecVar.aj(100, 117);
                brecVar.O(false);
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        cplpVar.e = brdrVarD.b().U();
        cplpVar.h = (byte) (cplpVar.h | 1);
        cplpVar.a(((baxe) fcsuVar.b()).e(conversationIdType));
        if (ekgpVar == null) {
            if (cpyl.a()) {
                fcsu fcsuVar2 = this.b;
                ekgpVar = ((Optional) fcsuVar2.b()).isPresent() ? ekgp.j(((cpme) this.c.b()).b((Map) ((Optional) fcsuVar2.b()).get(), conversationIdType.toString())) : ekoj.a;
            }
        }
        if (ekgpVar == null) {
            throw new NullPointerException("Null additionalFields");
        }
        cplpVar.g = ekgpVar;
        if (cplpVar.h == 3 && (bojhVar2 = cplpVar.a) != null && (ekgbVar = cplpVar.b) != null && (ekgpVar2 = cplpVar.g) != null) {
            return new cplq(bojhVar2, ekgbVar, cplpVar.c, cplpVar.d, cplpVar.e, cplpVar.f, ekgpVar2);
        }
        StringBuilder sb = new StringBuilder();
        if (cplpVar.a == null) {
            sb.append(" conversation");
        }
        if (cplpVar.b == null) {
            sb.append(" participantsList");
        }
        if ((cplpVar.h & 1) == 0) {
            sb.append(" hasUnreadMessages");
        }
        if ((cplpVar.h & 2) == 0) {
            sb.append(" latestIncomingReadMessageTimestampMs");
        }
        if (cplpVar.g == null) {
            sb.append(" additionalFields");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional c(final ConversationIdType conversationIdType) {
        bojh bojhVarR = ((bakt) this.a.b()).r(conversationIdType);
        final ejvr ejvrVarA = eiid.a(new ejvr() { // from class: cppy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                cpqb cpqbVar = this.a;
                return cpqbVar.b((bojh) obj, cpqbVar.a(), null, conversationIdType);
            }
        });
        return Optional.ofNullable(bojhVarR).map(new Function() { // from class: cppz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (cppb) ejvrVarA.apply((bojh) obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }
}
