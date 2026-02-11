package defpackage;

import com.google.android.gms.wearable.internal.GetFdForAssetResponse;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dets extends deto {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dets(dcgq dcgqVar) {
        super(dcgqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.wearable.internal.AbstractWearableCallbacks, com.google.android.gms.wearable.internal.IWearableCallbacks
    public final void onGetFdForAsset(GetFdForAssetResponse getFdForAssetResponse) {
        a(new deqv(detm.a(getFdForAssetResponse.a), getFdForAssetResponse.b));
    }
}
