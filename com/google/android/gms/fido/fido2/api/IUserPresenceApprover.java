package com.google.android.gms.fido.fido2.api;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface IUserPresenceApprover extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements IUserPresenceApprover {
        static final int TRANSACTION_approve = 1;
        static final int TRANSACTION_reject = 2;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements IUserPresenceApprover {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.fido.fido2.api.IUserPresenceApprover");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.fido.fido2.api.IUserPresenceApprover
            public void approve() {
                transactAndReadExceptionReturnVoid(1, obtainAndWriteInterfaceToken());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.fido.fido2.api.IUserPresenceApprover
            public void reject() {
                transactAndReadExceptionReturnVoid(2, obtainAndWriteInterfaceToken());
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.fido.fido2.api.IUserPresenceApprover");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static IUserPresenceApprover asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.api.IUserPresenceApprover");
            return iInterfaceQueryLocalInterface instanceof IUserPresenceApprover ? (IUserPresenceApprover) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                approve();
            } else {
                if (i != 2) {
                    return false;
                }
                reject();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void approve();

    void reject();
}
