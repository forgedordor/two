package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cspm {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cspm(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cspl a(MessageCoreData messageCoreData) {
        MessagesTable.BindData bindDataJ = messageCoreData.J();
        bindDataJ.getClass();
        return b(bindDataJ);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cspl b(MessagesTable.BindData bindData) {
        if (bindData.E().c()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (bindData.D().b()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return ((cspn) this.a.b()).a(bindData);
    }
}
