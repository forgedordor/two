package defpackage;

import android.location.Location;
import com.google.android.gms.location.ILocationListener;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ddpl extends ILocationListener.Stub {
    public final ddpe a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddpl(ddpe ddpeVar) {
        this.a = ddpeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.location.ILocationListener
    public final void onLocationChanged(Location location) {
        this.a.b().b(new ddpj(location));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.location.ILocationListener
    public final void onRemoved() {
        this.a.b().b(new ddpk(this));
    }
}
