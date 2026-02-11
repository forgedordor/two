package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Log;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import defpackage.dclc;
import defpackage.dclh;
import defpackage.dclw;
import defpackage.dcmw;
import defpackage.dcxk;
import defpackage.dcyo;
import defpackage.ejud;
import defpackage.ejwi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class PublicKeyCredentialCreationOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = new dcyo();
    public final PublicKeyCredentialRpEntity a;
    public final PublicKeyCredentialUserEntity b;
    public final byte[] c;
    public final List d;
    public final Double e;
    public final List f;
    public final AuthenticatorSelectionCriteria g;
    public final Integer h;
    public final TokenBinding i;
    public final AuthenticationExtensions j;
    public final String k;
    public ResultReceiver l;
    public final List m;
    private final AttestationConveyancePreference n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1 A[Catch: JSONException -> 0x0208, TryCatch #2 {JSONException -> 0x0208, blocks: (B:5:0x0032, B:7:0x0042, B:9:0x0048, B:11:0x006d, B:13:0x0073, B:14:0x0091, B:16:0x0097, B:17:0x009b, B:19:0x009f, B:21:0x00a7, B:26:0x00bb, B:28:0x00c1, B:29:0x00c8, B:25:0x00b9, B:30:0x00cf, B:32:0x00d7, B:34:0x00eb, B:36:0x00f1, B:37:0x00fb, B:39:0x0101, B:42:0x0114, B:44:0x011a, B:46:0x0124, B:48:0x012a, B:50:0x0130, B:52:0x0136, B:54:0x013c, B:56:0x0146, B:58:0x014c, B:60:0x0152, B:62:0x015c, B:64:0x0162, B:66:0x016f, B:68:0x0177, B:73:0x0190, B:75:0x0196, B:76:0x01a0, B:78:0x01a6, B:81:0x01b5, B:85:0x01c0, B:84:0x01bc, B:71:0x0183), top: B:110:0x0032, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, List list, Double d, List list2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, Integer num, TokenBinding tokenBinding, String str, AuthenticationExtensions authenticationExtensions, String str2, ResultReceiver resultReceiver, List list3) throws JSONException {
        ArrayList arrayList;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria2;
        AttestationConveyancePreference attestationConveyancePreferenceA;
        String str3;
        ArrayList arrayList2;
        JSONArray jSONArray;
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity2;
        ejwi ejwiVarJ;
        String str4;
        this.l = resultReceiver;
        if (str2 == null) {
            dclh.m(publicKeyCredentialRpEntity);
            this.a = publicKeyCredentialRpEntity;
            dclh.m(publicKeyCredentialUserEntity);
            this.b = publicKeyCredentialUserEntity;
            dclh.m(bArr);
            this.c = bArr;
            dclh.m(list);
            this.d = list;
            this.e = d;
            this.f = list2;
            this.g = authenticatorSelectionCriteria;
            this.h = num;
            this.i = tokenBinding;
            if (str != null) {
                try {
                    this.n = AttestationConveyancePreference.a(str);
                    str4 = null;
                } catch (dcxk e) {
                    throw new IllegalArgumentException(e);
                }
            } else {
                str4 = null;
                this.n = null;
            }
            this.j = authenticationExtensions;
            this.k = str4;
            this.m = list3;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
            try {
                PublicKeyCredentialRpEntity publicKeyCredentialRpEntity3 = new PublicKeyCredentialRpEntity(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
                JSONObject jSONObject3 = jSONObject.getJSONObject("user");
                PublicKeyCredentialUserEntity publicKeyCredentialUserEntity2 = new PublicKeyCredentialUserEntity(dcmw.d(jSONObject3.getString("id")), jSONObject3.getString("name"), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
                byte[] bArrD = dcmw.d(jSONObject.getString("challenge"));
                dclh.m(bArrD);
                JSONArray jSONArray2 = jSONObject.getJSONArray("pubKeyCredParams");
                ArrayList arrayList3 = new ArrayList();
                int i = 0;
                while (i < jSONArray2.length()) {
                    JSONObject jSONObject4 = jSONArray2.getJSONObject(i);
                    try {
                        jSONArray = jSONArray2;
                    } catch (IllegalArgumentException unused) {
                        jSONArray = jSONArray2;
                    }
                    try {
                        publicKeyCredentialRpEntity2 = publicKeyCredentialRpEntity3;
                    } catch (IllegalArgumentException unused2) {
                        publicKeyCredentialRpEntity2 = publicKeyCredentialRpEntity3;
                        ejwiVarJ = ejud.a;
                        if (ejwiVarJ.g()) {
                        }
                        i++;
                        jSONArray2 = jSONArray;
                        publicKeyCredentialRpEntity3 = publicKeyCredentialRpEntity2;
                    }
                    try {
                        ejwiVarJ = ejwi.j(new PublicKeyCredentialParameters(jSONObject4.getString(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE), jSONObject4.getInt("alg")));
                    } catch (IllegalArgumentException unused3) {
                        ejwiVarJ = ejud.a;
                        if (ejwiVarJ.g()) {
                        }
                        i++;
                        jSONArray2 = jSONArray;
                        publicKeyCredentialRpEntity3 = publicKeyCredentialRpEntity2;
                    }
                    if (ejwiVarJ.g()) {
                        arrayList3.add(ejwiVarJ.c());
                    }
                    i++;
                    jSONArray2 = jSONArray;
                    publicKeyCredentialRpEntity3 = publicKeyCredentialRpEntity2;
                }
                PublicKeyCredentialRpEntity publicKeyCredentialRpEntity4 = publicKeyCredentialRpEntity3;
                Double dValueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d) : null;
                if (jSONObject.has("excludeCredentials")) {
                    JSONArray jSONArray3 = jSONObject.getJSONArray("excludeCredentials");
                    ArrayList arrayList4 = new ArrayList();
                    for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
                        arrayList4.add(PublicKeyCredentialDescriptor.a(jSONArray3.getJSONObject(i2)));
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                if (jSONObject.has("authenticatorSelection")) {
                    JSONObject jSONObject5 = jSONObject.getJSONObject("authenticatorSelection");
                    authenticatorSelectionCriteria2 = new AuthenticatorSelectionCriteria(jSONObject5.has("authenticatorAttachment") ? jSONObject5.optString("authenticatorAttachment") : null, jSONObject5.has("requireResidentKey") ? Boolean.valueOf(jSONObject5.optBoolean("requireResidentKey")) : null, jSONObject5.has("userVerification") ? jSONObject5.optString("userVerification") : null, jSONObject5.has("residentKey") ? jSONObject5.optString("residentKey") : null);
                } else {
                    authenticatorSelectionCriteria2 = null;
                }
                AuthenticationExtensions authenticationExtensionsA = jSONObject.has("extensions") ? AuthenticationExtensions.a(jSONObject.getJSONObject("extensions")) : null;
                if (jSONObject.has("attestation")) {
                    try {
                        attestationConveyancePreferenceA = AttestationConveyancePreference.a(jSONObject.getString("attestation"));
                    } catch (dcxk e2) {
                        Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e2);
                        attestationConveyancePreferenceA = AttestationConveyancePreference.NONE;
                    }
                    str3 = "attestationFormats";
                } else {
                    str3 = "attestationFormats";
                    attestationConveyancePreferenceA = null;
                }
                if (jSONObject.has(str3)) {
                    JSONArray jSONArray4 = jSONObject.getJSONArray(str3);
                    ArrayList arrayList5 = new ArrayList();
                    for (int i3 = 0; i3 < jSONArray4.length(); i3++) {
                        arrayList5.add(jSONArray4.getString(i3));
                    }
                    arrayList2 = arrayList5;
                } else {
                    arrayList2 = null;
                }
                PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = new PublicKeyCredentialCreationOptions(publicKeyCredentialRpEntity4, publicKeyCredentialUserEntity2, bArrD, arrayList3, dValueOf, arrayList, authenticatorSelectionCriteria2, null, null, attestationConveyancePreferenceA == null ? null : attestationConveyancePreferenceA.d, authenticationExtensionsA, null, null, arrayList2);
                this.a = publicKeyCredentialCreationOptions.a;
                this.b = publicKeyCredentialCreationOptions.b;
                this.c = publicKeyCredentialCreationOptions.c;
                this.d = publicKeyCredentialCreationOptions.d;
                this.e = publicKeyCredentialCreationOptions.e;
                this.f = publicKeyCredentialCreationOptions.f;
                this.g = publicKeyCredentialCreationOptions.g;
                this.h = publicKeyCredentialCreationOptions.h;
                this.i = publicKeyCredentialCreationOptions.i;
                this.n = publicKeyCredentialCreationOptions.n;
                this.j = publicKeyCredentialCreationOptions.j;
                this.m = publicKeyCredentialCreationOptions.m;
                this.k = str2;
            } catch (JSONException e3) {
                e = e3;
                throw new IllegalArgumentException(e);
            }
        } catch (JSONException e4) {
            e = e4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        List list;
        List list2;
        List list3;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        if (dclc.a(this.a, publicKeyCredentialCreationOptions.a) && dclc.a(this.b, publicKeyCredentialCreationOptions.b) && Arrays.equals(this.c, publicKeyCredentialCreationOptions.c) && dclc.a(this.e, publicKeyCredentialCreationOptions.e)) {
            List list4 = this.d;
            List list5 = publicKeyCredentialCreationOptions.d;
            if (list4.containsAll(list5) && list5.containsAll(list4) && ((((list = this.f) == null && publicKeyCredentialCreationOptions.f == null) || (list != null && (list2 = publicKeyCredentialCreationOptions.f) != null && list.containsAll(list2) && list2.containsAll(list))) && dclc.a(this.g, publicKeyCredentialCreationOptions.g) && dclc.a(this.h, publicKeyCredentialCreationOptions.h) && dclc.a(this.i, publicKeyCredentialCreationOptions.i) && dclc.a(this.n, publicKeyCredentialCreationOptions.n) && dclc.a(this.j, publicKeyCredentialCreationOptions.j) && dclc.a(this.k, publicKeyCredentialCreationOptions.k))) {
                List list6 = this.m;
                if (list6 == null && publicKeyCredentialCreationOptions.m == null) {
                    return true;
                }
                return list6 != null && (list3 = publicKeyCredentialCreationOptions.m) != null && list6.containsAll(list3) && list3.containsAll(list6);
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.g, this.h, this.i, this.n, this.j, this.k, this.m});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        List list = this.m;
        AuthenticationExtensions authenticationExtensions = this.j;
        AttestationConveyancePreference attestationConveyancePreference = this.n;
        TokenBinding tokenBinding = this.i;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = this.g;
        List list2 = this.f;
        List list3 = this.d;
        byte[] bArr = this.c;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = this.b;
        return "PublicKeyCredentialCreationOptions{\n rp=" + this.a.toString() + ", \n user=" + publicKeyCredentialUserEntity.toString() + ", \n challenge=" + dcmw.c(bArr) + ", \n parameters=" + list3.toString() + ", \n timeoutSeconds=" + this.e + ", \n excludeList=" + String.valueOf(list2) + ", \n authenticatorSelection=" + String.valueOf(authenticatorSelectionCriteria) + ", \n requestId=" + this.h + ", \n tokenBinding=" + String.valueOf(tokenBinding) + ", \n attestationConveyancePreference=" + String.valueOf(attestationConveyancePreference) + ", \n authenticationExtensions=" + String.valueOf(authenticationExtensions) + ", \n attestationFormats=" + String.valueOf(list) + "}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = this.a;
        int iA = dclw.a(parcel);
        dclw.k(parcel, 2, publicKeyCredentialRpEntity, i, false);
        dclw.k(parcel, 3, this.b, i, false);
        dclw.f(parcel, 4, this.c, false);
        dclw.n(parcel, 5, this.d, false);
        dclw.r(parcel, 6, this.e);
        dclw.n(parcel, 7, this.f, false);
        dclw.k(parcel, 8, this.g, i, false);
        dclw.x(parcel, 9, this.h);
        dclw.k(parcel, 10, this.i, i, false);
        AttestationConveyancePreference attestationConveyancePreference = this.n;
        dclw.m(parcel, 11, attestationConveyancePreference == null ? null : attestationConveyancePreference.d, false);
        dclw.k(parcel, 12, this.j, i, false);
        dclw.m(parcel, 13, this.k, false);
        dclw.k(parcel, 14, this.l, i, false);
        dclw.D(parcel, 15, this.m);
        dclw.c(parcel, iA);
    }
}
