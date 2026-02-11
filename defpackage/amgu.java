package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
final /* synthetic */ class amgu extends fdbo implements fdap {
    final /* synthetic */ amgw a;
    final /* synthetic */ MessageId b;
    final /* synthetic */ Optional c;
    final /* synthetic */ MessageIdType d;
    final /* synthetic */ int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amgu(amgw amgwVar, MessageId messageId, Optional optional, MessageIdType messageIdType, int i) {
        super(1, fdbp.class, "unstar", "unstarMessage$lambda$1$unstar(Lcom/google/android/apps/messaging/shared/api/messaging/message/OptimisticBugleMessageRepository;Lcom/google/android/apps/messaging/shared/api/messaging/MessageId;Ljava/util/Optional;Lcom/google/android/apps/messaging/shared/datamodel/data/datatypes/MessageIdType;Lcom/google/common/logging/bugle/BugleStar$StarAction$Source;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        this.a = amgwVar;
        this.b = messageId;
        this.c = optional;
        this.d = messageIdType;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return amgw.ag(this.a, this.b, this.c, this.d, this.e, (fcxy) obj);
    }
}
