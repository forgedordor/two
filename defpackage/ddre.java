package defpackage;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddre {
    public float a;
    public float b;
    public float c;
    private LatLng d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CameraPosition a() {
        return new CameraPosition(this.d, this.a, this.b, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(LatLng latLng) {
        dclh.n(latLng, "location must not be null.");
        this.d = latLng;
    }
}
