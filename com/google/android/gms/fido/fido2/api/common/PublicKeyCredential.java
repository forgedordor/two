package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.common.Transport;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementResponse;
import defpackage.dclc;
import defpackage.dclh;
import defpackage.dclw;
import defpackage.dcmw;
import defpackage.dcyp;
import defpackage.ekih;
import defpackage.eomt;
import defpackage.evqs;
import defpackage.extp;
import defpackage.extq;
import defpackage.extt;
import defpackage.extu;
import defpackage.extv;
import defpackage.extw;
import defpackage.exty;
import defpackage.fbbe;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class PublicKeyCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = new dcyp();
    public final String a;
    public final String b;
    public final AuthenticatorAttestationResponse c;
    public final AuthenticatorAssertionResponse d;
    public final AuthenticatorErrorResponse e;
    public final AuthenticationExtensionsClientOutputs f;
    public final String g;
    public String h;
    private final evqs i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PublicKeyCredential(String str, String str2, evqs evqsVar, AuthenticatorAttestationResponse authenticatorAttestationResponse, AuthenticatorAssertionResponse authenticatorAssertionResponse, AuthenticatorErrorResponse authenticatorErrorResponse, AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, String str3) {
        boolean z = true;
        dclh.b((authenticatorAttestationResponse != null && authenticatorAssertionResponse == null && authenticatorErrorResponse == null) || (authenticatorAttestationResponse == null && authenticatorAssertionResponse != null && authenticatorErrorResponse == null) || (authenticatorAttestationResponse == null && authenticatorAssertionResponse == null && authenticatorErrorResponse != null), "Must provide a response object.");
        if (authenticatorErrorResponse == null && (str == null || evqsVar == null)) {
            z = false;
        }
        dclh.b(z, "Must provide id and rawId if not an error response.");
        this.a = str;
        this.b = str2;
        this.i = evqsVar;
        this.c = authenticatorAttestationResponse;
        this.d = authenticatorAssertionResponse;
        this.e = authenticatorErrorResponse;
        this.f = authenticationExtensionsClientOutputs;
        this.g = str3;
        this.h = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return dclc.a(this.a, publicKeyCredential.a) && dclc.a(this.b, publicKeyCredential.b) && dclc.a(this.i, publicKeyCredential.i) && dclc.a(this.c, publicKeyCredential.c) && dclc.a(this.d, publicKeyCredential.d) && dclc.a(this.e, publicKeyCredential.e) && dclc.a(this.f, publicKeyCredential.f) && dclc.a(this.g, publicKeyCredential.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.i, this.d, this.c, this.e, this.f, this.g});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        evqs evqsVar = this.i;
        byte[] bArrI = evqsVar == null ? null : evqsVar.I();
        String str = this.b;
        String str2 = this.a;
        AuthenticatorAttestationResponse authenticatorAttestationResponse = this.c;
        AuthenticatorAssertionResponse authenticatorAssertionResponse = this.d;
        AuthenticatorErrorResponse authenticatorErrorResponse = this.e;
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = this.f;
        String str3 = this.g;
        return "PublicKeyCredential{\n id='" + str2 + "', \n type='" + str + "', \n rawId=" + dcmw.c(bArrI) + ", \n registerResponse=" + String.valueOf(authenticatorAttestationResponse) + ", \n signResponse=" + String.valueOf(authenticatorAssertionResponse) + ", \n errorResponse=" + String.valueOf(authenticatorErrorResponse) + ", \n extensionsClientOutputs=" + String.valueOf(authenticationExtensionsClientOutputs) + ", \n authenticatorAttachment='" + str3 + "'}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c9 A[Catch: extu -> 0x02b2, JSONException -> 0x02f9, TRY_LEAVE, TryCatch #7 {extu -> 0x02b2, blocks: (B:54:0x0196, B:61:0x01b8, B:63:0x01c9, B:68:0x01e1, B:71:0x01fd, B:73:0x0211, B:75:0x0217, B:76:0x0234, B:77:0x0239, B:78:0x023a, B:79:0x023f, B:84:0x024a, B:86:0x0257, B:88:0x0265, B:89:0x027d, B:90:0x0282, B:91:0x0283, B:92:0x0288, B:97:0x02ac, B:98:0x02b1), top: B:163:0x0196, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x029d A[Catch: JSONException -> 0x02f9, TRY_LEAVE, TryCatch #8 {JSONException -> 0x02f9, blocks: (B:32:0x00a1, B:33:0x00c4, B:35:0x00cb, B:37:0x00d9, B:39:0x00e4, B:38:0x00df, B:40:0x00e7, B:41:0x00f2, B:42:0x010c, B:44:0x011d, B:45:0x0123, B:46:0x0127, B:48:0x0139, B:49:0x0157, B:50:0x0170, B:54:0x0196, B:93:0x0289, B:95:0x029d, B:61:0x01b8, B:63:0x01c9, B:68:0x01e1, B:71:0x01fd, B:73:0x0211, B:75:0x0217, B:76:0x0234, B:77:0x0239, B:78:0x023a, B:79:0x023f, B:84:0x024a, B:86:0x0257, B:88:0x0265, B:89:0x027d, B:90:0x0282, B:91:0x0283, B:92:0x0288, B:97:0x02ac, B:98:0x02b1, B:100:0x02b3, B:101:0x02ba, B:102:0x02bb, B:103:0x02c0, B:107:0x02c4, B:108:0x02cb, B:109:0x02cc, B:110:0x02d3, B:112:0x02d5, B:113:0x02dc, B:114:0x02dd, B:115:0x02e4, B:117:0x02e6, B:118:0x02ed, B:122:0x02f1, B:123:0x02f8), top: B:164:0x00a1, outer: #9, inners: #0, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ac A[Catch: extu -> 0x02b2, JSONException -> 0x02f9, TRY_ENTER, TryCatch #7 {extu -> 0x02b2, blocks: (B:54:0x0196, B:61:0x01b8, B:63:0x01c9, B:68:0x01e1, B:71:0x01fd, B:73:0x0211, B:75:0x0217, B:76:0x0234, B:77:0x0239, B:78:0x023a, B:79:0x023f, B:84:0x024a, B:86:0x0257, B:88:0x0265, B:89:0x027d, B:90:0x0282, B:91:0x0283, B:92:0x0288, B:97:0x02ac, B:98:0x02b1), top: B:163:0x0196, outer: #8 }] */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeToParcel(Parcel parcel, int i) throws JSONException {
        JSONObject jSONObject;
        int i2;
        int i3;
        boolean z;
        String str;
        extv extvVar;
        evqs evqsVar;
        byte[] bArrB;
        if (fbbe.b()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                evqs evqsVar2 = this.i;
                if (evqsVar2 != null && evqsVar2.I().length > 0) {
                    jSONObject2.put("rawId", dcmw.c(evqsVar2.I()));
                }
                String str2 = this.g;
                if (str2 != null) {
                    jSONObject2.put("authenticatorAttachment", str2);
                }
                String str3 = this.b;
                if (str3 != null && this.e == null) {
                    jSONObject2.put(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, str3);
                }
                String str4 = this.a;
                if (str4 != null) {
                    jSONObject2.put("id", str4);
                }
                String str5 = GroupManagementResponse.XML_TAG;
                AuthenticatorAssertionResponse authenticatorAssertionResponse = this.d;
                if (authenticatorAssertionResponse != null) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("clientDataJSON", dcmw.c(authenticatorAssertionResponse.b()));
                        jSONObject3.put("authenticatorData", dcmw.c(authenticatorAssertionResponse.a()));
                        jSONObject3.put("signature", dcmw.c(authenticatorAssertionResponse.d()));
                        if (authenticatorAssertionResponse.a != null) {
                            jSONObject3.put("userHandle", dcmw.c(authenticatorAssertionResponse.e()));
                        }
                        jSONObject = jSONObject3;
                        i2 = 4;
                        i3 = 1;
                        z = true;
                    } catch (JSONException e) {
                        throw new RuntimeException("Error encoding AuthenticatorAssertionResponse to JSON object", e);
                    }
                } else {
                    AuthenticatorAttestationResponse authenticatorAttestationResponse = this.c;
                    if (authenticatorAttestationResponse != null) {
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("clientDataJSON", dcmw.c(authenticatorAttestationResponse.b()));
                            jSONObject4.put("attestationObject", dcmw.c(authenticatorAttestationResponse.a()));
                            JSONArray jSONArray = new JSONArray();
                            int i4 = 0;
                            while (true) {
                                String[] strArr = authenticatorAttestationResponse.c;
                                i2 = 4;
                                if (i4 >= strArr.length) {
                                    break;
                                }
                                if (strArr[i4].equals(Transport.HYBRID.h)) {
                                    jSONArray.put(i4, "hybrid");
                                } else {
                                    jSONArray.put(i4, strArr[i4]);
                                }
                                i4++;
                            }
                            i3 = 1;
                            jSONObject4.put("transports", jSONArray);
                            byte[] bArrA = authenticatorAttestationResponse.a();
                            try {
                                bArrA.getClass();
                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Arrays.copyOf(bArrA, bArrA.length));
                                try {
                                    extv extvVar2 = (extv) extw.a(byteArrayInputStream, new exty(byteArrayInputStream)).f().a.get(new extt("authData"));
                                    if (extvVar2 == null) {
                                        throw new IllegalArgumentException("attestation object missing authData");
                                    }
                                    evqs evqsVar3 = extvVar2.d().a;
                                    ByteBuffer byteBufferO = evqsVar3.o();
                                    try {
                                        byteBufferO.position(byteBufferO.position() + 32);
                                        if ((byteBufferO.get() & 64) == 0) {
                                            throw new IllegalArgumentException("authData does not include credential data");
                                        }
                                        byteBufferO.position(byteBufferO.position() + 4);
                                        byteBufferO.position(byteBufferO.position() + 16);
                                        byteBufferO.position(byteBufferO.position() + byteBufferO.getShort());
                                        try {
                                            InputStream inputStreamM = evqsVar3.C(byteBufferO.position()).m();
                                            ekih ekihVar = extw.a(inputStreamM, new exty(inputStreamM)).f().a;
                                            extv extvVar3 = (extv) ekihVar.get(new extq(3L));
                                            jSONObject = jSONObject4;
                                            extv extvVar4 = (extv) ekihVar.get(new extq(1L));
                                            if (extvVar3 == null || extvVar4 == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            try {
                                                long j = extvVar3.e().a;
                                                long j2 = extvVar4.e().a;
                                                if (j2 == 1) {
                                                    str = "authenticatorData";
                                                    extvVar = (extv) ekihVar.get(new extq(-1L));
                                                    if (extvVar != null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    long j3 = extvVar.e().a;
                                                    evqsVar = evqsVar3;
                                                    long j4 = j2;
                                                    if (j2 == 2 && j3 == 1) {
                                                        extv extvVar5 = (extv) ekihVar.get(new extq(-2L));
                                                        extv extvVar6 = (extv) ekihVar.get(new extq(-3L));
                                                        if (extvVar5 == null || extvVar6 == null) {
                                                            throw new IllegalArgumentException("COSE key missing required fields");
                                                        }
                                                        evqs evqsVar4 = extvVar5.d().a;
                                                        evqs evqsVar5 = extvVar6.d().a;
                                                        if (evqsVar4.d() != 32 || evqsVar5.d() != 32) {
                                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                        }
                                                        bArrB = eomt.b(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), evqsVar4.I(), evqsVar5.I());
                                                    } else if (j4 == 1 && j3 == 6) {
                                                        extv extvVar7 = (extv) ekihVar.get(new extq(-2L));
                                                        if (extvVar7 == null) {
                                                            throw new IllegalArgumentException("COSE key missing required fields");
                                                        }
                                                        evqs evqsVar6 = extvVar7.d().a;
                                                        if (evqsVar6.d() != 32) {
                                                            throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                        }
                                                        bArrB = eomt.b(Base64.decode("MCowBQYDK2VwAyEA", 0), evqsVar6.I());
                                                    } else {
                                                        bArrB = null;
                                                    }
                                                    jSONObject.put(str, dcmw.c(evqsVar.I()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArrB != null) {
                                                        jSONObject.put("publicKey", dcmw.c(bArrB));
                                                    }
                                                    z = true;
                                                    str5 = GroupManagementResponse.XML_TAG;
                                                } else if (j2 == 2) {
                                                    j2 = 2;
                                                    str = "authenticatorData";
                                                    extvVar = (extv) ekihVar.get(new extq(-1L));
                                                    if (extvVar != null) {
                                                    }
                                                } else {
                                                    evqsVar = evqsVar3;
                                                    str = "authenticatorData";
                                                    bArrB = null;
                                                    jSONObject.put(str, dcmw.c(evqsVar.I()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArrB != null) {
                                                    }
                                                    z = true;
                                                    str5 = GroupManagementResponse.XML_TAG;
                                                }
                                            } catch (extu e2) {
                                                throw new IllegalArgumentException("COSE key ill-formed", e2);
                                            }
                                        } catch (extp e3) {
                                            e = e3;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        } catch (extu e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    } catch (IllegalArgumentException e5) {
                                        throw new IllegalArgumentException("ill-formed authenticator data", e5);
                                    }
                                } catch (extu e6) {
                                    throw new IllegalArgumentException("authData value has wrong type", e6);
                                }
                            } catch (extp e7) {
                                e = e7;
                                throw new IllegalArgumentException("failed to parse attestation object", e);
                            } catch (extu e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse attestation object", e);
                            }
                        } catch (JSONException e9) {
                            throw new RuntimeException("Error encoding AuthenticatorAttestationResponse to JSON object", e9);
                        }
                    } else {
                        i2 = 4;
                        i3 = 1;
                        AuthenticatorErrorResponse authenticatorErrorResponse = this.e;
                        if (authenticatorErrorResponse != null) {
                            try {
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("code", authenticatorErrorResponse.a.m);
                                Object obj = authenticatorErrorResponse.b;
                                if (obj != null) {
                                    jSONObject5.put("message", obj);
                                }
                                str5 = "error";
                                jSONObject = jSONObject5;
                            } catch (JSONException e10) {
                                throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e10);
                            }
                        } else {
                            str5 = GroupManagementResponse.XML_TAG;
                            jSONObject = null;
                        }
                        z = false;
                    }
                }
                if (jSONObject != null) {
                    jSONObject2.put(str5, jSONObject);
                }
                AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = this.f;
                if (authenticationExtensionsClientOutputs != null) {
                    jSONObject2.put("clientExtensionResults", authenticationExtensionsClientOutputs.a());
                } else if (z) {
                    jSONObject2.put("clientExtensionResults", new JSONObject());
                }
                this.h = jSONObject2.toString();
            } catch (JSONException e11) {
                throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e11);
            }
        } else {
            i2 = 4;
            i3 = 1;
        }
        int iA = dclw.a(parcel);
        dclw.m(parcel, i3, this.a, false);
        dclw.m(parcel, 2, this.b, false);
        evqs evqsVar7 = this.i;
        dclw.f(parcel, 3, evqsVar7 == null ? null : evqsVar7.I(), false);
        dclw.k(parcel, i2, this.c, i, false);
        dclw.k(parcel, 5, this.d, i, false);
        dclw.k(parcel, 6, this.e, i, false);
        dclw.k(parcel, 7, this.f, i, false);
        dclw.m(parcel, 8, this.g, false);
        dclw.m(parcel, 9, this.h, false);
        dclw.c(parcel, iA);
        this.h = null;
    }
}
