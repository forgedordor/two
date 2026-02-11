package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface ICancelableCallback extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements ICancelableCallback {
        static final int TRANSACTION_onCancel = 2;
        static final int TRANSACTION_onFinish = 1;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements ICancelableCallback {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.maps.internal.ICancelableCallback");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.maps.internal.ICancelableCallback
            public void onCancel() {
                transactAndReadExceptionReturnVoid(2, obtainAndWriteInterfaceToken());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.maps.internal.ICancelableCallback
            public void onFinish() {
                transactAndReadExceptionReturnVoid(1, obtainAndWriteInterfaceToken());
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.maps.internal.ICancelableCallback");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static ICancelableCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICancelableCallback");
            return iInterfaceQueryLocalInterface instanceof ICancelableCallback ? (ICancelableCallback) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                onFinish();
            } else {
                if (i != 2) {
                    return false;
                }
                onCancel();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onCancel();

    void onFinish();
}
