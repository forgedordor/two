package com.google.android.gms.common.audience.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import com.google.android.gms.common.people.data.AudienceMember;
import defpackage.sgh;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface IAudienceViewCallbacks extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements IAudienceViewCallbacks {
        static final int TRANSACTION_editAudience = 4;
        static final int TRANSACTION_removeAudienceMember = 3;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements IAudienceViewCallbacks {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.audience.dynamite.IAudienceViewCallbacks");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.common.audience.dynamite.IAudienceViewCallbacks
            public void editAudience() {
                transactAndReadExceptionReturnVoid(4, obtainAndWriteInterfaceToken());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.common.audience.dynamite.IAudienceViewCallbacks
            public void removeAudienceMember(AudienceMember audienceMember) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                sgh.d(parcelObtainAndWriteInterfaceToken, audienceMember);
                transactAndReadExceptionReturnVoid(3, parcelObtainAndWriteInterfaceToken);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.common.audience.dynamite.IAudienceViewCallbacks");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static IAudienceViewCallbacks asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.audience.dynamite.IAudienceViewCallbacks");
            return iInterfaceQueryLocalInterface instanceof IAudienceViewCallbacks ? (IAudienceViewCallbacks) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 3) {
                AudienceMember audienceMember = (AudienceMember) sgh.a(parcel, AudienceMember.CREATOR);
                enforceNoDataAvail(parcel);
                removeAudienceMember(audienceMember);
            } else {
                if (i != 4) {
                    return false;
                }
                editAudience();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void editAudience();

    void removeAudienceMember(AudienceMember audienceMember);
}
