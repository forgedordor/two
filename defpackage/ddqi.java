package defpackage;

import com.google.android.gms.maps.internal.IOnMapClickListener;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddqi extends IOnMapClickListener.Stub {
    final /* synthetic */ czdp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddqi(czdp czdpVar) {
        this.a = czdpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.maps.internal.IOnMapClickListener
    public final void onMapClick(LatLng latLng) {
        this.a.a.R.f(latLng);
    }
}
