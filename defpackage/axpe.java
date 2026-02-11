package defpackage;

import android.os.Parcel;
import com.google.android.apps.messaging.shared.datamodel.action.HandleLowStorageAction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axpe implements ayms {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axpe(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Landroid/os/Parcel;)Lcom/google/android/apps/messaging/shared/datamodel/action/common/Action; */
    @Override // defpackage.ayms
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final HandleLowStorageAction c(Parcel parcel) {
        cmqa cmqaVar = (cmqa) this.a.b();
        cmqaVar.getClass();
        parcel.getClass();
        return new HandleLowStorageAction(cmqaVar, parcel);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final HandleLowStorageAction b(int i, long j) {
        cmqa cmqaVar = (cmqa) this.a.b();
        cmqaVar.getClass();
        return new HandleLowStorageAction(cmqaVar, i, j);
    }
}
