package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nay implements nav {
    private final UUID a;
    private final MediaDrm b;
    private int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private nay(UUID uuid) {
        mee.b(!maf.b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm(q(uuid));
        this.b = mediaDrm;
        this.c = 1;
        if (maf.d.equals(uuid) && "ASUS_Z00AD".equals(Build.MODEL)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static nay o(UUID uuid) {
        try {
            return new nay(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new nbc(e);
        } catch (Exception e2) {
            throw new nbc(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static UUID q(UUID uuid) {
        return r(uuid) ? maf.b : uuid;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean r(UUID uuid) {
        return Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, maf.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final int a() {
        return 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final /* bridge */ /* synthetic */ mir b(byte[] bArr) {
        return new naw(q(this.a), bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01eb  */
    @Override // defpackage.nav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nat c(byte[] bArr, List list, int i, HashMap map) throws NotProvisionedException {
        byte[] bArr2;
        String str;
        int i2;
        man manVar;
        byte[] bArrC;
        ntr ntrVarA;
        man manVar2 = null;
        if (list != null) {
            UUID uuid = this.a;
            if (!maf.d.equals(uuid)) {
                manVar = (man) list.get(0);
            } else if (Build.VERSION.SDK_INT < 28 || list.size() <= 1) {
                i2 = 0;
                while (true) {
                    if (i2 < list.size()) {
                        manVar = (man) list.get(0);
                        break;
                    }
                    man manVar3 = (man) list.get(i2);
                    byte[] bArr3 = manVar3.d;
                    mee.f(bArr3);
                    ntr ntrVarA2 = nts.a(bArr3);
                    if (ntrVarA2 != null && ntrVarA2.b == 1) {
                        manVar = manVar3;
                        break;
                    }
                    i2++;
                }
            } else {
                man manVar4 = (man) list.get(0);
                int length = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    man manVar5 = (man) list.get(i3);
                    byte[] bArr4 = manVar5.d;
                    mee.f(bArr4);
                    if (Objects.equals(manVar5.c, manVar4.c) && Objects.equals(manVar5.b, manVar4.b) && nts.a(bArr4) != null) {
                        length += bArr4.length;
                    } else {
                        i2 = 0;
                        while (true) {
                            if (i2 < list.size()) {
                            }
                            i2++;
                        }
                    }
                }
                byte[] bArr5 = new byte[length];
                int i4 = 0;
                for (int i5 = 0; i5 < list.size(); i5++) {
                    byte[] bArr6 = ((man) list.get(i5)).d;
                    mee.f(bArr6);
                    int length2 = bArr6.length;
                    System.arraycopy(bArr6, 0, bArr5, i4, length2);
                    i4 += length2;
                }
                manVar = new man(manVar4.a, manVar4.b, manVar4.c, bArr5);
            }
            byte[] bArrB = manVar.d;
            mee.f(bArrB);
            UUID uuid2 = maf.e;
            if (uuid2.equals(uuid)) {
                byte[] bArrC2 = nts.c(bArrB, uuid);
                if (bArrC2 != null) {
                    bArrB = bArrC2;
                }
                mfr mfrVar = new mfr(bArrB);
                int iF = mfrVar.f();
                short sB = mfrVar.B();
                short sB2 = mfrVar.B();
                if (sB == 1 && sB2 == 1) {
                    String strZ = mfrVar.z(mfrVar.B(), StandardCharsets.UTF_16LE);
                    if (!strZ.contains("<LA_URL>")) {
                        int iIndexOf = strZ.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            mff.f("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                            iIndexOf = -1;
                        }
                        String str2 = strZ.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strZ.substring(iIndexOf);
                        int i6 = iF + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i6);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i6);
                        byteBufferAllocate.putShort((short) 1);
                        byteBufferAllocate.putShort((short) 1);
                        int length3 = str2.length();
                        byteBufferAllocate.putShort((short) (length3 + length3));
                        byteBufferAllocate.put(str2.getBytes(StandardCharsets.UTF_16LE));
                        bArrB = byteBufferAllocate.array();
                    }
                } else {
                    mff.e("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArrB = nts.b(uuid2, null, bArrB);
            }
            if (r(uuid) && (ntrVarA = nts.a(bArrB)) != null) {
                bArrB = nts.b(maf.b, ntrVarA.d, ntrVarA.c);
            }
            if (!uuid2.equals(uuid) || !"Amazon".equals(Build.MANUFACTURER) || ((!"AFTB".equals(Build.MODEL) && !"AFTS".equals(Build.MODEL) && !"AFTM".equals(Build.MODEL) && !"AFTT".equals(Build.MODEL)) || (bArrC = nts.c(bArrB, uuid)) == null)) {
                bArrC = bArrB;
            }
            bArr2 = bArrC;
            str = manVar.c;
            manVar2 = manVar;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.b.getKeyRequest(bArr, bArr2, str, i, map);
        UUID uuid3 = this.a;
        byte[] data = keyRequest.getData();
        if (maf.c.equals(uuid3) && Build.VERSION.SDK_INT < 27) {
            data = mgb.af(mgb.J(data).replace('+', '-').replace('/', '_'));
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String strP = p();
                if (Objects.equals(strP, "1.2") || Objects.equals(strP, "aidl-1")) {
                    defaultUrl = "";
                }
            }
        }
        if (TextUtils.isEmpty(defaultUrl) && manVar2 != null) {
            String str3 = manVar2.b;
            if (!TextUtils.isEmpty(str3)) {
                defaultUrl = str3;
            }
        }
        keyRequest.getRequestType();
        return new nat(data, defaultUrl);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final nau d() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new nau(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final Map e(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final void f(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final void g(byte[] bArr) throws DeniedByServerException {
        this.b.provideProvisionResponse(bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final synchronized void h() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final void i(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final void j(byte[] bArr, mwx mwxVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                MediaDrm mediaDrm = this.b;
                LogSessionId logSessionIdA = mwxVar.a();
                if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    return;
                }
                MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
                mee.f(playbackComponent);
                playbackComponent.setLogSessionId(logSessionIdA);
            } catch (UnsupportedOperationException unused) {
                mff.f("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r0.startsWith("16.0") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if (r0.equals(defpackage.maf.c) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r0 = r3.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        return r0.requiresSecureDecoder(r5, r0.getSecurityLevel(r4));
     */
    @Override // defpackage.nav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(byte[] bArr, String str) throws Throwable {
        MediaCrypto mediaCrypto;
        if (Build.VERSION.SDK_INT >= 31) {
            UUID uuid = this.a;
            if (uuid.equals(maf.d)) {
                String strP = p();
                if (!strP.startsWith("v5.")) {
                    if (!strP.startsWith("14.")) {
                        if (!strP.startsWith("15.")) {
                        }
                    }
                }
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto(q(this.a), bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (MediaCryptoException unused) {
        }
        try {
            boolean zRequiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return zRequiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            boolean z = !this.a.equals(maf.c);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final byte[] l() {
        return this.b.openSession();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final byte[] m(byte[] bArr, byte[] bArr2) throws JSONException {
        if (maf.c.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(mgb.J(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(mzg.a(jSONObject2.getString("k")));
                    sb.append("\",\"kid\":\"");
                    sb.append(mzg.a(jSONObject2.getString("kid")));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = mgb.af(sb.toString());
            } catch (JSONException e) {
                mff.d("ClearKeyUtil", "Failed to adjust response data: ".concat(mgb.J(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nav
    public final void n(final mzq mzqVar) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: nax
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                mzr mzrVar = mzqVar.a.l;
                mee.f(mzrVar);
                mzrVar.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String p() {
        return this.b.getPropertyString(BusinessInfoDatabaseConstants.BusinessInfoMetadataTableConstants.Columns.VERSION);
    }
}
