package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anhq implements anhs {
    private final anhr a;
    private final anhx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anhq(anhr anhrVar, anhx anhxVar) {
        this.a = anhrVar;
        this.b = anhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final anhs d(anhj anhjVar) {
        if (anhjVar instanceof angl) {
            return this.a;
        }
        if (anhjVar instanceof angp) {
            return this.b;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anhs
    public final amwf a(MessageCoreData messageCoreData, anhj anhjVar, anhk anhkVar, boolean z) {
        anhkVar.getClass();
        return d(anhjVar).a(messageCoreData, anhjVar, anhkVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anhs
    public final ekgb b(anhj anhjVar, anhk anhkVar) {
        anhkVar.getClass();
        return d(anhjVar).b(anhjVar, anhkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anhs
    public final void c(MessageCoreData messageCoreData, anhn anhnVar, ajlh ajlhVar, MessageCoreData messageCoreData2, boolean z) {
        ajlhVar.getClass();
        d(anhnVar.b()).c(messageCoreData, anhnVar, ajlhVar, messageCoreData2, z);
    }
}
