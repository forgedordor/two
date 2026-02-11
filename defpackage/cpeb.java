package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes8.dex */
public abstract class cpeb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cpeb d(ConversationIdType conversationIdType, final cnqj cnqjVar) {
        return new cpdx(conversationIdType, new eygg() { // from class: cpea
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eygg
            public final Object b() {
                return cnqjVar;
            }
        });
    }

    public abstract ConversationIdType a();

    public abstract eygg b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cnqj c() {
        return (cnqj) b().b();
    }
}
