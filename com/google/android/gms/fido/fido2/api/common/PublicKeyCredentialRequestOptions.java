package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import defpackage.dclc;
import defpackage.dclh;
import defpackage.dclw;
import defpackage.dcmw;
import defpackage.dcys;
import defpackage.dczg;
import defpackage.fbbe;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class PublicKeyCredentialRequestOptions extends RequestOptions {
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = new dcys();
    public final byte[] a;
    public final Double b;
    public final String c;
    public final List d;
    public final Integer e;
    public final TokenBinding f;
    public final AuthenticationExtensions g;
    public final Long h;
    public ResultReceiver i;
    private final UserVerificationRequirement j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0074 A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0079 A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087 A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ac A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e5 A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f5 A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0100 A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117 A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012b A[Catch: dczg | JSONException -> 0x015a, JSONException -> 0x015c, TryCatch #3 {dczg | JSONException -> 0x015a, blocks: (B:6:0x002a, B:8:0x0042, B:14:0x0065, B:16:0x0074, B:22:0x0087, B:23:0x008d, B:25:0x0093, B:28:0x00a6, B:30:0x00ac, B:32:0x00b9, B:34:0x00bf, B:36:0x00d1, B:38:0x00d7, B:40:0x00df, B:42:0x00e5, B:44:0x00ef, B:46:0x00f5, B:52:0x0111, B:54:0x0117, B:56:0x0124, B:60:0x012e, B:59:0x012b, B:48:0x0100, B:50:0x0106, B:17:0x0079, B:19:0x007f, B:10:0x0054, B:12:0x005a), top: B:80:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PublicKeyCredentialRequestOptions(byte[] bArr, Double d, String str, List list, Integer num, TokenBinding tokenBinding, String str2, AuthenticationExtensions authenticationExtensions, Long l, String str3, ResultReceiver resultReceiver) throws JSONException {
        Double d2;
        Double dValueOf;
        JSONArray jSONArray;
        ArrayList arrayList;
        TokenBinding tokenBinding2;
        AuthenticationExtensions authenticationExtensions2;
        AuthenticationExtensions authenticationExtensionsA;
        this.i = resultReceiver;
        if (str3 == null || !fbbe.b()) {
            dclh.m(bArr);
            this.a = bArr;
            this.b = d;
            dclh.m(str);
            this.c = str;
            this.d = list;
            this.e = num;
            this.f = tokenBinding;
            this.h = l;
            if (str2 != null) {
                try {
                    this.j = UserVerificationRequirement.a(str2);
                } catch (dczg e) {
                    throw new IllegalArgumentException(e);
                }
            } else {
                this.j = null;
            }
            this.g = authenticationExtensions;
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            byte[] bArrD = dcmw.d(jSONObject.getString("challenge"));
            dclh.m(bArrD);
            if (jSONObject.has("timeout")) {
                dValueOf = Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d);
            } else {
                if (!jSONObject.has("timeoutSeconds")) {
                    d2 = null;
                    String string = jSONObject.getString("rpId");
                    dclh.m(string);
                    jSONArray = !jSONObject.has("allowList") ? jSONObject.getJSONArray("allowList") : jSONObject.has("allowCredentials") ? jSONObject.getJSONArray("allowCredentials") : null;
                    if (jSONArray == null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList2.add(PublicKeyCredentialDescriptor.a(jSONArray.getJSONObject(i)));
                        }
                        arrayList = arrayList2;
                    } else {
                        arrayList = null;
                    }
                    Integer numValueOf = !jSONObject.has("requestId") ? Integer.valueOf(jSONObject.getInt("requestId")) : null;
                    if (jSONObject.has("tokenBinding")) {
                        tokenBinding2 = null;
                    } else {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenBinding");
                        tokenBinding2 = new TokenBinding(jSONObject2.getString("status"), jSONObject2.has("id") ? jSONObject2.getString("id") : null);
                    }
                    UserVerificationRequirement userVerificationRequirementA = !jSONObject.has("userVerification") ? UserVerificationRequirement.a(jSONObject.getString("userVerification")) : null;
                    if (!jSONObject.has("authenticationExtensions")) {
                        authenticationExtensionsA = AuthenticationExtensions.a(jSONObject.getJSONObject("authenticationExtensions"));
                    } else {
                        if (!jSONObject.has("extensions")) {
                            authenticationExtensions2 = null;
                            PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = new PublicKeyCredentialRequestOptions(bArrD, d2, string, arrayList, numValueOf, tokenBinding2, userVerificationRequirementA != null ? userVerificationRequirementA.d : null, authenticationExtensions2, jSONObject.has("longRequestId") ? Long.valueOf(jSONObject.getLong("longRequestId")) : null, null, null);
                            this.a = publicKeyCredentialRequestOptions.a;
                            this.b = publicKeyCredentialRequestOptions.b;
                            this.c = publicKeyCredentialRequestOptions.c;
                            this.d = publicKeyCredentialRequestOptions.d;
                            this.e = publicKeyCredentialRequestOptions.e;
                            this.f = publicKeyCredentialRequestOptions.f;
                            this.j = publicKeyCredentialRequestOptions.j;
                            this.g = publicKeyCredentialRequestOptions.g;
                            this.h = publicKeyCredentialRequestOptions.h;
                        }
                        authenticationExtensionsA = AuthenticationExtensions.a(jSONObject.getJSONObject("extensions"));
                    }
                    authenticationExtensions2 = authenticationExtensionsA;
                    PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions2 = new PublicKeyCredentialRequestOptions(bArrD, d2, string, arrayList, numValueOf, tokenBinding2, userVerificationRequirementA != null ? userVerificationRequirementA.d : null, authenticationExtensions2, jSONObject.has("longRequestId") ? Long.valueOf(jSONObject.getLong("longRequestId")) : null, null, null);
                    this.a = publicKeyCredentialRequestOptions2.a;
                    this.b = publicKeyCredentialRequestOptions2.b;
                    this.c = publicKeyCredentialRequestOptions2.c;
                    this.d = publicKeyCredentialRequestOptions2.d;
                    this.e = publicKeyCredentialRequestOptions2.e;
                    this.f = publicKeyCredentialRequestOptions2.f;
                    this.j = publicKeyCredentialRequestOptions2.j;
                    this.g = publicKeyCredentialRequestOptions2.g;
                    this.h = publicKeyCredentialRequestOptions2.h;
                }
                dValueOf = Double.valueOf(jSONObject.getDouble("timeoutSeconds"));
            }
            d2 = dValueOf;
            String string2 = jSONObject.getString("rpId");
            dclh.m(string2);
            if (!jSONObject.has("allowList")) {
            }
            if (jSONArray == null) {
            }
            if (!jSONObject.has("requestId")) {
            }
            if (jSONObject.has("tokenBinding")) {
            }
            if (!jSONObject.has("userVerification")) {
            }
            if (!jSONObject.has("authenticationExtensions")) {
            }
            authenticationExtensions2 = authenticationExtensionsA;
            PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions22 = new PublicKeyCredentialRequestOptions(bArrD, d2, string2, arrayList, numValueOf, tokenBinding2, userVerificationRequirementA != null ? userVerificationRequirementA.d : null, authenticationExtensions2, jSONObject.has("longRequestId") ? Long.valueOf(jSONObject.getLong("longRequestId")) : null, null, null);
            this.a = publicKeyCredentialRequestOptions22.a;
            this.b = publicKeyCredentialRequestOptions22.b;
            this.c = publicKeyCredentialRequestOptions22.c;
            this.d = publicKeyCredentialRequestOptions22.d;
            this.e = publicKeyCredentialRequestOptions22.e;
            this.f = publicKeyCredentialRequestOptions22.f;
            this.j = publicKeyCredentialRequestOptions22.j;
            this.g = publicKeyCredentialRequestOptions22.g;
            this.h = publicKeyCredentialRequestOptions22.h;
        } catch (dczg | JSONException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        return Arrays.equals(this.a, publicKeyCredentialRequestOptions.a) && dclc.a(this.b, publicKeyCredentialRequestOptions.b) && dclc.a(this.c, publicKeyCredentialRequestOptions.c) && (((list = this.d) == null && publicKeyCredentialRequestOptions.d == null) || (list != null && (list2 = publicKeyCredentialRequestOptions.d) != null && list.containsAll(list2) && list2.containsAll(list))) && dclc.a(this.e, publicKeyCredentialRequestOptions.e) && dclc.a(this.f, publicKeyCredentialRequestOptions.f) && dclc.a(this.j, publicKeyCredentialRequestOptions.j) && dclc.a(this.g, publicKeyCredentialRequestOptions.g) && dclc.a(this.h, publicKeyCredentialRequestOptions.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.a)), this.b, this.c, this.d, this.e, this.f, this.j, this.g, this.h});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        AuthenticationExtensions authenticationExtensions = this.g;
        UserVerificationRequirement userVerificationRequirement = this.j;
        TokenBinding tokenBinding = this.f;
        List list = this.d;
        return "PublicKeyCredentialRequestOptions{\n challenge=" + dcmw.c(this.a) + ", \n timeoutSeconds=" + this.b + ", \n rpId='" + this.c + "', \n allowList=" + String.valueOf(list) + ", \n requestId=" + this.e + ", \n tokenBinding=" + String.valueOf(tokenBinding) + ", \n userVerification=" + String.valueOf(userVerificationRequirement) + ", \n authenticationExtensions=" + String.valueOf(authenticationExtensions) + ", \n longRequestId=" + this.h + "}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] bArr = this.a;
        int iA = dclw.a(parcel);
        dclw.f(parcel, 2, bArr, false);
        dclw.r(parcel, 3, this.b);
        dclw.m(parcel, 4, this.c, false);
        dclw.n(parcel, 5, this.d, false);
        dclw.x(parcel, 6, this.e);
        dclw.k(parcel, 7, this.f, i, false);
        UserVerificationRequirement userVerificationRequirement = this.j;
        dclw.m(parcel, 8, userVerificationRequirement == null ? null : userVerificationRequirement.d, false);
        dclw.k(parcel, 9, this.g, i, false);
        dclw.A(parcel, 10, this.h);
        dclw.m(parcel, 11, null, false);
        dclw.k(parcel, 12, this.i, i, false);
        dclw.c(parcel, iA);
    }
}
