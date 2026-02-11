package defpackage;

import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.MessageUsageStatisticsData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class aypm implements ayms {
    protected abstract Action a(MessageIdType messageIdType, MessageUsageStatisticsData messageUsageStatisticsData);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(MessageIdType messageIdType, MessageUsageStatisticsData messageUsageStatisticsData) {
        a(messageIdType, messageUsageStatisticsData).s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(MessageIdType messageIdType) {
        a(messageIdType, null).z();
    }
}
