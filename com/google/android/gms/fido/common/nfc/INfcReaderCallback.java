package com.google.android.gms.fido.common.nfc;

import android.nfc.Tag;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;
import defpackage.sgh;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface INfcReaderCallback extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements INfcReaderCallback {
        static final int TRANSACTION_onTagDiscovered = 1;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements INfcReaderCallback {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.fido.common.nfc.INfcReaderCallback");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.fido.common.nfc.INfcReaderCallback
            public void onTagDiscovered(Tag tag) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                sgh.d(parcelObtainAndWriteInterfaceToken, tag);
                transactAndReadExceptionReturnVoid(1, parcelObtainAndWriteInterfaceToken);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.fido.common.nfc.INfcReaderCallback");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static INfcReaderCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.common.nfc.INfcReaderCallback");
            return iInterfaceQueryLocalInterface instanceof INfcReaderCallback ? (INfcReaderCallback) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                return false;
            }
            Tag tag = (Tag) sgh.a(parcel, Tag.CREATOR);
            enforceNoDataAvail(parcel);
            onTagDiscovered(tag);
            parcel2.writeNoException();
            return true;
        }
    }

    void onTagDiscovered(Tag tag);
}
