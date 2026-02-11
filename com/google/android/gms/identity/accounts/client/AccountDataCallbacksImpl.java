package com.google.android.gms.identity.accounts.client;

import com.google.android.gms.identity.accounts.api.AccountData;
import com.google.android.gms.identity.accounts.service.IAccountDataCallbacks;
import defpackage.dclh;
import java.util.concurrent.CountDownLatch;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class AccountDataCallbacksImpl extends IAccountDataCallbacks.Stub implements AccountDataCallbacks {
    private final CountDownLatch a = new CountDownLatch(1);
    private AccountData b;
    private byte[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.identity.accounts.client.AccountDataCallbacks
    public void await() throws InterruptedException {
        this.a.await();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.identity.accounts.client.AccountDataCallbacks
    public AccountData getAccountData() {
        dclh.i(this.a.getCount() == 0, "Call await() before this method.");
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.identity.accounts.client.AccountDataCallbacks
    public byte[] getEncryptedBytes() {
        dclh.i(this.a.getCount() == 0, "Call await() before this method.");
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.identity.accounts.service.IAccountDataCallbacks
    public void onAccountDataDecrypted(AccountData accountData) {
        this.b = accountData;
        this.a.countDown();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.identity.accounts.service.IAccountDataCallbacks
    public void onAccountDataEncrypted(byte[] bArr) {
        this.c = bArr;
        this.a.countDown();
    }
}
