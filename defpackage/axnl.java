package defpackage;

import android.os.Parcel;
import com.google.android.apps.messaging.shared.datamodel.action.EnsureConnectivityStabilizedAction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axnl implements ayms {
    private final fcsu a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axnl(fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        this.a = fcsuVar;
        fcsuVar2.getClass();
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Landroid/os/Parcel;)Lcom/google/android/apps/messaging/shared/datamodel/action/common/Action; */
    @Override // defpackage.ayms
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final EnsureConnectivityStabilizedAction c(Parcel parcel) {
        cqbm cqbmVar = (cqbm) this.a.b();
        cqbmVar.getClass();
        ains ainsVar = (ains) this.b.b();
        ainsVar.getClass();
        parcel.getClass();
        return new EnsureConnectivityStabilizedAction(cqbmVar, ainsVar, parcel);
    }
}
