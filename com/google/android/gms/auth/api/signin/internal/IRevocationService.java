package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface IRevocationService extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements IRevocationService {
        static final int TRANSACTION_cleanupClientState = 2;
        static final int TRANSACTION_revokeAccess = 1;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements IRevocationService {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.auth.api.signin.internal.IRevocationService");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.auth.api.signin.internal.IRevocationService
            public void cleanupClientState() {
                transactOneway(2, obtainAndWriteInterfaceToken());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.auth.api.signin.internal.IRevocationService
            public void revokeAccess() {
                transactOneway(1, obtainAndWriteInterfaceToken());
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static IRevocationService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.IRevocationService");
            return iInterfaceQueryLocalInterface instanceof IRevocationService ? (IRevocationService) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                revokeAccess();
            } else {
                if (i != 2) {
                    return false;
                }
                cleanupClientState();
            }
            return true;
        }
    }

    void cleanupClientState();

    void revokeAccess();
}
