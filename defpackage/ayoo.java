package defpackage;

import android.os.Parcel;
import com.google.android.apps.messaging.shared.datamodel.action.execution.DeferBackgroundWorkAction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayoo implements ayms {
    public final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayoo(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Landroid/os/Parcel;)Lcom/google/android/apps/messaging/shared/datamodel/action/common/Action; */
    @Override // defpackage.ayms
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final DeferBackgroundWorkAction c(Parcel parcel) {
        ayoe ayoeVar = (ayoe) this.a.b();
        ayoeVar.getClass();
        parcel.getClass();
        return new DeferBackgroundWorkAction(ayoeVar, parcel);
    }
}
