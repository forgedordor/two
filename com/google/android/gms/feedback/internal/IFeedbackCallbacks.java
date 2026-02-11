package com.google.android.gms.feedback.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface IFeedbackCallbacks extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements IFeedbackCallbacks {
        static final int TRANSACTION_onCompleted = 3;
        static final int TRANSACTION_onCujSelected = 1;
        static final int TRANSACTION_onIntentSelected = 2;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements IFeedbackCallbacks {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.feedback.internal.IFeedbackCallbacks");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.feedback.internal.IFeedbackCallbacks
            public void onCompleted() {
                transactOneway(3, obtainAndWriteInterfaceToken());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.feedback.internal.IFeedbackCallbacks
            public void onCujSelected(String str) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                parcelObtainAndWriteInterfaceToken.writeString(str);
                transactOneway(1, parcelObtainAndWriteInterfaceToken);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.feedback.internal.IFeedbackCallbacks
            public void onIntentSelected(String str) {
                Parcel parcelObtainAndWriteInterfaceToken = obtainAndWriteInterfaceToken();
                parcelObtainAndWriteInterfaceToken.writeString(str);
                transactOneway(2, parcelObtainAndWriteInterfaceToken);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.feedback.internal.IFeedbackCallbacks");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static IFeedbackCallbacks asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.feedback.internal.IFeedbackCallbacks");
            return iInterfaceQueryLocalInterface instanceof IFeedbackCallbacks ? (IFeedbackCallbacks) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                String string = parcel.readString();
                enforceNoDataAvail(parcel);
                onCujSelected(string);
            } else if (i == 2) {
                String string2 = parcel.readString();
                enforceNoDataAvail(parcel);
                onIntentSelected(string2);
            } else {
                if (i != 3) {
                    return false;
                }
                onCompleted();
            }
            return true;
        }
    }

    void onCompleted();

    void onCujSelected(String str);

    void onIntentSelected(String str);
}
