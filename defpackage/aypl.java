package defpackage;

import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class aypl implements ayms {
    public abstract Action a(MessageIdType messageIdType);

    public abstract Action b(MessageIdType messageIdType, boolean z);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(MessageIdType messageIdType) {
        a(messageIdType).s();
    }
}
