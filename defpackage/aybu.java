package defpackage;

import android.os.Parcel;
import com.google.android.apps.messaging.shared.datamodel.action.ReceiveP2pSuggestionsAction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aybu implements ayms {
    public final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aybu(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Landroid/os/Parcel;)Lcom/google/android/apps/messaging/shared/datamodel/action/common/Action; */
    @Override // defpackage.ayms
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ReceiveP2pSuggestionsAction c(Parcel parcel) {
        ayca aycaVar = (ayca) this.a.b();
        aycaVar.getClass();
        parcel.getClass();
        return new ReceiveP2pSuggestionsAction(aycaVar, parcel);
    }
}
