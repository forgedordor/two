package com.google.android.gms.location.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import defpackage.sgh;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface IFusedLocationProviderCallback extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements IFusedLocationProviderCallback {
        static final int TRANSACTION_onFusedLocationProviderResult = 1;
        static final int TRANSACTION_onRequestRemoved = 2;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements IFusedLocationProviderCallback {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.location.internal.IFusedLocationProviderCallback
            public void onFusedLocationProviderResult(FusedLocationProviderResult fusedLocationProviderResult) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                sgh.d(parcelObtainAndWriteInterfaceToken, fusedLocationProviderResult);
                transactOneway(1, parcelObtainAndWriteInterfaceToken);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.location.internal.IFusedLocationProviderCallback
            public void onRequestRemoved() {
                transactOneway(2, obtainAndWriteInterfaceToken());
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static IFusedLocationProviderCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            return iInterfaceQueryLocalInterface instanceof IFusedLocationProviderCallback ? (IFusedLocationProviderCallback) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                FusedLocationProviderResult fusedLocationProviderResult = (FusedLocationProviderResult) sgh.a(parcel, FusedLocationProviderResult.CREATOR);
                enforceNoDataAvail(parcel);
                onFusedLocationProviderResult(fusedLocationProviderResult);
            } else {
                if (i != 2) {
                    return false;
                }
                onRequestRemoved();
            }
            return true;
        }
    }

    void onFusedLocationProviderResult(FusedLocationProviderResult fusedLocationProviderResult);

    void onRequestRemoved();
}
