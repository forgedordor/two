package com.google.android.gms.usagereporting.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.aidl.BaseProxy;
import com.google.android.aidl.BaseStub;

/* compiled from: PG */
/* loaded from: classes3.dex */
public interface IUsageReportingOptInOptionsChangedListener extends IInterface {

    /* compiled from: PG */
    public static abstract class Stub extends BaseStub implements IUsageReportingOptInOptionsChangedListener {
        static final int TRANSACTION_onOptInOptionsChanged = 2;

        /* compiled from: PG */
        public static class Proxy extends BaseProxy implements IUsageReportingOptInOptionsChangedListener {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.usagereporting.internal.IUsageReportingOptInOptionsChangedListener");
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.google.android.gms.usagereporting.internal.IUsageReportingOptInOptionsChangedListener
            public void onOptInOptionsChanged() {
                transactOneway(2, obtainAndWriteInterfaceToken());
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Stub() {
            super("com.google.android.gms.usagereporting.internal.IUsageReportingOptInOptionsChangedListener");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public static IUsageReportingOptInOptionsChangedListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.usagereporting.internal.IUsageReportingOptInOptionsChangedListener");
            return iInterfaceQueryLocalInterface instanceof IUsageReportingOptInOptionsChangedListener ? (IUsageReportingOptInOptionsChangedListener) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.aidl.BaseStub
        protected boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 2) {
                return false;
            }
            onOptInOptionsChanged();
            return true;
        }
    }

    void onOptInOptionsChanged();
}
