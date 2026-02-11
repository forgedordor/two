package defpackage;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.google.android.ims.provisioning.config.InstantMessageConfiguration;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgxc implements dgxm {
    private static final dfny a = dfod.a(202254264);
    private final Context b;
    private final dgiq c;
    private final dgxf d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgxc(Context context, dgiq dgiqVar, dgxf dgxfVar) {
        this.b = context;
        this.c = dgiqVar;
        this.d = dgxfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:126:0x0124 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: java.lang.Object[] */
    /* JADX WARN: Failed to find 'out' block for switch in B:63:0x010b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0184 A[EXC_TOP_SPLITTER, PHI: r4
      0x0184: PHI (r4v10 android.content.Context) = 
      (r4v19 android.content.Context)
      (r4v20 android.content.Context)
      (r4v21 android.content.Context)
      (r4v22 android.content.Context)
      (r4v23 android.content.Context)
      (r4v24 android.content.Context)
     binds: [B:87:0x017f, B:70:0x012c, B:72:0x0132, B:74:0x0138, B:81:0x0161, B:82:0x0163] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012e A[Catch: dhkf -> 0x017e, TryCatch #1 {dhkf -> 0x017e, blocks: (B:69:0x0124, B:71:0x012e, B:73:0x0134, B:75:0x013a, B:78:0x0148, B:80:0x0154, B:83:0x0165, B:84:0x0172), top: B:126:0x0124 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x01d2 -> B:125:0x01e8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x01a7 -> B:125:0x01e8). Please report as a decompilation issue!!! */
    @Override // defpackage.dgxm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dgwx a() {
        dgiq dgiqVar;
        Context context;
        NetworkInfo networkInfoD;
        int iC;
        NetworkInfo networkInfoD2;
        NetworkInfo networkInfoD3;
        NetworkInfo networkInfoD4;
        int iC2;
        NetworkInfo networkInfoD5;
        int iC3;
        NetworkInfo networkInfoD6;
        int iC4;
        dgwx dgwxVar = new dgwx(this.d.a);
        dgiq dgiqVar2 = this.c;
        dgwxVar.h(dgiqVar2.s().mFullyIntegratedMessagingSupported);
        if (dgiqVar2.r().mChatAuth) {
            dgwxVar.e(true);
            dgwxVar.q(true);
        }
        InstantMessageConfiguration instantMessageConfigurationO = dgiqVar2.o();
        if (!((Boolean) a.a()).booleanValue()) {
            Context context2 = this.b;
            if (dhhi.b(context2)) {
                dgiqVar = this.c;
                if (!TextUtils.isEmpty(dgiqVar.o().mFtHttpContentServerUri)) {
                    dgwxVar.i(true);
                }
                dgwxVar.n(true);
                dgwxVar.f(instantMessageConfigurationO.mFtThumbnailSupported);
                dgwxVar.k(dgiqVar.r().mGeoLocPushAuth);
                dgwxVar.j(dgiqVar.r().mGeoLocPullAuth == 0);
            } else {
                try {
                    networkInfoD6 = dhkq.f(context2).d();
                } catch (dhkf e) {
                    dhja.s(e, "Failed due to missing permission.", new Object[0]);
                }
                if (networkInfoD6 != null && networkInfoD6.getType() == 0 && networkInfoD6.isConnected() && ((iC4 = dhkv.g(context2).c()) == 1 || iC4 == 4 || iC4 == 7)) {
                    dhja.c("2.5G connection is available. Type: %d", Integer.valueOf(iC4));
                } else {
                    try {
                        networkInfoD5 = dhkq.f(context2).d();
                    } catch (dhkf e2) {
                        dhja.s(e2, "Failed due to missing permission.", new Object[0]);
                    }
                    if (networkInfoD5 != null && networkInfoD5.getType() == 0 && networkInfoD5.isConnected() && (iC3 = dhkv.g(context2).c()) == 2) {
                        dhja.c("2.5G connection is available. Type: %d", Integer.valueOf(iC3));
                    } else {
                        try {
                            networkInfoD4 = dhkq.f(context2).d();
                        } catch (dhkf e3) {
                            dhja.s(e3, "Failed due to missing permission.", new Object[0]);
                        }
                        if (networkInfoD4 == null || networkInfoD4.getType() != 0 || !networkInfoD4.isConnected() || ((iC2 = dhkv.g(context2).c()) != 3 && iC2 != 5)) {
                            try {
                                networkInfoD3 = dhkq.f(context2).d();
                            } catch (dhkf e4) {
                                dhja.s(e4, "Failed due to missing permission.", new Object[0]);
                            }
                            if (networkInfoD3 != null && networkInfoD3.getType() == 0 && networkInfoD3.isConnected()) {
                                int iC5 = dhkv.g(context2).c();
                                switch (iC5) {
                                    case 6:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 12:
                                    case 14:
                                        dhja.c("3.5G connection is available. Type: %d", Integer.valueOf(iC5));
                                        break;
                                    case 7:
                                    case 11:
                                    case 13:
                                    default:
                                        networkInfoD2 = dhkq.f(context2).d();
                                        context = context2;
                                        if (networkInfoD2 == null) {
                                        }
                                        break;
                                }
                            } else {
                                try {
                                    networkInfoD2 = dhkq.f(context2).d();
                                    context = context2;
                                } catch (dhkf e5) {
                                    dhja.s(e5, "Failed due to missing permission.", new Object[0]);
                                    context = context2;
                                }
                                if (networkInfoD2 == null) {
                                    context = context2;
                                    if (networkInfoD2.getType() == 0) {
                                        context = context2;
                                        if (networkInfoD2.isConnected()) {
                                            int iC6 = dhkv.g(context2).c();
                                            if (iC6 != 15) {
                                                int type = networkInfoD2.getType();
                                                int subtype = networkInfoD2.getSubtype();
                                                context = context2;
                                                context = context2;
                                                if (type == 30) {
                                                    dhja.c("4G connection is available. Type: %d", 30);
                                                    context2 = context2;
                                                } else if (type == 0 && subtype == 30) {
                                                    dhja.c("4G connection is available. Type: %d", 0);
                                                    context2 = context2;
                                                } else {
                                                    try {
                                                        networkInfoD = dhkq.f(context).d();
                                                    } catch (dhkf e6) {
                                                        dhja.s(e6, "Failed due to missing permission.", new Object[0]);
                                                    }
                                                    if (networkInfoD != null && networkInfoD.getType() == 0 && networkInfoD.isConnected() && (iC = dhkv.g(context).c()) == 13) {
                                                        dhja.c("4G LTE connection is available. Type: %d", Integer.valueOf(iC));
                                                        context2 = context;
                                                    } else {
                                                        try {
                                                            NetworkInfo networkInfoD7 = dhkq.f(context).d();
                                                            if (networkInfoD7 != null && networkInfoD7.getType() == 6 && networkInfoD7.isConnected()) {
                                                                Object[] objArr = new Object[0];
                                                                dhja.c("Wimax connection is available.", objArr);
                                                                context2 = objArr;
                                                            }
                                                        } catch (dhkf e7) {
                                                            dhja.s(e7, "Failed due to missing permission.", new Object[0]);
                                                        }
                                                        dhja.o("Data connection not sufficient for file transfer.", new Object[0]);
                                                    }
                                                }
                                            } else {
                                                dhja.c("4G connection is available. Type: %d", Integer.valueOf(iC6));
                                                context2 = context2;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            dhja.c("3G connection is available. Type: %d", Integer.valueOf(iC2));
                        }
                    }
                }
                dgiqVar = this.c;
                if (!TextUtils.isEmpty(dgiqVar.o().mFtHttpContentServerUri)) {
                }
                dgwxVar.n(true);
                dgwxVar.f(instantMessageConfigurationO.mFtThumbnailSupported);
                dgwxVar.k(dgiqVar.r().mGeoLocPushAuth);
                dgwxVar.j(dgiqVar.r().mGeoLocPullAuth == 0);
            }
        }
        dgwxVar.s(false);
        dgwxVar.g(dfpq.o());
        dgwxVar.l(dfpq.p());
        dgwxVar.p(true);
        dgwxVar.r(true);
        return dgwxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgxm
    public final dgwx b() {
        dgwx dgwxVar = new dgwx(this.d.a);
        dgiq dgiqVar = this.c;
        boolean z = dgiqVar.r().mChatAuth;
        dgwxVar.e(z);
        dgwxVar.q(z);
        dgwxVar.n(true);
        dgwxVar.f(dgiqVar.o().mFtThumbnailSupported);
        dgwxVar.k(dgiqVar.r().mGeoLocPushAuth);
        dgwxVar.j(dgiqVar.r().mGeoLocPullAuth != 0);
        dgwxVar.i(!TextUtils.isEmpty(r3.mFtHttpContentServerUri));
        dgwxVar.g(dfpq.o());
        dgwxVar.l(dfpq.p());
        dgwxVar.n(false);
        return dgwxVar;
    }
}
