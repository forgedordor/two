package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bqup implements Supplier {
    final /* synthetic */ MessagesTable.BindData a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqup(MessagesTable.BindData bindData) {
        this.a = bindData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        MessagesTable.BindData bindData = this.a;
        baro baroVar = bindData.ap;
        if (baroVar == null || baroVar.equals(baro.a)) {
            return null;
        }
        return baro.d(bindData.ap);
    }
}
